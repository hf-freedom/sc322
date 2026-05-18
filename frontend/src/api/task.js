import request from '../utils/request'

export const getTasks = () => request.get('/tasks')
export const getTask = (id) => request.get(`/tasks/${id}`)
export const getTasksByInspector = (inspectorId) => request.get(`/tasks/inspector/${inspectorId}`)
export const assignTask = (data) => request.post('/tasks/assign', data)
export const startTask = (id) => request.post(`/tasks/${id}/start`)
export const completeTask = (id, checkResult) => request.post(`/tasks/${id}/complete`, { checkResult })
export const escalateTask = (id, reason) => request.post(`/tasks/${id}/escalate`, { reason })
export const checkTimeoutTasks = () => request.post('/tasks/check-timeout')
export const deleteTask = (id) => request.delete(`/tasks/${id}`)
