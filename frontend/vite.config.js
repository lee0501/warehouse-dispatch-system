import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],

  server: {
    proxy: { //react proxy to backend server
      // step1: define the proxy path, so frontend request : fetch('/api/employees/search')
      // requirest match to vite "http://localhost:5173/api/employees/search"
      // step2: define the target backend server, so vite saw '/api' can redirected to "http://localhost:8080/api/employees/search"
      // 這樣我們可以不用把網址寫死在前端程式碼裡，方便開發部署
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },

})
