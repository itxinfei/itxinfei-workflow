<!--  图片上传 - 属性面板 -->
<template>
  <div class="fileUploadAttr">
    <div class="content">
      <div class="title">
        {{ attributeset.lab }}
      </div>
      <div v-if="attributeset.data" class="list">
        <div class="lab">字段标题：<span>最多30个字</span></div>
        <div>
          <t-input
            v-model="attributeset.data.title"
            type="text"
            size="small"
            :maxlength="30"
            placeholder="请输入"
          />
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">表单宽度：</div>
          <div class="slider">
            <t-slider v-model="attributeset.data.width" size="small" />
          </div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">表单列数</div>
          <div>
            <t-radio-group
              v-model="attributeset.data.defaultWidth"
              default-value="1"
              size="small"
              @change="widthChange"
            >
              <t-radio-button value="1">一列</t-radio-button>
              <t-radio-button value="2">两列</t-radio-button>
              <t-radio-button value="3">三列</t-radio-button>
              <t-radio-button value="4">四列</t-radio-button>
            </t-radio-group>
          </div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">文件大小：</div>
          <div>
            <t-input
              v-model="attributeset.data.fileSize"
              type="number"
              size="small"
              suffix="KB"
              placeholder="请输入长度"
            />
          </div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">多选文件：</div>
          <div>
            <t-input
              v-model="attributeset.data.maxFileNum"
              type="number"
              size="small"
              placeholder="请输入长度"
            />
          </div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">是否只读</div>
          <div><t-switch v-model="attributeset.data.isReadOnly" /></div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">列表显示</div>
          <div><t-switch v-model="attributeset.data.listDisplay" /></div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">列表搜索</div>
          <div><t-switch v-model="attributeset.data.searchDisplay" /></div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">搜索类型</div>
          <div>
            <t-select v-model="attributeset.data.searchType" size="small">
              <t-option
                v-for="item in SEARCH_TYPE"
                :key="item.key"
                :label="item.value"
                :value="item.key"
              />
            </t-select>
          </div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">显示标题</div>
          <div><t-switch v-model="attributeset.data.isShowTitle" /></div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">隐藏组件</div>
          <div><t-switch v-model="attributeset.data.isShow" /></div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">是否必填</div>
          <div><t-switch v-model="attributeset.data.isMust" /></div>
        </div>
        <div class="fx-sb fx-al-ct">
          <div class="lab">默认值</div>
          <div>
            <t-upload
              :action="fileUploadUrl"
              size="small"
              theme="image"
              :size-limit="{
                size: attributeset.data.fileSize * 1024 * 99,
                unit: 'KB'
              }"
              :max="attributeset.data.maxFileNum || 99"
              @success="uploadSuccess"
            />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
<script setup lang="ts">
import { ref, reactive, watch, onMounted, getCurrentInstance } from 'vue'
import { SEARCH_TYPE } from '@/constants'

const props = defineProps({
  arrtData: Object
})

const fileUploadUrl = ref(
  'https://service-bv448zsw-1257786608.gz.apigw.tencentcs.com/api/upload-demo'
)
// 获取APP根实例
const instance = getCurrentInstance()
const instances: any = instance.appContext.app
onMounted(() => {
  if (instances.$initConfig) {
    const { uploadConf } = instances.$initConfig
    fileUploadUrl.value = uploadConf.url
  }
})

let attributeset = reactive({ ...props.arrtData })
// 图片上传成功
const uploadSuccess = (val) => {
  console.log('图片上传成功', val)
  attributeset.data.defaultValue = val.response.url
}
// 处理列的调整宽度
const widthChange = (val) => {
  switch (val) {
    case '1':
      attributeset.data.width = 100
      break
    case '2':
      attributeset.data.width = 50
      break
    case '3':
      attributeset.data.width = 33.3
      break
    case '4':
      attributeset.data.width = 25
      break
  }
}
// 接收父级的方法
const emit: Function = defineEmits(['changeAttrHandle'])
// 同步调整attributeset
watch(
  () => props.arrtData,
  (val) => {
    attributeset = { ...val }
  },
  { deep: true }
)
// 监听整个表单的输入
watch(
  () => attributeset,
  (val) => {
    emit('changeAttrHandle', val)
  },
  { deep: true }
)
</script>
<style src="../../index.less" scoped></style>
