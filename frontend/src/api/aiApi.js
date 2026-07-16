import axiosClient from './axiosClient'

export const generateQuestions = (data) => axiosClient.post('/ai/generate', data)
