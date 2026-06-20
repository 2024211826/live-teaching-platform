import request from '@/utils/request'

// 查询直播间列表
export function listLiveRoom(query) {
  return request({
    url: '/education/liveRoom/list',
    method: 'get',
    params: query
  })
}

// 查询直播间选项
export function optionLiveRoom() {
  return request({
    url: '/education/liveRoom/options',
    method: 'get'
  })
}

// 查询直播间详细
export function getLiveRoom(roomId) {
  return request({
    url: '/education/liveRoom/' + roomId,
    method: 'get'
  })
}

// 新增直播间
export function addLiveRoom(data) {
  return request({
    url: '/education/liveRoom',
    method: 'post',
    data: data
  })
}

// 修改直播间
export function updateLiveRoom(data) {
  return request({
    url: '/education/liveRoom',
    method: 'put',
    data: data
  })
}

// 开始直播
export function startLiveRoom(roomId) {
  return request({
    url: '/education/liveRoom/' + roomId + '/start',
    method: 'put'
  })
}

// 结束直播
export function endLiveRoom(roomId) {
  return request({
    url: '/education/liveRoom/' + roomId + '/end',
    method: 'put'
  })
}

// 暂停直播
export function pauseLiveRoom(roomId) {
  return request({
    url: '/education/liveRoom/' + roomId + '/pause',
    method: 'put'
  })
}

// 恢复直播
export function resumeLiveRoom(roomId) {
  return request({
    url: '/education/liveRoom/' + roomId + '/resume',
    method: 'put'
  })
}

// 取消直播
export function cancelLiveRoom(roomId) {
  return request({
    url: '/education/liveRoom/' + roomId + '/cancel',
    method: 'put'
  })
}

// 生成推流/播放签名地址
export function generateLiveStream(roomId, query) {
  return request({
    url: '/education/liveRoom/' + roomId + '/stream',
    method: 'post',
    params: query
  })
}

// 人工修正直播观看数据
export function correctLiveRoomViewer(data) {
  return request({
    url: '/education/liveRoom/viewer/correction',
    method: 'put',
    data: data
  })
}

// 删除直播间
export function delLiveRoom(roomId) {
  return request({
    url: '/education/liveRoom/' + roomId,
    method: 'delete'
  })
}
