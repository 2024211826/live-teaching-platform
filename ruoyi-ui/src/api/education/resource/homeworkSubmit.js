import request from '@/utils/request'

export function listHomeworkSubmit(query) {
  return request({ url: '/education/homeworkSubmit/list', method: 'get', params: query })
}

export function getHomeworkSubmit(submitId) {
  return request({ url: '/education/homeworkSubmit/' + submitId, method: 'get' })
}

export function addHomeworkSubmit(data) {
  return request({ url: '/education/homeworkSubmit', method: 'post', data: data })
}

export function updateHomeworkSubmit(data) {
  return request({ url: '/education/homeworkSubmit', method: 'put', data: data })
}

export function delHomeworkSubmit(submitId) {
  return request({ url: '/education/homeworkSubmit/' + submitId, method: 'delete' })
}
