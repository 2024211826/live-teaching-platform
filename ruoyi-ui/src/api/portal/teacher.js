import request from '@/utils/request'

export function listTeacherPortalCourse(query) {
  return request({
    url: '/portal/teacher/course/list',
    method: 'get',
    params: query
  })
}

export function listTeacherPortalLive(query) {
  return request({
    url: '/portal/teacher/live/list',
    method: 'get',
    params: query
  })
}

export function getTeacherPortalLive(roomId) {
  return request({
    url: '/portal/teacher/live/' + roomId,
    method: 'get'
  })
}

export function addTeacherPortalLive(data) {
  return request({
    url: '/portal/teacher/live',
    method: 'post',
    data: data
  })
}

export function updateTeacherPortalLive(data) {
  return request({
    url: '/portal/teacher/live',
    method: 'put',
    data: data
  })
}

export function delTeacherPortalLive(roomId) {
  return request({
    url: '/portal/teacher/live/' + roomId,
    method: 'delete'
  })
}

export function startTeacherPortalLive(roomId) {
  return request({
    url: '/portal/teacher/live/' + roomId + '/start',
    method: 'put'
  })
}

export function pauseTeacherPortalLive(roomId) {
  return request({
    url: '/portal/teacher/live/' + roomId + '/pause',
    method: 'put'
  })
}

export function resumeTeacherPortalLive(roomId) {
  return request({
    url: '/portal/teacher/live/' + roomId + '/resume',
    method: 'put'
  })
}

export function endTeacherPortalLive(roomId) {
  return request({
    url: '/portal/teacher/live/' + roomId + '/end',
    method: 'put'
  })
}

export function generateTeacherPortalLiveStream(roomId, query) {
  return request({
    url: '/portal/teacher/live/' + roomId + '/stream',
    method: 'post',
    params: query
  })
}
