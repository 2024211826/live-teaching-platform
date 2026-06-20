/**
 * Screen sharing publisher for SRS WebRTC.
 */
export class ScreenPusher {
  constructor(config) {
    this.config = {
      srsHost: config.srsHost || window.location.hostname,
      srsApiPort: config.srsApiPort || 1985,
      roomCode: config.roomCode,
      microphoneEnabled: !!config.microphoneEnabled,
      onStateChange: config.onStateChange || (() => {}),
      onError: config.onError || (() => {})
    }
    this.pc = null
    this.screenStream = null
    this.microphoneStream = null
    this.publishStream = null
    this.state = 'idle'
  }

  async start() {
    try {
      this.updateState('capturing')
      if (!navigator.mediaDevices || !navigator.mediaDevices.getDisplayMedia) {
        throw new Error('浏览器不支持屏幕共享，请使用最新版 Chrome、Edge 或 Firefox')
      }
      if (!this.config.roomCode) {
        throw new Error('直播间编码不存在，无法推流')
      }

      this.screenStream = await navigator.mediaDevices.getDisplayMedia({
        video: {
          width: { ideal: 1920, max: 1920 },
          height: { ideal: 1080, max: 1080 },
          frameRate: { ideal: 30, max: 30 }
        },
        audio: this.config.microphoneEnabled ? false : {
          echoCancellation: true,
          noiseSuppression: true
        }
      })

      if (this.config.microphoneEnabled) {
        await this.captureMicrophone()
      }

      this.screenStream.getVideoTracks()[0].addEventListener('ended', () => {
        this.stop()
      })

      await this.createPeerConnection()
      this.publishStream = new MediaStream(this.getPublishTracks())
      this.publishStream.getTracks().forEach(track => {
        this.pc.addTrack(track, this.publishStream)
      })

      const offer = await this.pc.createOffer()
      await this.pc.setLocalDescription(offer)
      await this.waitForIceGatheringComplete()
      await this.sendOfferToSRS()
      this.updateState('pushing')
      return true
    } catch (error) {
      this.handleError(error)
      return false
    }
  }

  async createPeerConnection() {
    this.pc = new RTCPeerConnection({
      iceServers: [
        { urls: 'stun:stun.l.google.com:19302' },
        { urls: 'stun:stun1.l.google.com:19302' }
      ]
    })
    this.pc.oniceconnectionstatechange = () => {
      if (['failed', 'disconnected'].includes(this.pc.iceConnectionState)) {
        this.handleError(new Error('推流连接断开，请检查 SRS 服务和网络'))
      }
    }
  }

  async captureMicrophone() {
    if (!navigator.mediaDevices || !navigator.mediaDevices.getUserMedia) {
      throw new Error('浏览器不支持麦克风采集，请使用最新版 Chrome 或 Edge')
    }
    this.microphoneStream = await navigator.mediaDevices.getUserMedia({
      audio: {
        echoCancellation: true,
        noiseSuppression: true,
        autoGainControl: true
      },
      video: false
    })
  }

  waitForIceGatheringComplete() {
    if (!this.pc || this.pc.iceGatheringState === 'complete') {
      return Promise.resolve()
    }
    return new Promise(resolve => {
      const finish = () => {
        clearTimeout(timer)
        if (this.pc) {
          this.pc.removeEventListener('icegatheringstatechange', handler)
        }
        resolve()
      }
      const timer = setTimeout(finish, 1500)
      const handler = () => {
        if (this.pc && this.pc.iceGatheringState === 'complete') {
          finish()
        }
      }
      this.pc.addEventListener('icegatheringstatechange', handler)
    })
  }

  getPublishTracks() {
    const tracks = []
    if (this.screenStream) {
      tracks.push(...this.screenStream.getVideoTracks())
      if (!this.config.microphoneEnabled) {
        tracks.push(...this.screenStream.getAudioTracks())
      }
    }
    if (this.microphoneStream) {
      tracks.push(...this.microphoneStream.getAudioTracks())
    }
    return tracks
  }

  async sendOfferToSRS() {
    const apiUrl = `http://${this.config.srsHost}:${this.config.srsApiPort}/rtc/v1/publish/`
    const streamUrl = `webrtc://${this.config.srsHost}/live/${this.config.roomCode}`
    const localDescription = this.pc && this.pc.localDescription
    if (!localDescription || !localDescription.sdp) {
      throw new Error('浏览器未生成有效推流 SDP')
    }
    const response = await fetchWithTimeout(apiUrl, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        api: apiUrl,
        streamurl: streamUrl,
        sdp: localDescription.sdp
      })
    }, 10000)

    if (!response.ok) {
      throw new Error(`SRS 推流接口响应异常：HTTP ${response.status}`)
    }

    const result = await response.json()
    if (result.code !== 0 || !result.sdp) {
      const reason = result.msg || result.message || result.error || ''
      throw new Error(reason ? `SRS 未返回有效 SDP Answer：${reason}` : `SRS 未返回有效 SDP Answer（code=${result.code}）`)
    }

    await this.pc.setRemoteDescription(
      new RTCSessionDescription({ type: 'answer', sdp: result.sdp })
    )
  }

  async stop() {
    if (this.screenStream) {
      this.screenStream.getTracks().forEach(track => track.stop())
      this.screenStream = null
    }
    if (this.microphoneStream) {
      this.microphoneStream.getTracks().forEach(track => track.stop())
      this.microphoneStream = null
    }
    this.publishStream = null
    if (this.pc) {
      this.pc.close()
      this.pc = null
    }
    if (this.state !== 'idle') {
      this.updateState('stopped')
    }
    return true
  }

  updateState(newState) {
    const oldState = this.state
    this.state = newState
    this.config.onStateChange(newState, oldState)
  }

  handleError(error) {
    let message = error && error.message ? error.message : '推流失败'
    if (error && error.name === 'NotAllowedError') {
      message = '用户拒绝了屏幕共享或麦克风权限'
    } else if (error && error.name === 'NotFoundError') {
      message = '未找到可用的屏幕共享源'
    } else if (error && error.name === 'NotReadableError') {
      message = '屏幕共享设备被占用'
    }
    this.updateState('error')
    this.config.onError(message, error)
    this.stop()
  }
}

export function checkScreenShareSupport() {
  const checks = {
    mediaDevices: !!navigator.mediaDevices,
    getDisplayMedia: !!(navigator.mediaDevices && navigator.mediaDevices.getDisplayMedia),
    RTCPeerConnection: !!window.RTCPeerConnection,
    secureContext: window.location.protocol === 'https:' ||
      ['localhost', '127.0.0.1'].includes(window.location.hostname)
  }
  if (!checks.mediaDevices) {
    return { supported: false, message: '浏览器不支持 MediaDevices API', checks }
  }
  if (!checks.getDisplayMedia) {
    return { supported: false, message: '浏览器不支持屏幕共享，请升级浏览器', checks }
  }
  if (!checks.RTCPeerConnection) {
    return { supported: false, message: '浏览器不支持 WebRTC', checks }
  }
  if (!checks.secureContext) {
    return { supported: false, message: '屏幕共享需要 HTTPS、localhost 或 127.0.0.1 环境', checks }
  }
  return { supported: true, message: '浏览器支持屏幕共享', checks }
}

export async function testSRSConnection(host, apiPort) {
  const url = `http://${host}:${apiPort}/api/v1/versions`
  try {
    const response = await fetchWithTimeout(url, { method: 'GET' }, 5000)
    return {
      success: response.ok,
      message: response.ok ? 'SRS 服务连接正常' : `SRS 响应异常：HTTP ${response.status}`
    }
  } catch (error) {
    return {
      success: false,
      message: 'SRS 服务连接失败：' + error.message
    }
  }
}

function fetchWithTimeout(url, options, timeout) {
  const controller = new AbortController()
  const timer = setTimeout(() => controller.abort(), timeout)
  return fetch(url, { ...options, signal: controller.signal }).finally(() => {
    clearTimeout(timer)
  })
}
