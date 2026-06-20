import request from '@/utils/request'

// 查询教室列表
export function listClassroom(query) {
  return request({
    url: '/education/classroom/list',
    method: 'get',
    params: query
  })
}

// 查询教室选项
export function optionClassroom() {
  return request({
    url: '/education/classroom/options',
    method: 'get'
  })
}

// 查询教室详细
export function getClassroom(classroomId) {
  return request({
    url: '/education/classroom/' + classroomId,
    method: 'get'
  })
}

// 新增教室
export function addClassroom(data) {
  return request({
    url: '/education/classroom',
    method: 'post',
    data: data
  })
}

// 修改教室
export function updateClassroom(data) {
  return request({
    url: '/education/classroom',
    method: 'put',
    data: data
  })
}

// 删除教室
export function delClassroom(classroomId) {
  return request({
    url: '/education/classroom/' + classroomId,
    method: 'delete'
  })
}
