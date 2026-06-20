import request from '@/utils/request'

// 查询教师列表
export function listTeacher(query) {
  return request({
    url: '/education/teacher/list',
    method: 'get',
    params: query
  })
}

// 查询教师选项
export function optionTeacher() {
  return request({
    url: '/education/teacher/options',
    method: 'get'
  })
}

// 查询教师详细
export function getTeacher(teacherId) {
  return request({
    url: '/education/teacher/' + teacherId,
    method: 'get'
  })
}

// 新增教师
export function addTeacher(data) {
  return request({
    url: '/education/teacher',
    method: 'post',
    data: data
  })
}

// 修改教师
export function updateTeacher(data) {
  return request({
    url: '/education/teacher',
    method: 'put',
    data: data
  })
}

// 删除教师
export function delTeacher(teacherId) {
  return request({
    url: '/education/teacher/' + teacherId,
    method: 'delete'
  })
}
