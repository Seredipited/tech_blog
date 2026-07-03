import request from './index'

export function listByArticle(articleId) {
  return request.get(`/comment/article/${articleId}`)
}

export function listByActivity(activityId) {
  return request.get(`/comment/activity/${activityId}`)
}

export function create(data) {
  return request.post('/comment/create', data)
}

export function remove(id) {
  return request.delete(`/comment/${id}`)
}

export function like(id) {
  return request.post(`/comment/${id}/like`)
}

export function unlike(id) {
  return request.delete(`/comment/${id}/like`)
}
