import request from '@/utils/request'

// 查询直播禁言列表
export function listLiveMute(query) {
  return request({
    url: '/education/liveMute/list',
    method: 'get',
    params: query
  })
}

// 查询直播禁言详细
export function getLiveMute(muteId) {
  return request({
    url: '/education/liveMute/' + muteId,
    method: 'get'
  })
}

// 新增直播禁言
export function addLiveMute(data) {
  return request({
    url: '/education/liveMute',
    method: 'post',
    data: data
  })
}

// 修改直播禁言
export function updateLiveMute(data) {
  return request({
    url: '/education/liveMute',
    method: 'put',
    data: data
  })
}

// 解除直播禁言
export function releaseLiveMute(muteId) {
  return request({
    url: '/education/liveMute/' + muteId + '/release',
    method: 'put'
  })
}

// 删除直播禁言
export function delLiveMute(muteId) {
  return request({
    url: '/education/liveMute/' + muteId,
    method: 'delete'
  })
}
