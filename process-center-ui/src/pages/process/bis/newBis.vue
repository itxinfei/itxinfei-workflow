<template>
  <div id="flowBis" :key="flowKey" style="margin-top: -25px"></div>
</template>
<script setup>
import '/public/itxinfei.js'
import { onMounted, onUnmounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { getWorkflowBaseUrl } from '@/constants'

const createDesign = window.createDesign

const url = window.location.href
const params = {}
const regex = /[?&]([^=#]+)=([^&#]*)/g
let match
while ((match = regex.exec(url))) {
  const key = decodeURIComponent(match[1])
  const value = decodeURIComponent(match[2])
  params[key] = value
}
// 路由
const router = useRouter()
const currentRoutePath = ref('')
const currentRouteName = router.currentRoute.value.name
const currentRouteList = router.currentRoute.value.matched
for (let i = 0; i < currentRouteList.length; i++) {
  if (currentRouteList[i].name === currentRouteName) {
    currentRoutePath.value = currentRouteList[i].path
  }
}
const mode = ref('newBis')
if (params.id) {
  mode.value = 'editBis'
}
const flowKey = ref('')
flowKey.value = mode.value + params.id ? params.id : new Date().getTime()
const config = {
  routerName: mode.value,
  routerPath: currentRoutePath.value,
  routerMeta: {
    integration: true,
    id: params.id,
    tenant: params.tenantId,
    currentRoutePath: currentRoutePath.value,
    configUrl: {
      dev: '/#/flowBis/editDev?id=:id',
      handleBis: '/#/flowInstance/handle?id=:id',
      handleDev: '/#/flowInstance/handle?id=:id'
    }
  },
  serverUrl: getWorkflowBaseUrl()
}
let app = null
onMounted(() => {
  app = createDesign(config)
  app.mount('#flowBis')
})
</script>
<style>
#flowBis .itxinfei-workflow-main {
  background-color: white !important;
}
#flowBis .itxinfei-workflow-container {
  width: 100%;
}
</style>
<style scoped>
.top .topBox .t-layout__sider .czri-sidebar-layout .czri-side-nav {
  position: relative;
}
.top .topBox .t-layout__sider .t-menu__item {
  color: #ffffff;
}
.top .topBox .t-layout__sider .t-is-active {
  color: #333333;
}
.top .topBox .t-layout__sider {
  margin-top: 40px;
}
.t-layout__sider .czri-sidebar-layout .czri-side-nav {
  width: 232px !important;
}
.top .topBox .czri-sidebar-layout .czri-side-nav .t-menu__operations {
  margin-bottom: 15px;
}
.hp-handler-body .hp-handler-header {
  padding: 0px 0px;
  --el-header-padding: 0px 0px;
}
.hp-handler-header .el-card__body {
  padding: 20px 0px;
}
#pane-flow,
#pane-form {
  height: 80vh;
}
.itxinfei-workflow-handler-button {
  color: #ffffff;
  border: none;
  background: #00b799;
  /*background: linear-gradient(to right, #fa6c9f 0, #ffe140 80%, #ffe140 100%);*/
  /*-webkit-filter: drop-shadow(0 1px 3px #666666);*/
}
</style>
