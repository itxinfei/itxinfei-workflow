/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-workflow
 * 描述：vite 构建配置（vue-cli 时代 vue.config.js 的迁移替代，生产出 UMD 库 itxinfei.js）
 */
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { libInjectCss } from 'vite-plugin-lib-inject-css'
import { fileURLToPath, URL } from 'node:url'

// 生产构建以 UMD 库形式输出 itxinfei.js，落到宿主工程 process-center-ui/public/，
// 与原 vue.config.js 的 entry/output/outputDir 语义一致；开发态输出 dist 便于调试。
const isProdBuild = process.env.VITE_MODE === 'production' || process.argv.includes('build')

export default defineConfig(({ mode }) => {
  const prod = mode === 'production' || isProdBuild
  return {
    plugins: [vue(), libInjectCss()],
    resolve: {
      alias: {
        '@': fileURLToPath(new URL('./src', import.meta.url)),
      },
      // vue-cli/webpack 时代组件互引常省略 .vue 扩展名，vite 默认解析列表不含 .vue，
      // 不加这项会全部 UNRESOLVED_IMPORT
      extensions: ['.mjs', '.js', '.mts', '.ts', '.jsx', '.tsx', '.json', '.vue'],
    },
    build: {
      // 原 vue.config.js：productionSourceMap: false + css.extract:false（样式经 libInjectCss 注入 JS）
      sourcemap: false,
      cssCodeSplit: false,
      // 原 configureWebpack.performance：放宽体积告警（bpmn 相关资源较大）
      chunkSizeWarningLimit: 30000000,
      lib: {
        entry: prod ? './src/build.js' : './src/main.js',
        formats: ['umd'],
        name: 'itxinfei',
        fileName: () => 'itxinfei.js',
      },
      outDir: prod ? '../process-center-ui/public/' : 'dist',
    },
  }
})
