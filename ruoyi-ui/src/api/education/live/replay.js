import request from '@/utils/request'

export function listReplay(query) {
  return request({
    url: '/education/replay/list',
    method: 'get',
    params: query
  })
}

export function getReplay(replayId) {
  return request({
    url: '/education/replay/' + replayId,
    method: 'get'
  })
}

export function addReplay(data) {
  return request({
    url: '/education/replay',
    method: 'post',
    data: data
  })
}

export function updateReplay(data) {
  return request({
    url: '/education/replay',
    method: 'put',
    data: data
  })
}

export function publishReplay(replayId) {
  return request({
    url: '/education/replay/' + replayId + '/publish',
    method: 'put'
  })
}

export function offlineReplay(replayId) {
  return request({
    url: '/education/replay/' + replayId + '/offline',
    method: 'put'
  })
}

export function delReplay(replayId) {
  return request({
    url: '/education/replay/' + replayId,
    method: 'delete'
  })
}
