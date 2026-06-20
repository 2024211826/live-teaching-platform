import request from '@/utils/request'

export function listExamQuestion(query) {
  return request({ url: '/education/examQuestion/list', method: 'get', params: query })
}

export function getExamQuestion(questionId) {
  return request({ url: '/education/examQuestion/' + questionId, method: 'get' })
}

export function addExamQuestion(data) {
  return request({ url: '/education/examQuestion', method: 'post', data: data })
}

export function updateExamQuestion(data) {
  return request({ url: '/education/examQuestion', method: 'put', data: data })
}

export function delExamQuestion(questionId) {
  return request({ url: '/education/examQuestion/' + questionId, method: 'delete' })
}
