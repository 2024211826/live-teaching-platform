import request from '@/utils/request'

export function savePortalStudyProgress(data) {
  return request({
    url: '/portal/study/progress',
    method: 'post',
    data: data
  })
}

export function getPortalStudyReport() {
  return request({
    url: '/portal/study/report',
    method: 'get'
  })
}
