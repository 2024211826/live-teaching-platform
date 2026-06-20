import request from '@/utils/request'

export function listFavorite(query) {
  return request({
    url: '/education/favorite/list',
    method: 'get',
    params: query
  })
}

export function getFavorite(favoriteId) {
  return request({
    url: '/education/favorite/' + favoriteId,
    method: 'get'
  })
}

export function checkFavorite(studentId, courseId) {
  return request({
    url: '/education/favorite/check/' + studentId + '/' + courseId,
    method: 'get'
  })
}

export function countFavorite(courseId) {
  return request({
    url: '/education/favorite/course/' + courseId + '/count',
    method: 'get'
  })
}

export function addFavorite(data) {
  return request({
    url: '/education/favorite',
    method: 'post',
    data: data
  })
}

export function updateFavorite(data) {
  return request({
    url: '/education/favorite',
    method: 'put',
    data: data
  })
}

export function cancelFavorite(studentId, courseId) {
  return request({
    url: '/education/favorite/student/' + studentId + '/course/' + courseId,
    method: 'delete'
  })
}

export function delFavorite(favoriteId) {
  return request({
    url: '/education/favorite/' + favoriteId,
    method: 'delete'
  })
}
