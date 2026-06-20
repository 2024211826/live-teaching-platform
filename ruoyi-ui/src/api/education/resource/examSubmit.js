import request from '@/utils/request'

export function listExamSubmit(query) {
  return request({ url: '/education/examSubmit/list', method: 'get', params: query })
}

export function getExamSubmit(submitId) {
  return request({ url: '/education/examSubmit/' + submitId, method: 'get' })
}

export function addExamSubmit(data) {
  return request({ url: '/education/examSubmit', method: 'post', data: data })
}

export function updateExamSubmit(data) {
  return request({ url: '/education/examSubmit', method: 'put', data: data })
}

export function delExamSubmit(submitId) {
  return request({ url: '/education/examSubmit/' + submitId, method: 'delete' })
}
