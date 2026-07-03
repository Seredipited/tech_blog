import request from './index'

export function login(username, password) {
  const params = new URLSearchParams()
  params.append('username', username)
  params.append('password', password)
  return request.post('/user/login', params)
}

export function register(data) {
  const params = new URLSearchParams()
  if (data.username) params.append('username', data.username)
  if (data.password) params.append('password', data.password)
  if (data.email) params.append('email', data.email)
  if (data.nickname) params.append('nickname', data.nickname)
  return request.post('/user/register', params)
}

export function getCurrentUser() {
  return request.get('/user/current')
}

export function getUser(id) {
  return request.get(`/user/${id}`)
}

export function updateProfile(data) {
  const params = new URLSearchParams()
  if (data.nickname) params.append('nickname', data.nickname)
  if (data.email) params.append('email', data.email)
  if (data.bio) params.append('bio', data.bio)
  if (data.avatar) params.append('avatar', data.avatar)
  if (data.website) params.append('website', data.website)
  if (data.github) params.append('github', data.github)
  if (data.company) params.append('company', data.company)
  if (data.location) params.append('location', data.location)
  if (data.representativeWorks) params.append('representativeWorks', data.representativeWorks)
  return request.put('/user/profile', params)
}

export function uploadAvatar(formData) {
  return request.post('/user/upload-avatar', formData)
}

export function logout() {
  return request.get('/user/logout')
}
