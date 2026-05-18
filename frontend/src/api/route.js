import request from '../utils/request'

export const getRoutes = () => request.get('/routes')
export const getRoute = (id) => request.get(`/routes/${id}`)
export const getRoutesByArea = (areaId) => request.get(`/routes/area/${areaId}`)
export const generateRoutes = (data) => request.post('/routes/generate', data)
export const createRoute = (data) => request.post('/routes', data)
export const updateRoute = (id, data) => request.put(`/routes/${id}`, data)
export const deleteRoute = (id) => request.delete(`/routes/${id}`)
