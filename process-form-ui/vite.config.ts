import { ConfigEnv, UserConfig, loadEnv } from 'vite'
import vue from '@vitejs/plugin-vue'
import vueJsx from '@vitejs/plugin-vue-jsx'
import svgLoader from 'vite-svg-loader'
import { fileURLToPath, URL } from 'node:url'

const CWD = process.cwd()

export default ({ mode }: ConfigEnv): UserConfig => {
  const { VITE_BASE_URL } = loadEnv(mode, CWD)
  return {
    base: './', // VITE_BASE_URL
    define: {},
    resolve: {
      alias: {
        '@': fileURLToPath(new URL('./src', import.meta.url))
      }
    },

    css: {
      preprocessorOptions: {
        less: {
          modifyVars: {
            hack: `true; @import (reference) "${fileURLToPath(new URL('./src/style/index.less', import.meta.url))}";`
          },
          math: 'strict',
          javascriptEnabled: true
        }
      }
    },

    plugins: [vue(), vueJsx(), svgLoader()],

    server: {
      port: 3000,
      host: '0.0.0.0',
      open: false,
      hmr: true,
      proxy: {
        '/api/v1/receiver': {
          target: 'http://localhost:8081', // 测试环境的IP
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/api/, '')
        },
        '/api': {
          target: 'http://mock.boxuegu.com/mock/3547/',
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/api/, '')
        }
      }
    },
    build: {
      outDir: '../process-designer-ui/public', // '/Users/zhangjian/Desktop/itxinfei/process-designer-ui/public/',
      rollupOptions: {
        input: './src/build.ts',
        output: {
          // chunkFileNames: 'js/[name]-[hash].js',
          assetFileNames: 'assets/[name].[ext]',
          entryFileNames: 'build.js'
        }
      }
    }
  }
}
