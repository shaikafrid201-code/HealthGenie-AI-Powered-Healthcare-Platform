import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()],
  server: {
    host: 'localhost',
    port: 5175,
    hmr: {
      port: 5175,
    },
    proxy: {
      '/api': {
        target: 'http://127.0.0.1:8080',
        // Keep the original browser origin so backend CORS can validate against localhost/127.0.0.1:5175
        changeOrigin: false,
      }
    }
  }
})
