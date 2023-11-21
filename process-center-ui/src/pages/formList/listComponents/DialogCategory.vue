<!-- 新增编辑弹窗 -->
<template>
  <t-dialog
    v-model:visible="formVisible"
    :width="680"
    :footer="false"
    :on-close="onClickCloseBtn"
    class="dialog-form"
  >
    <!-- 对话框头部 -->
    <template #header>
      <div class="dialog-header">
        <span class="dialog-title">{{ title }}</span>
        <span class="information">分类</span>
      </div>
    </template>
    <template #body>
      <!-- 表单内容 -->
      <t-form
        ref="form"
        :data="formData"
        :rules="rules"
        :label-width="80"
        on-cancel="onClickCloseBtn"
        :reset-type="resetType"
        @submit="onSubmit"
      >
        <t-form-item label="分类名称：" name="name" style="width: 90%">
          <t-input
            v-model="formData.name"
            class="wt-400"
            placeholder="请输入，不能重复"
            clearable
          >
          </t-input>
        </t-form-item>
      </t-form>
      <div style="margin-top: 30px; float: right">
        <button class="bt bt-grey btn-submit" @click="onClickCloseBtn">
          <span>取消</span>
        </button>
        <button theme="primary" type="submit" class="bt btn-submit">
          <span>确定</span>
        </button>
      </div>
      <!-- end -->
    </template>
  </t-dialog>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { MessagePlugin, ValidateResultContext } from 'tdesign-vue-next'
import { validateText, validateText10 } from '@/utils/validate'
import { saveApplication } from '@/api/application'
import { saveSystemUser } from "@/api/systemuser";
import { saveProcessCategory } from "@/api/process";
import { saveFormCategory } from "@/api/form";

const props = defineProps({
  visible: {
    type: Boolean,
    default: false
  },
  data: {
    type: Object,
    default: () => {
      return {}
    }
  },
  appId: {
    type: String,
    default: () => {
      return ''
    }
  },
  title: {
    type: String,
    default: '新建产品'
  }
})
const resetType = ref('empty')
const emit: Function = defineEmits(['handleClose', 'fetchCategoryData'])
const formVisible = ref(false)
const formData = ref({
  name: ''
})

const title = ref()
const form = ref()
const onSubmit = async (result: ValidateResultContext<FormData>) => {
  if (result.validateResult === true) {
    const params = {
      id: 'FORM_CATEGORY_ADD_OR_UPDATE',
      palyload: {
        ...formData.value,
        userAppId: props.appId
      }
    }
    const res: any = await saveFormCategory(params)
    if (res.success) {
      MessagePlugin.success('保存成功')
      emit('fetchCategoryData')
      onClickCloseBtn()
    } else {
      MessagePlugin.error(res.errorMessage)
    }
  }
}
// 关闭弹框
const onClickCloseBtn = () => {
  // 重置表单
  form.value.reset()
  formVisible.value = false
  emit('handleClose')
}
// 点击叉号关闭
// 监听器，监听props.visible的变化，控制弹框的显示隐藏
watch(
  () => props.visible,
  () => {
    formVisible.value = props.visible
    title.value = props.title
  }
)
// 监听器，给表单赋值
watch(
  () => props.data,
  (val) => {
    formData.value = JSON.parse(JSON.stringify(val))
  }
)

// 表单校验
const rules = {
  name: [
    {
      required: true,
      message: '请输入分类名称',
      type: 'error',
      trigger: 'blur'
    },
    {
      validator: validateText10,
      message: '请输入至少2个字符,至多50个字符',
      type: 'error',
      trigger: 'change'
    }
  ]
}
</script>
<style lang="less" scoped>
.btn-submit {
  margin-left: 15.5px;
  width: 60px;
  float: left;
}
.nickname {
  margin-right: 2px;
  z-index: 100;
  color: var(--color-bk4);
}
:deep(.t-textarea__limit) {
  color: var(--color-bk4);
  right: 10px;
}
.information {
  margin-left: 10px;
  font-weight: 400;
  font-size: 14px;
  color: var(--color-bk4);
}
// 弹框出现方式
.dialog-form {
  .t-dialog__wrap {
    .t-dialog__position .t-dialog--top {
      background-color: #fff;
    }
  }
}
</style>
