import request from '../utils/request'

export const login = (data) => request.post('/users/login', data)
export const getUsers = () => request.get('/users')
export const getUser = (id) => request.get(`/users/${id}`)
export const getInspectors = (highRiskQualified) => request.get('/users/inspectors', { params: { highRiskQualified } })
export const getSafetyManager = () => request.get('/users/safety-manager')
export const createUser = (data) => request.post('/users', data)
export const updateUser = (id, data) => request.put(`/users/${id}`, data)
export const deleteUser = (id) => request.delete(`/users/${id}`)
