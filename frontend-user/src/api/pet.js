import request from './request'

export const getPetList = (params) => request.get('/pet/list', { params })
export const getPetDetail = (id) => request.get(`/pet/detail/${id}`)
export const getBreeds = () => request.get('/pet/breeds')
