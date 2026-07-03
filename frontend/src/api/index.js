import axios from 'axios'

const instance = axios.create({
  baseURL: '/api',
  withCredentials: true
})

instance.interceptors.response.use(
  (res) => {
    if (res.data && res.data.code === 200) {
      return res.data.data
    }
    return Promise.reject(new Error(res.data.message || '请求失败'))
  },
  (error) => {
    return Promise.reject(error)
  }
)

export default instance
