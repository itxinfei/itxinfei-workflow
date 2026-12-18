<!-- 用户名密码登录 - 风格二 -->
<template>
  <div style="width: 100%;text-align: center">账号密码登录</div>
  <t-form
    ref="form"
    :class="['item-container', `login-${type}`]"
    :data="formData"
    :rules="FORM_RULES"
    label-width="0"
    @submit="onSubmit"
  >
    <!-- 密码登录 -->
    <template v-if="type == 2">
      <t-form-item name="account">
        <t-input
          v-model="formData.account"
          size="large"
          placeholder="账户"
          autocomplete="both"
          :format="formataccount"
          clearable
        >
          <template #prefix-icon>
            <t-icon name="user" />
          </template>
        </t-input>
      </t-form-item>

      <t-form-item name="password">
        <t-input
          v-model="formData.password"
          size="large"
          :type="showPsw ? 'text' : 'password'"
          clearable
          placeholder="密码"
          :format="formataccount"
          onkeyup="this.value=this.value.replace(/[^\w_]/g,'');"
          autocomplete="both"
        >
          <template #prefix-icon>
            <t-icon name="lock-on" />
          </template>
        </t-input>
      </t-form-item>

    </template>

    <t-form-item class="btn-container">
      <t-loading v-if="loadSt" indicator class="bt load"></t-loading>
      <button v-else class="bt" type="submit">登录</button>
    </t-form-item>
    <t-form-item style="margin-top: -40px">
      <div class="tip">仅用于IT培训教学使用，为保障您的个人信息安全，请勿向平台录入任何个人敏感信息（如手机号、身份证号等）！</div>
    </t-form-item>
  </t-form>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { MessagePlugin } from 'tdesign-vue-next'
import type { FormInstanceFunctions, FormRule } from 'tdesign-vue-next'
import { useCounter } from '@/hooks'
import { useUserStore } from '@/store'
import { userLogins, getUserInfo } from '@/api/user'
import { validatePhone, validateCode } from '@/utils/validate'
// tab切换数据
const userStore = useUserStore()
// 登录loadding
const loadSt = ref(false)

const INITIAL_DATA = {
  phone: '',
  account: 'demo',
  password: '888itxinfei.CN764%...',
  verifyCode: '',
  checked: false
}

const FORM_RULES: Record<string, FormRule[]> = {
  phone: [
    // 手机号校验
    {
      required: true,
      message: '请输入手机号',
      type: 'error',
      trigger: 'blur'
    },
    {
      validator: validatePhone,
      message: '请输入正确格式的手机号',
      type: 'error',
      trigger: 'blur'
    }
  ],
  account: [{ required: true, message: '账号必填', type: 'error' }],
  password: [{ required: true, message: '密码必填', type: 'error' }],
  verifyCode: [
    { required: true, message: '验证码必填', type: 'error' },
    {
      validator: validateCode,
      message: '请输入正确格式的验证码',
      type: 'error',
      trigger: 'blur'
    }
  ]
}

const type = ref(2)

const form = ref<FormInstanceFunctions>()
const formData = ref({ ...INITIAL_DATA })
const showPsw = ref(false)

const [countDown, handleCounter] = useCounter()

const changeId = (val: number) => {
  type.value = val
}

const router = useRouter()
const route = useRoute()

/**
 * 发送验证码
 */
const sendCode = () => {
  form.value.validate({ fields: ['phone'] }).then((e) => {
    if (e === true) {
      handleCounter()
    }
  })
}

const onSubmit = async ({ validateResult }) => {
  if (validateResult === true) {
    loadSt.value = true
    const params = {
      id: 'SYSTEM_USER_LOGIN',
      palyload: {
        username: formData.value.account,
        password: formData.value.password
      }
    }
    // 登录相关
    userLogins(params).then(async (res) => {
      if (res.code == 200) {
        // 用户token写入 pinia
        await userStore.login(res.data.result.token)
        // 获取用户信息 并存入pinia
        // const { data } = await getUserInfo()
        const data = {
          uid: res.data.result.id,
          username: res.data.result.name,
          admin: res.data.result.admin
        }
        userStore.setUserInfo(data)
        loadSt.value = false
        // 登录成功， 转入首页
        MessagePlugin.success('登录成功')
        const redirect = route.query.redirect as string
        const redirectUrl = redirect
          ? decodeURIComponent(redirect)
          : '/flowBis'
        router.push(redirectUrl)
      } else {
        loadSt.value = false
        MessagePlugin.success(res.errorMessage)
      }
    })
  }
}
const formatPhone = (val: string) => {
  return val.replace(/\s/g, '').replace(/(\d{3})\d{4}(\d{4})/, '$1****$2')
}
const formataccount = (val: string) => {
  return val.replace(/\s/g, '')
}
</script>

<style lang="less" scoped>
@import url('../index.less');
.tip {
  width: 100%;
  color:red;
  clear: both;
}
</style>
