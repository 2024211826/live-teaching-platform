import request from '@/utils/request'

// 查询直播聊天消息列表
export function listLiveChat(query) {
  return request({
    url: '/education/liveChat/list',
    method: 'get',
    params: query
  })
}

// 查询直播聊天消息详细
export function getLiveChat(messageId) {
  return request({
    url: '/education/liveChat/' + messageId,
    method: 'get'
  })
}

// 修改直播聊天消息
export function updateLiveChat(data) {
  return request({
    url: '/education/liveChat',
    method: 'put',
    data: data
  })
}

// 隐藏直播聊天消息
export function hideLiveChat(messageId) {
  return request({
    url: '/education/liveChat/' + messageId + '/hide',
    method: 'put'
  })
}

// 显示直播聊天消息
export function showLiveChat(messageId) {
  return request({
    url: '/education/liveChat/' + messageId + '/show',
    method: 'put'
  })
}

// 删除直播聊天消息
export function delLiveChat(messageId) {
  return request({
    url: '/education/liveChat/' + messageId,
    method: 'delete'
  })
}
