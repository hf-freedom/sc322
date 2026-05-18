import request from '../utils/request'

export const getDangers = () => request.get('/dangers')
export const getDanger = (id) => request.get(`/dangers/${id}`)
export const getDangersByArea = (areaId) => request.get(`/dangers/area/${areaId}`)
export const getUnclosedDangers = () => request.get('/dangers/unclosed')
export const submitDanger = (data) => request.post('/dangers', data)
export const updateDangerStatus = (id, status) => request.put(`/dangers/${id}/status`, { status })
export const deleteDanger = (id) => request.delete(`/dangers/${id}`)
