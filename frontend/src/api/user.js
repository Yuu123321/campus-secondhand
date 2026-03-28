import request from '../utils/request'

export const register = (userData) => {
  return request.post('/user/register', userData)
}

export const login = (loginData) => {
  return request.post('/user/login', loginData)
}

export const getUserInfo = (id) => {
  return request.get('/user/info', { params: { id } })
}

export const updateUser = (userData) => {
  return request.put('/user/update', userData)
}