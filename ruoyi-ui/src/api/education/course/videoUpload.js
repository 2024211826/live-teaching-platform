import request from '@/utils/request'

export function listVideoUpload(query) {
  return request({
    url: '/education/videoUpload/list',
    method: 'get',
    params: query
  })
}

export function getVideoUpload(uploadId) {
  return request({
    url: '/education/videoUpload/' + uploadId,
    method: 'get'
  })
}

export function delVideoUpload(uploadId) {
  return request({
    url: '/education/videoUpload/' + uploadId,
    method: 'delete'
  })
}
