<!-- 表单设计 -->
<template>
  <div class="formDesign">
    <FlowHeader @submitHandle="submitHandle" @routHandle="routHandle" />
    <component
      :is="templateName"
      :initData="{
        baseFormData: { ...baseFormData },
        formData: { ...formData }
      }"
    ></component>
  </div>
</template>

<script setup lang="ts">
import { ref, shallowRef, onMounted } from 'vue'
import { MessagePlugin } from 'tdesign-vue-next'
import { useRoute } from 'vue-router'
import FlowHeader from './components/FlowHeader.vue'
import FlowForm from './components/FlowForm.vue'
import BaseForm from './components/BaseForm.vue'
import { useFormData } from '@/store'
import { formDataes } from '@/api/form'

const store = useFormData()
// tab切换
const templateName = shallowRef(BaseForm)
const routHandle = (tg) => {
  templateName.value = tg === 'base' ? BaseForm : FlowForm // base 基础表单   from 表单设计
}
const route = useRoute()

onMounted(() => {
  if (route.query.id !== null) {
    getInfo()
  }
})
// 获取数据详情
const baseFormData = ref()
const formData = ref()
const getInfo = async () => {
  const id = route.query.id
  const params = {
    id: 'GET_MY_FORM',
    messageAuth: {
      tenant: 'tenant_itxinfei',
      currentUser: {
        userId: '1',
        userName: '张三',
        userGroups: ''
      }
    },
    palyload: {
      ids: id,
      query: ''
    }
  }
  await formDataes(params).then((res) => {
    const resData = res.data.res
    const context = JSON.parse(resData[0].context)
    baseFormData.value = context.baseFormData
    formData.value = context.formData
  })
}
// 数据提交
const submitHandle = async (tg?: string) => {
  const params = {
    id: 'CREATE_FORM_DIFINITION',
    messageAuth: {
      tenant: 'tenant_itxinfei',
      currentUser: {
        userId: '1',
        userName: '张三',
        userGroups: ''
      }
    },
    palyload: {
      formDetail: {
        baseFormData: store.getBaseFormData,
        formData: [
          {
            page: 1,
            type: 1,
            data: store.formData
          }
        ]
      }
    }
  }
  store.setSubmitFormData(params)
  console.log('输出数据：', tg, params)
  if (tg !== 'pre') {
    // 请求接口
    await formDataes(params).then((res) => {
      console.log(res)
      MessagePlugin.success('数据保存成功！！')
    })
  }
}
</script>
<style src="./index.less" scoped></style>
