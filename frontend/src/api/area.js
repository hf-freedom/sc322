import request from '../utils/request'

export const getAreas = () => request.get('/areas')
export const getArea = (id) => request.get(`/areas/${id}`)
export const getHighRiskAreas = () => request.get('/areas/high-risk')
export const createArea = (data) => request.post('/areas', data)
export const updateArea = (id, data) => request.put(`/areas/${id}`, data)
export const lockArea = (id, reason) => request.post(`/areas/${id}/lock`, { reason })
export const suspendArea = (id, reason) => request.post(`/areas/${id}/suspend`, { reason })
export const unlockArea = (id) => request.post(`/areas/${id}/unlock`)
export const deleteArea = (id) => request.delete(`/areas/${id}`)
