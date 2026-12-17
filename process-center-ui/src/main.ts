// 项目入口文件
// vite-plugin-mock 3.x 不再自动注入 prod mock（旧版 prodEnabled/injectCode 已移除），
// 等价行为：PROD 构建下手动挂载 mock（dev 走 viteMockServe 中间件，二者不冲突）
if (import.meta.env.PROD) {
  await import('../mockProdServer')
}
import { createApp } from 'vue'

import TDesign from 'tdesign-vue-next'
import 'tdesign-vue-next/es/style/index.css'
import 'default-passive-events'
import './style/iconfont/iconfont.css'
import { store } from './store'
import router from './router'
import '@/style/index.less'
import './permission' // permission是路由权限控制

import App from './App.vue'

const app = createApp(App)
app.use(TDesign)
app.use(store)
app.use(router)
// app.use(mycom)

window.admin = app
app.mount('#app')
