import axios from 'axios'

const API = axios.create({
  baseURL: import.meta.env.VITE_API_BASE || 'http://localhost:8080/api',
  timeout: 10000
})

// request interceptor for auth if needed (set token)
API.interceptors.request.use(config => {
  // if you use token, set here:
  // const token = localStorage.getItem('access_token')
  // if (token) config.headers.Authorization = `Bearer ${token}`
  return config
})

export default API
