import request from '../utils/request'

export const getEquipments = () => request.get('/equipments')
export const getEquipment = (id) => request.get(`/equipments/${id}`)
export const getEquipmentsByArea = (areaId) => request.get(`/equipments/area/${areaId}`)
export const createEquipment = (data) => request.post('/equipments', data)
export const updateEquipment = (id, data) => request.put(`/equipments/${id}`, data)
export const deleteEquipment = (id) => request.delete(`/equipments/${id}`)
