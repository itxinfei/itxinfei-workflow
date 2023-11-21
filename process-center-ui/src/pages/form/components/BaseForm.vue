<!-- 表单头 -->
<template>
  <div class="formDesign-content" @click.stop="checkSelectOpenState('close')">
    <t-space direction="vertical" size="large" class="baseFrom">
      <t-form ref="baseForm" :rules="rules" labelAlign="top" :label-width="80">
        <t-form-item name="icon">
          <div class="iconComp">
            <div
              :key="baseFormData.color"
              class="iconCont"
              :style="{ backgroundColor: baseFormData.color }"
            >
              <span class="icFont">
                <icon-font
                  v-if="baseFormData.icon.length <= 15"
                  :name="baseFormData.icon"
                  size="large"
                />
                <img
                  v-else
                  :key="iconNum"
                  :src="baseFormData.icon"
                  width="20"
                  alt=""
                />
              </span>
              <span class="icSet" @click.stop="checkSelectOpenState()">
                <icon-font name="edit-1" size="large" />
              </span>
            </div>
            <div v-show="iconSlelectShow" class="selectCont">
              <div class="iconSelectList" style="display: none">
                <div class="scorllBox">
                  <t-upload
                    action=""
                    :autoUpload="false"
                    @selectChange="iconSelect"
                  />
                </div>
              </div>
              <div
                class="colorSelectList fx fx-al-ct fx-sb"
                @click.stop="checkSelectOpenState('stop')"
              >
                <div class="fx-1">
                  <t-color-picker
                    v-model="baseFormData.color"
                    :color-modes="['monochrome']"
                    :inputProps="{ maxlength: 140 }"
                    @selectChange="openClolorPanel"
                  />
                </div>
                <div class="upload">
                  <t-upload
                    action=""
                    :autoUpload="false"
                    @selectChange="iconSelect"
                  />
                </div>
              </div>
            </div>
          </div>
        </t-form-item>
        <t-form-item label="表单名称：" tips="最多20字" name="formTitle">
          <t-input v-model="baseFormData.formTitle"></t-input>
        </t-form-item>
        <t-form-item label="所在分组：" name="groupId">
          <t-select v-model="baseFormData.groupId">
            <t-option
              v-for="item in groupOptions"
              :key="item.id"
              :label="item.name"
              :value="item.id"
            />
          </t-select>
        </t-form-item>
        <t-form-item label="表单说明： " tips="最多100字" name="formDescribe">
          <t-textarea
            v-model="baseFormData.formDescribe"
            placeholder="请输入流程说明"
            clearable
            :autosize="{ minRows: 5, maxRows: 5 }"
          />
        </t-form-item>
      </t-form>
    </t-space>
  </div>
</template>
<script setup lang="ts">
import { ref, reactive, watch, onMounted, watchEffect } from 'vue'
import { IconFont } from 'tdesign-icons-vue-next'
import { useRoute } from 'vue-router'
import { MessagePlugin } from 'tdesign-vue-next'
import { useFormData } from '@/store'
import { formDataes } from '@/api/form'

const store = useFormData()
// 默认图标库的图标列表
const iconSlelectShow = ref(false)
const checkSelectOpenState = (sg?: string) => {
  if (sg === 'stop') {
    return false
  }
  if (sg === 'close') {
    iconSlelectShow.value = false
    return false
  }
  iconSlelectShow.value = !iconSlelectShow.value
}

const props = defineProps({
  initData: Object
})

// 表单数据
const baseFormData = reactive({
  icon: 'chart-bubble',
  color: 'var(--color-main)',
  fromType: '0',
  formTitle: '',
  groupId: '',
  formDescribe: ''
})

// 分组下拉
const groupOptions = ref([
  { id: '1', name: '行政' },
  { id: '2', name: '财务' },
  { id: '3', name: '人事' },
  { id: '4', name: '其他' }
])
// 获取分组信息
const getGroupInfo = async (appId) => {
  const params = {
    id: 'FORM_CATEGORY_LIST',
    palyload: {
      userAppId: appId
    }
  }
  const res = await formDataes(params)
  if (res.code === 200) {
    groupOptions.value = res.data.result.data
  }
}

const route = useRoute()
onMounted(() => {
  if (route.query.appId) {
    getGroupInfo(route.query.appId)
  }
})

const rules = {
  formTitle: [{ required: true, message: '必填', type: 'blue' }],
  groupId: [{ required: true, message: '必填', type: 'blue' }]
}

// 选择颜色
const colorPanel = ref(false)
const openClolorPanel = () => {
  colorPanel.value = !colorPanel.value
}

// 选择图标
const iconNum = ref(1)
const iconSelect = (file) => {
  const type = file[0].type
  const size = file[0].size
  if (
    type !== 'image/png' &&
    type !== 'image/vnd.microsoft.icon' &&
    type !== 'image/jpeg' &&
    type !== 'image/svg+xml' &&
    type !== 'image/gif'
  ) {
    MessagePlugin.error('请上传格式为png、jpg、svg、jpeg、icon或gif图标')
    return
  }
  if (size >= 100 * 1024) {
    MessagePlugin.error('图标上传，不能超过 100 KB')
    return
  }
  console.log(file[0])
  const data = new Promise((resolve) => {
    const reader = new FileReader()
    reader.readAsDataURL(file[0])
    reader.onload = (e) => {
      resolve(e.target.result)
    }
  })
  data.then((res: string) => {
    baseFormData.icon = res
    iconNum.value = iconNum.value++
  })
}

// 初始数据处理 - 这个数据那接口有点延迟 所以需要监听一下
watchEffect(() => {
  // 初始赋值 - 如果是修改会自动赋值
  if (Object.keys(props.initData.baseFormData).length > 0) {
    for (const key in props.initData.baseFormData) {
      baseFormData[key] = props.initData.baseFormData[key]
    }
  }
})
// 监听整个表单的输入 并写入pina
watch(
  () => baseFormData,
  (val) => {
    store.setBaseFormData(val)
  },
  { deep: true }
)
</script>
<style src="../index.less" scoped></style>
<style lang="less" scoped>
.baseFrom {
  min-height: calc(100vh - 250px);
  position: relative;
  left: 50%;
  padding: 30px;
  width: 800px;
  box-sizing: content-box;
  background: #fff;
  transform: translateX(-50%);
  // 下面是基础设置的图标组件的相关样式 - start
  .iconComp {
    position: relative;
    margin: auto;
    .iconCont {
      position: relative;
      width: 60px;
      height: 60px;
      display: flex;
      flex-wrap: wrap;
      align-content: center;
      justify-content: center;
      border-radius: 4px;
      text-align: center;
      background-color: var(--color-main);
      .icFont {
        display: block;
        color: var(--color-white);
      }
      .icSet {
        position: absolute;
        cursor: pointer;
        width: 20px;
        height: 20px;
        line-height: 20px;
        font-size: 12px;
        text-align: center;
        box-sizing: content-box;
        border-radius: 100%;
        right: -4px;
        bottom: -4px;
        color: var(--color-bk5);
        background: var(--color-white);
      }
    }
    .selectCont {
      border: solid 1px #ccc;
      position: absolute;
      z-index: 99;
      background: #fff;
      left: 70px;
      top: 70px;
      width: 345px;
      .iconSelectList {
        .scorllBox {
          display: flex;
          flex-wrap: wrap;
          text-align: center;
          height: 450px;
          overflow-y: scroll;
          .iconList {
            width: 90px;
            overflow: hidden;
          }
        }
      }
      .colorSelectList {
        position: relative;
        background: var(--color-wirte);
        border-top: solid 1px #f4f4f4;
        padding: 8px 10px;
        .colList {
          display: inline-block;
          cursor: pointer;
          width: 30px;
          height: 30px;
          padding: 7px;
          span {
            display: inline-block;
            width: 100%;
            height: 100%;
            border-radius: 10px;
          }
        }
        .act {
          position: relative;
          &::before {
            position: absolute;
            content: '';
            display: inline-block;
            top: 3px;
            left: 3px;
            width: 22px;
            height: 22px;
            border-radius: 35px;
            border: solid 1px var(--color);
          }
        }
      }
      .colorPanel {
        position: relative;
        top: -1px;
        border: solid 1px #e8e8e8;
        padding: 4px;
        width: 30px;
        height: 31px;
        margin-right: 10px;
        border-radius: 4px;
        .colrCk {
          width: 100%;
          height: 100%;
          border-radius: 3px;
        }
      }
      .upload {
        margin-left: 15px;
        height: 32px;
        overflow: hidden;
      }
    }
  }
}
</style>
