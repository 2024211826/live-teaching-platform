import request from '@/utils/request'

export function listMaterial(query) {
  return request({ url: '/education/material/list', method: 'get', params: query })
}

export function getMaterial(materialId) {
  return request({ url: '/education/material/' + materialId, method: 'get' })
}

export function addMaterial(data) {
  return request({ url: '/education/material', method: 'post', data: data })
}

export function updateMaterial(data) {
  return request({ url: '/education/material', method: 'put', data: data })
}

export function downloadMaterial(materialId) {
  return request({ url: '/education/material/' + materialId + '/download', method: 'put' })
}

export function delMaterial(materialId) {
  return request({ url: '/education/material/' + materialId, method: 'delete' })
}
