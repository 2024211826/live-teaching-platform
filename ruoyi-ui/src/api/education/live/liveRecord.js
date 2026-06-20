import request from '@/utils/request'

export function listLiveRecord(query) {
  return request({
    url: '/education/liveRecord/list',
    method: 'get',
    params: query
  })
}

export function getLiveRecord(recordId) {
  return request({
    url: '/education/liveRecord/' + recordId,
    method: 'get'
  })
}

export function liveRoomSummary(roomId) {
  return request({
    url: '/education/liveRecord/room/' + roomId + '/summary',
    method: 'get'
  })
}

export function addLiveRecord(data) {
  return request({
    url: '/education/liveRecord',
    method: 'post',
    data: data
  })
}

export function updateLiveRecord(data) {
  return request({
    url: '/education/liveRecord',
    method: 'put',
    data: data
  })
}

export function leaveLiveRecord(recordId) {
  return request({
    url: '/education/liveRecord/' + recordId + '/leave',
    method: 'put'
  })
}

export function delLiveRecord(recordId) {
  return request({
    url: '/education/liveRecord/' + recordId,
    method: 'delete'
  })
}
