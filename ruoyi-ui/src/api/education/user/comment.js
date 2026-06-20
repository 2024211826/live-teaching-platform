import request from '@/utils/request'

export function listComment(query) {
  return request({
    url: '/education/comment/list',
    method: 'get',
    params: query
  })
}

export function treeComment(query) {
  return request({
    url: '/education/comment/tree',
    method: 'get',
    params: query
  })
}

export function getComment(commentId) {
  return request({
    url: '/education/comment/' + commentId,
    method: 'get'
  })
}

export function addComment(data) {
  return request({
    url: '/education/comment',
    method: 'post',
    data: data
  })
}

export function updateComment(data) {
  return request({
    url: '/education/comment',
    method: 'put',
    data: data
  })
}

export function likeComment(commentId) {
  return request({
    url: '/education/comment/' + commentId + '/like',
    method: 'put'
  })
}

export function unlikeComment(commentId) {
  return request({
    url: '/education/comment/' + commentId + '/unlike',
    method: 'put'
  })
}

export function hideComment(commentId) {
  return request({
    url: '/education/comment/' + commentId + '/hide',
    method: 'put'
  })
}

export function showComment(commentId) {
  return request({
    url: '/education/comment/' + commentId + '/show',
    method: 'put'
  })
}

export function delComment(commentId) {
  return request({
    url: '/education/comment/' + commentId,
    method: 'delete'
  })
}
