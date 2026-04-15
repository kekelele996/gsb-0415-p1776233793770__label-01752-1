import request from './request'

export const applyAdoption = (data) => request.post('/adoption/apply', data)
export const getMyApplications = () => request.get('/adoption/my')
export const getApplicationDetail = (id) => request.get(`/adoption/detail/${id}`)
export const cancelApplication = (id) => request.delete(`/adoption/cancel/${id}`)
