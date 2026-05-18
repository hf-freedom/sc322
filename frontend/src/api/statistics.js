import request from '../utils/request'

export const getLatestStatistics = () => request.get('/statistics/latest')
export const generateStatistics = () => request.post('/statistics/generate')
export const getStatisticsHistory = () => request.get('/statistics/history')
