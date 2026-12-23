<template>
  <el-drawer
      size="40%"
      v-model="drawer"
      :with-header="false"
      @closed="saveConfig"
  >
    <el-tabs class="tabs" v-model="showTab">
      <el-tab-pane name="form" label="表单权限">
        <FormConfig ref="fConfig" :tenant="tenant" :can-add="true" :config="config"/>
      </el-tab-pane>
    </el-tabs>
  </el-drawer>
</template>

<script>
import SelectUserDialog from './SelectUserDialog'
import FormConfig from './FormConfig'
import {updateElementName} from '@/utils/UpdateElementUtil'
import ButtonConfig from "@/views/components/ButtonConfig";

export default {
  name: "StarterConfig",
  components:{SelectUserDialog,FormConfig,ButtonConfig},
  props:{
    tenant:{
      type:String,
      default:''
    },
    ok:{
      type:Function,
      default:null
    },
    config:{
      type: Object,
      default: {}
    },
    id:{
      type: String,
      default: ''
    }
  },
  data() {
    return {
      name:'',
      showTab:'form',
      drawer:false
    }
  },
  watch:{
    id:function (newVal,oldVal){
      if(newVal){
        if(this.drawer){
          this.initPanel()
        }
      }
    }
  },
  methods: {
    saveConfig(){
      if(!this.id||this.id==''){
        return
      }
      let nodeConfig = this.config.nodeConfig[this.id]||{};
      this.config.nodeConfig[this.id]=nodeConfig
      this.$refs.fConfig.saveForm()
    },
    // 显示并初始化值
    show(bpmnModeler,businessObject,element){
      this.businessObject = businessObject;
      this.bpmnModeler = bpmnModeler;
      this.element = element;
      this.drawer = true
    },
    // 开始初始化面板
    initPanel(){
      let nodeConfig = this.config.nodeConfig[this.id]||{};
      this.name = this.businessObject.get('name')
      if(this.drawer){
        this.$nextTick(()=>{
          this.$refs.fConfig.initForm(this.id)
        })
      }
    }
  }
}
</script>

<style scoped>
.top30 {
  margin-top: 30px;
}
.tabs {
  --el-font-size-base:16px;
}
.pane{
  text-align: left;
  --el-font-size-base:12px;
}
.title{
  width: 100%;
}
.title b{
  font-size:14px;
  font-family: 'Noto Sans SC','PingFang SC','Microsoft YaHei',sans-serif;
  font-weight:700;
  color: #000;
  display: block;
  margin: 8px 0px;
}
.title span{
  font-size:13px;
  font-family: 'Noto Sans SC','PingFang SC','Microsoft YaHei',sans-serif;
  font-weight:400;
  color:#999999;
  display: block;
}
</style>
