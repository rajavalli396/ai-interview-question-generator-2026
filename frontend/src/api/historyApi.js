import axiosClient from './axiosClient'

export const getHistory = () => axiosClient.get('/history')

export const deleteHistory = (id) => axiosClient.delete(`/history/${id}`)
