import request from '@/utils/request'

export function getCurrentPortalStudent() {
  return request({
    url: '/portal/profile/student',
    method: 'get'
  })
}

export function getCurrentPortalTeacher() {
  return request({
    url: '/portal/profile/teacher',
    method: 'get'
  })
}
