import axios from 'axios';
import { ElLoading, ElMessage } from 'element-plus';

const loadingMap = new Map();

const axiosInstance = axios.create({
  baseURL: '/api',
  timeout: 10000,
});

axiosInstance.interceptors.request.use(
  (config) => {
    const loading = ElLoading.service({
      fullscreen: true,
      text: 'Loading...',
    });
    loadingMap.set(config, loading);
    return config;
  },
  (error) => {
    return Promise.reject(error);
  },
);

axiosInstance.interceptors.response.use(
  (response) => {
    const loading = loadingMap.get(response.config);
    if (loading) {
      loading.close();
      loadingMap.delete(response.config);
    }
    return response;
  },
  (error) => {
    const config = error.config;
    if (config) {
      const loading = loadingMap.get(config);
      if (loading) {
        loading.close();
        loadingMap.delete(config);
      }
    }

    const status = error.response?.status;
    const message =
      error.response?.data?.message || error.message || 'An error occurred';

    if (status) {
      ElMessage.error(`${status}: ${message}`);
    } else {
      ElMessage.error(message);
    }

    return Promise.reject(error);
  },
);

export default axiosInstance;
