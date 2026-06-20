import request from '@/utils/request'

export function listPortalCourse(query) {
  return request({
    url: '/portal/course/list',
    method: 'get',
    params: query
  })
}

export function getPortalCourse(courseId) {
  return request({
    url: '/portal/course/' + courseId,
    method: 'get'
  })
}

export function getPortalCourseChapters(courseId) {
  return request({
    url: '/portal/course/' + courseId + '/chapters',
    method: 'get'
  })
}

export function getPortalCourseContent(courseId) {
  return request({
    url: '/portal/course/' + courseId + '/content',
    method: 'get'
  })
}

export function enrollPortalCourse(courseId) {
  return request({
    url: '/portal/course/' + courseId + '/enroll',
    method: 'post'
  })
}

export function checkPortalCourseAccess(courseId) {
  return request({
    url: '/portal/course/' + courseId + '/access',
    method: 'get'
  })
}

export function listPortalFavoriteCourses(query) {
  return request({
    url: '/portal/course/favorite/list',
    method: 'get',
    params: query
  })
}

export function getPortalCourseFavorite(courseId) {
  return request({
    url: '/portal/course/' + courseId + '/favorite',
    method: 'get'
  })
}

export function favoritePortalCourse(courseId) {
  return request({
    url: '/portal/course/' + courseId + '/favorite',
    method: 'post'
  })
}

export function unfavoritePortalCourse(courseId) {
  return request({
    url: '/portal/course/' + courseId + '/favorite',
    method: 'delete'
  })
}

export function listPortalCourseComments(courseId) {
  return request({
    url: '/portal/course/' + courseId + '/comments',
    method: 'get'
  })
}

export function addPortalCourseComment(courseId, data) {
  return request({
    url: '/portal/course/' + courseId + '/comments',
    method: 'post',
    data: data
  })
}

export function listPortalCourseMaterials(courseId, query) {
  return request({
    url: '/portal/course/' + courseId + '/materials',
    method: 'get',
    params: query
  })
}

export function downloadPortalCourseMaterial(courseId, materialId) {
  return request({
    url: '/portal/course/' + courseId + '/materials/' + materialId + '/download',
    method: 'put'
  })
}

export function listPortalCourseHomeworks(courseId, query) {
  return request({
    url: '/portal/course/' + courseId + '/homeworks',
    method: 'get',
    params: query
  })
}

export function submitPortalHomework(courseId, homeworkId, data) {
  return request({
    url: '/portal/course/' + courseId + '/homeworks/' + homeworkId + '/submit',
    method: 'post',
    data: data
  })
}

export function listPortalCourseExams(courseId, query) {
  return request({
    url: '/portal/course/' + courseId + '/exams',
    method: 'get',
    params: query
  })
}

export function getPortalCourseExam(courseId, examId) {
  return request({
    url: '/portal/course/' + courseId + '/exams/' + examId,
    method: 'get'
  })
}

export function submitPortalExam(courseId, examId, data) {
  return request({
    url: '/portal/course/' + courseId + '/exams/' + examId + '/submit',
    method: 'post',
    data: data
  })
}
