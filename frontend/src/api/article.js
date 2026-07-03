import request from './index'

export function list(params) {
  return request.get('/article/list', { params })
}

export function hot(limit = 5) {
  return request.get('/article/hot', { params: { limit } })
}

export function detail(id) {
  return request.get(`/article/${id}`)
}

export function create(data) {
  return request.post('/article/create', data)
}

export function update(data) {
  return request.put('/article/update', data)
}

export function remove(id) {
  return request.delete(`/article/${id}`)
}

export function like(id) {
  return request.post(`/article/${id}/like`)
}

export function unlike(id) {
  return request.delete(`/article/${id}/like`)
}

export function collect(id) {
  return request.post(`/article/${id}/collect`)
}

export function uncollect(id) {
  return request.delete(`/article/${id}/collect`)
}

export function liked() {
  return request.get('/article/liked')
}

export function collected() {
  return request.get('/article/collected')
}
