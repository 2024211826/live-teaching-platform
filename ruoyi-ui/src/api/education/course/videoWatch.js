import request from '@/utils/request'

export function listVideoWatch(query) {
  return request({
    url: '/education/videoWatch/list',
    method: 'get',
    params: query
  })
}

export function getVideoWatch(watchId) {
  return request({
    url: '/education/videoWatch/' + watchId,
    method: 'get'
  })
}

export function delVideoWatch(watchId) {
  return request({
    url: '/education/videoWatch/' + watchId,
    method: 'delete'
  })
}
