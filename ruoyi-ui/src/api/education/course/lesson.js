import request from '@/utils/request'

export function listLesson(query) {
  return request({
    url: '/education/lesson/list',
    method: 'get',
    params: query
  })
}

export function optionLesson(query) {
  return request({
    url: '/education/lesson/options',
    method: 'get',
    params: query
  })
}

export function getLesson(lessonId) {
  return request({
    url: '/education/lesson/' + lessonId,
    method: 'get'
  })
}

export function addLesson(data) {
  return request({
    url: '/education/lesson',
    method: 'post',
    data: data
  })
}

export function updateLesson(data) {
  return request({
    url: '/education/lesson',
    method: 'put',
    data: data
  })
}

export function sortLesson(lessonId, lessonNo) {
  return request({
    url: '/education/lesson/' + lessonId + '/sort/' + lessonNo,
    method: 'put'
  })
}

export function delLesson(lessonId) {
  return request({
    url: '/education/lesson/' + lessonId,
    method: 'delete'
  })
}
