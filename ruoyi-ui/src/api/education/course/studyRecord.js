import request from '@/utils/request'

export function listStudyRecord(query) {
  return request({
    url: '/education/studyRecord/list',
    method: 'get',
    params: query
  })
}

export function getStudyRecord(recordId) {
  return request({
    url: '/education/studyRecord/' + recordId,
    method: 'get'
  })
}

export function studentStudySummary(studentId) {
  return request({
    url: '/education/studyRecord/student/' + studentId + '/summary',
    method: 'get'
  })
}

export function courseStudySummary(courseId) {
  return request({
    url: '/education/studyRecord/course/' + courseId + '/summary',
    method: 'get'
  })
}

export function addStudyRecord(data) {
  return request({
    url: '/education/studyRecord',
    method: 'post',
    data: data
  })
}

export function saveStudyRecord(data) {
  return request({
    url: '/education/studyRecord/save',
    method: 'post',
    data: data
  })
}

export function updateStudyRecord(data) {
  return request({
    url: '/education/studyRecord',
    method: 'put',
    data: data
  })
}

export function delStudyRecord(recordId) {
  return request({
    url: '/education/studyRecord/' + recordId,
    method: 'delete'
  })
}
