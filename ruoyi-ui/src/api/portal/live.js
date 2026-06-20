import request from '@/utils/request'

function withoutIdentityParams(query) {
  if (!query) {
    return query
  }
  const params = Object.assign({}, query)
  delete params.studentId
  delete params.teacherId
  return params
}

export function listPortalLive(query) {
  return request({
    url: '/portal/live/list',
    method: 'get',
    params: query
  })
}

export function getPortalLive(roomId) {
  return request({
    url: '/portal/live/' + roomId,
    method: 'get'
  })
}

export function getPortalLivePlay(roomId, query) {
  return request({
    url: '/portal/live/' + roomId + '/play',
    method: 'get',
    params: withoutIdentityParams(query)
  })
}

export function listPortalLiveMessages(roomId, query) {
  return request({
    url: '/portal/live/' + roomId + '/messages',
    method: 'get',
    params: query
  })
}

export function getPortalLiveOnline(roomId) {
  return request({
    url: '/portal/live/' + roomId + '/online',
    method: 'get'
  })
}

export function enterPortalLive(roomId, query) {
  return request({
    url: '/portal/live/' + roomId + '/enter',
    method: 'post',
    params: withoutIdentityParams(query)
  })
}

export function leavePortalLive(roomId, query) {
  return request({
    url: '/portal/live/' + roomId + '/leave',
    method: 'post',
    params: withoutIdentityParams(query)
  })
}
