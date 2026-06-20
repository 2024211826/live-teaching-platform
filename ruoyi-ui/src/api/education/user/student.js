import request from '@/utils/request'

// 查询学生列表
export function listStudent(query) {
  return request({
    url: '/education/student/list',
    method: 'get',
    params: query
  })
}

// 查询学生选项
export function optionStudent() {
  return request({
    url: '/education/student/options',
    method: 'get'
  })
}

// 查询学生详细
export function getStudent(studentId) {
  return request({
    url: '/education/student/' + studentId,
    method: 'get'
  })
}

// 新增学生
export function addStudent(data) {
  return request({
    url: '/education/student',
    method: 'post',
    data: data
  })
}

// 修改学生
export function updateStudent(data) {
  return request({
    url: '/education/student',
    method: 'put',
    data: data
  })
}

// 删除学生
export function delStudent(studentId) {
  return request({
    url: '/education/student/' + studentId,
    method: 'delete'
  })
}
