import request from '@/utils/request'

export function listExam(query) {
  return request({ url: '/education/exam/list', method: 'get', params: query })
}

export function optionExam(query) {
  return request({ url: '/education/exam/options', method: 'get', params: query })
}

export function getExam(examId) {
  return request({ url: '/education/exam/' + examId, method: 'get' })
}

export function addExam(data) {
  return request({ url: '/education/exam', method: 'post', data: data })
}

export function updateExam(data) {
  return request({ url: '/education/exam', method: 'put', data: data })
}

export function delExam(examId) {
  return request({ url: '/education/exam/' + examId, method: 'delete' })
}
