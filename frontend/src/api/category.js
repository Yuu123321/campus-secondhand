import request from '../utils/request'

export const getCategoryList = () => {
  return request.get('/category/list')
}

export const getCategoryDetail = (id) => {
  return request.get('/category/detail', { params: { id } })
}

export const getChildCategories = (parentId) => {
  return request.get('/category/children', { params: { parentId } })
}