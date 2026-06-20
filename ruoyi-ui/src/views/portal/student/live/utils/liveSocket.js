import { getToken } from '@/utils/auth'

function buildLiveSocketUrl(roomId) {
  const protocol = window.location.protocol === 'https:' ? 'wss' : 'ws'
  const baseApi = process.env.VUE_APP_BASE_API || ''
  const base = /^https?:\/\//.test(baseApi)
    ? baseApi.replace(/^http/, protocol)
    : protocol + '://' + window.location.host + baseApi
  const params = new URLSearchParams()
  params.set('token', getToken() || '')
  return base + '/ws/live/' + roomId + '?' + params.toString()
}

export function createLiveRoomSocket(options) {
  let socket = null
  const config = options || {}

  function close() {
    if (!socket) {
      return
    }
    socket.onopen = null
    socket.onmessage = null
    socket.onclose = null
    socket.onerror = null
    socket.close()
    socket = null
  }

  function connect() {
    if (!window.WebSocket) {
      if (config.onUnsupported) {
        config.onUnsupported()
      }
      return null
    }
    close()
    const nextSocket = new WebSocket(buildLiveSocketUrl(config.roomId))
    socket = nextSocket
    nextSocket.onopen = () => {
      if (socket === nextSocket && config.onOpen) {
        config.onOpen()
      }
    }
    nextSocket.onmessage = event => {
      if (socket === nextSocket && config.onMessage) {
        config.onMessage(event)
      }
    }
    nextSocket.onclose = () => {
      if (socket === nextSocket) {
        socket = null
        if (config.onClose) {
          config.onClose()
        }
      }
    }
    nextSocket.onerror = () => {
      if (socket === nextSocket && config.onError) {
        config.onError()
      }
    }
    return nextSocket
  }

  function isOpen() {
    return !!socket && socket.readyState === WebSocket.OPEN
  }

  function send(data) {
    if (!isOpen()) {
      return false
    }
    socket.send(typeof data === 'string' ? data : JSON.stringify(data))
    return true
  }

  return {
    connect,
    close,
    isOpen,
    send
  }
}
