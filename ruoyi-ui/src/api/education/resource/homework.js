import request from '@/utils/request'

export function listHomework(query) {
  return request({ url: '/education/homework/list', method: 'get', params: query })
}

export function optionHomework(query) {
  return request({ url: '/education/homework/options', method: 'get', params: query })
}

export function getHomework(homeworkId) {
  return request({ url: '/education/homework/' + homeworkId, method: 'get' })
}

export function addHomework(data) {
  return request({ url: '/education/homework', method: 'post', data: data })
}

export function updateHomework(data) {
  return request({ url: '/education/homework', method: 'put', data: data })
}

export function delHomework(homeworkId) {
  return request({ url: '/education/homework/' + homeworkId, method: 'delete' })
}
