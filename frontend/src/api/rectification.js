import request from '../utils/request'

export const getRectifications = () => request.get('/rectifications')
export const getRectification = (id) => request.get(`/rectifications/${id}`)
export const submitRectification = (id, measure) => request.post(`/rectifications/${id}/submit`, { measure })
export const recheckRectification = (id, recheckerId, result, passed) => 
  request.post(`/rectifications/${id}/recheck`, { recheckerId, result, passed })
export const deleteRectification = (id) => request.delete(`/rectifications/${id}`)
