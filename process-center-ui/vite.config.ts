import { defineConfig, loadEnv, type ConfigEnv, type UserConfig } from 'vite'
import { viteMockServe } from 'vite-plugin-mock'
import vue from '@vitejs/plugin-vue'
import vueJsx from '@vitejs/plugin-vue-jsx'
import svgLoader from 'vite-svg-loader'

import path from 'path'
import { fileURLToPath } from 'url'

const __dirname = path.dirname(fileURLToPath(import.meta.url))

// https://vitejs.dev/config/
export default defineConfig(({ mode }: ConfigEnv): UserConfig => {
  const { VITE_BASE_URL } = loadEnv(mode, __dirname)
  return {
    base: VITE_BASE_URL,
    define: {},
    resolve: {
      alias: {
        '@': path.resolve(__dirname, './src')
      }
    },

    css: {
      preprocessorOptions: {
        less: {
          modifyVars: {
            hack: `true; @import (reference) "${path.resolve(
              __dirname,
              'src/style/variables.less'
            )}";`
          },
          math: 'strict',
          javascriptEnabled: true
        }
      }
    },

    plugins: [
      vue(),
      vueJsx(),
      // vite-plugin-mock 3.x：只剩 dev 模式中间件（serve 时自动启用），
      // prod mock 改由入口 main.ts 在 PROD 构建下动态 import mockProdServer
      viteMockServe({
        mockPath: 'mock',
        enable: true,
        logger: true
      }),
      svgLoader()
    ],

    server: {
      port: 3000,
      host: '0.0.0.0',
      open: false,
      hmr: true,
      proxy: {
        '/api/v1/receiver': {
          target: 'http://localhost:8081',
          // target: 'http://172.16.43.97:8081/', // 罗的IP
          // target: 'http://localhost:8081/',
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/api/, '')
        },
        '/api': {
          target: 'http://mock.boxuegu.com/mock/3547/',
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/api/, '')
        }
      }
    }
    // ,
    // build: {
    //   // outDir: '../process-designer-ui/public', // '/Users/zhangjian/Desktop/itxinfei/process-designer-ui/public/',
    //   rollupOptions: {
    //     input: './src/build.ts',
    //     output: {
    //       // chunkFileNames: 'js/[name]-[hash].js',
    //       entryFileNames: 'build.js'
    //     }
    //   }
    // }
  }
})
