import request from '@/utils/request'

export function listVideo(query) {
  return request({
    url: '/education/video/list',
    method: 'get',
    params: query
  })
}

export function optionVideo(query) {
  return request({
    url: '/education/video/options',
    method: 'get',
    params: query
  })
}

export function getVideo(videoId) {
  return request({
    url: '/education/video/' + videoId,
    method: 'get'
  })
}

export function getVideoStats(videoId) {
  return request({
    url: '/education/video/' + videoId + '/stats',
    method: 'get'
  })
}

export function addVideo(data) {
  return request({
    url: '/education/video',
    method: 'post',
    data: data
  })
}

export function uploadVideo(data) {
  return request({
    url: '/education/video/upload',
    method: 'post',
    data: data,
    headers: {
      'Content-Type': 'multipart/form-data',
      repeatSubmit: false
    },
    timeout: 60000
  })
}

export function updateVideo(data) {
  return request({
    url: '/education/video',
    method: 'put',
    data: data
  })
}

export function auditVideo(videoId, data) {
  return request({
    url: '/education/video/' + videoId + '/audit',
    method: 'put',
    data: data
  })
}

export function delVideo(videoId) {
  return request({
    url: '/education/video/' + videoId,
    method: 'delete'
  })
}
