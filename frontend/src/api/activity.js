import request from './index'

export function list(params) {
  return request.get('/activity/list', { params })
}

export function detail(id) {
  return request.get(`/activity/${id}`)
}

export function register(id) {
  return request.post(`/activity/${id}/register`)
}

export function unregister(id) {
  return request.delete(`/activity/${id}/register`)
}

export function like(id) {
  return request.post(`/activity/${id}/like`)
}

export function unlike(id) {
  return request.delete(`/activity/${id}/like`)
}

export function collect(id) {
  return request.post(`/activity/${id}/collect`)
}

export function uncollect(id) {
  return request.delete(`/activity/${id}/collect`)
}
