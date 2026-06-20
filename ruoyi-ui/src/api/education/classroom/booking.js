import request from '@/utils/request'

export function listBooking(query) {
  return request({
    url: '/education/booking/list',
    method: 'get',
    params: query
  })
}

export function getBooking(bookingId) {
  return request({
    url: '/education/booking/' + bookingId,
    method: 'get'
  })
}

export function checkBookingConflict(data) {
  return request({
    url: '/education/booking/conflict/check',
    method: 'post',
    data: data
  })
}

export function addBooking(data) {
  return request({
    url: '/education/booking',
    method: 'post',
    data: data
  })
}

export function updateBooking(data) {
  return request({
    url: '/education/booking',
    method: 'put',
    data: data
  })
}

export function cancelBooking(bookingId) {
  return request({
    url: '/education/booking/' + bookingId + '/cancel',
    method: 'put'
  })
}

export function delBooking(bookingId) {
  return request({
    url: '/education/booking/' + bookingId,
    method: 'delete'
  })
}
