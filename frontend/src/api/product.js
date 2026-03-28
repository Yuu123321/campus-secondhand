import request from '../utils/request'

export const publishProduct = (productData) => {
  return request.post('/product/publish', productData)
}

export const getProductList = (page, size) => {
  return request.get('/product/list', { params: { page, size } })
}

export const getProductDetail = (id) => {
  return request.get('/product/detail', { params: { id } })
}

export const updateProduct = (productData) => {
  return request.put('/product/update', productData)
}

export const deleteProduct = (id) => {
  return request.delete('/product/delete', { params: { id } })
}

export const getProductsByUserId = (userId, page, size) => {
  return request.get('/product/user', { params: { userId, page, size } })
}