<!-- // 绘制开发者流程 -->
<template>
  <div class="itxinfei-workflow-container-box">
    <el-container>
      <el-header class="itxinfei-workflow-header" style="padding-top: 9px">
        <el-button-group style="line-height: 50px; float: left">
          <el-tooltip content="保存" placement="bottom" effect="light">
            <el-button size="small" @click="handleSaveShow">
              <Save color="#ababab" :size="18" />
            </el-button>
          </el-tooltip>
          <el-tooltip
            content="下载BPMN Xml文件"
            placement="bottom"
            effect="light"
          >
            <el-button size="small" @click="handleDownloadXml">
              <Download size="18" color="#ababab"></Download>
            </el-button>
          </el-tooltip>
          <el-tooltip content="下载流程图" placement="bottom" effect="light">
            <el-button size="small" @click="handleDownloadPic">
              <Image size="18" color="#ababab"></Image>
            </el-button>
          </el-tooltip>
        </el-button-group>
        <el-button-group
          style="line-height: 50px; float: left; margin: 0px 0px 0px 15px"
        >
          <el-tooltip content="撤销" placement="bottom" effect="light">
            <el-button size="small" @click="handleUndo">
              <Undo2 color="#ababab" :size="18" />
            </el-button>
          </el-tooltip>
          <el-tooltip content="恢复" placement="bottom" effect="light">
            <el-button size="small" @click="handleRedo">
              <Redo2Icon size="18" color="#ababab"></Redo2Icon>
            </el-button>
          </el-tooltip>
          <el-tooltip content="清空设计" placement="bottom" effect="light">
            <el-button size="small" @click="clearAll">
              <Eraser size="18" color="#ababab"></Eraser>
            </el-button>
          </el-tooltip>
        </el-button-group>
        <el-button-group
          style="line-height: 50px; float: left; margin: 0px 0px 0px 15px"
        >
          <el-tooltip content="左对齐" placement="bottom" effect="light">
            <el-button size="small" @click="handleAlign('left')">
              <AlignStartVertical color="#ababab" :size="18" />
            </el-button>
          </el-tooltip>
          <el-tooltip content="水平居中" placement="bottom" effect="light">
            <el-button size="small" @click="handleAlign('center')">
              <AlignCenterVertical color="#ababab" :size="18" />
            </el-button>
          </el-tooltip>
          <el-tooltip content="右对齐" placement="bottom" effect="light">
            <el-button size="small" @click="handleAlign('right')">
              <AlignEndVertical color="#ababab" :size="18" />
            </el-button>
          </el-tooltip>
          <el-tooltip content="上对齐" placement="bottom" effect="light">
            <el-button size="small" @click="handleAlign('top')">
              <AlignStartHorizontal color="#ababab" :size="18" />
            </el-button>
          </el-tooltip>
          <el-tooltip content="垂直居中" placement="bottom" effect="light">
            <el-button size="small" @click="handleAlign('middle')">
              <AlignCenterHorizontal color="#ababab" :size="18" />
            </el-button>
          </el-tooltip>
          <el-tooltip content="下对齐" placement="bottom" effect="light">
            <el-button size="small" @click="handleAlign('bottom')">
              <AlignEndHorizontal color="#ababab" :size="18" />
            </el-button>
          </el-tooltip>
        </el-button-group>
        <el-button-group
          style="line-height: 50px; float: left; margin: 0px 15px"
        >
          <el-tooltip content="缩小布局" placement="bottom" effect="light">
            <el-button size="small" @click="handleZoomOut">
              <el-icon size="18" color="#ababab"><ZoomOut /></el-icon>
            </el-button>
          </el-tooltip>
          <el-tooltip content="自适应布局" placement="bottom" effect="light">
            <el-button size="small" @click="handleZoom0">
              {{ zoom + "%" }}
            </el-button>
          </el-tooltip>
          <el-tooltip content="放大布局" placement="bottom" effect="light">
            <el-button size="small" @click="handleZoomIn">
              <el-icon size="18" color="#ababab"><ZoomIn /></el-icon>
            </el-button>
          </el-tooltip>
        </el-button-group>
        <el-button-group
          style="line-height: 50px; float: left; margin: 0px 15px 0px 0px"
        >
          <el-tooltip content="部署设计" placement="bottom" effect="light">
            <el-button size="small" @click="handlerDeployment">
              <el-icon size="18" color="#dc0118"><EggFried /></el-icon>
            </el-button>
          </el-tooltip>
          <el-tooltip content="启动流程" placement="bottom" effect="light">
            <el-button size="small" @click="handlerStartFlowShow">
              <el-icon size="18" color="#dc0118"><Clock12 /></el-icon>
            </el-button>
          </el-tooltip>
          <el-tooltip content="办理流程" placement="bottom" effect="light">
            <el-button size="small" @click="handlerAuthFlow">
              <el-icon size="18" color="#1c81f8"><Stamp /></el-icon>
            </el-button>
          </el-tooltip>
        </el-button-group>
        <el-button-group
          style="line-height: 50px; float: left; margin-top: -11px"
        >
          <el-tooltip content="开/关组件面板" placement="bottom" effect="light">
            <el-checkbox
              v-model="palette"
              @change="handlerPalette"
            ></el-checkbox>
          </el-tooltip>
        </el-button-group>
        <el-switch
          v-model="designViewer"
          inline-prompt
          @change="handleViewXml"
          style="
            float: right;
            margin-left: 15px;
            --el-switch-on-color: #13ce66;
            --el-switch-off-color: #ff4949;
            margin-top: -4px;
          "
          active-text="设计模式"
          inactive-text="源码模式"
        />
      </el-header>
      <el-main class="itxinfei-workflow-main">
        <div
          :class="{ show: designViewer, hide: !designViewer, designBody: true }"
        >
          <div id="container" class="itxinfei-workflow-container"></div>
          <div id="properties" class="itxinfei-workflow-properties"></div>
        </div>
        <div
          :class="{
            hide: designViewer,
            show: !designViewer,
            'itxinfei-workflow-code-body': true,
          }"
        >
          <highlightjs
            language="xml"
            :code="codeXml"
            style="white-space: pre-wrap; padding: 0px; margin: 0px"
            contenteditable="false"
          ></highlightjs>
        </div>
      </el-main>
    </el-container>
  </div>
  <OperateDialog
    buttonName="发起"
    ref="start"
    field-label=""
    field-name=""
    :fun="handlerStartFlow"
  ></OperateDialog>
  <el-dialog v-model="dialogFormVisible" title="保存设计流程">
    <el-form :model="formData" :rules="formDataRules" ref="formDataRef">
      <el-form-item label="名称" prop="name" :label-width="80">
        <el-input v-model="formData.name" autocomplete="off" />
      </el-form-item>
      <el-form-item label="描述" prop="description" :label-width="80">
        <el-input v-model="formData.description" autocomplete="off" />
      </el-form-item>
      <el-form-item label="图标" prop="icon" :label-width="80">
        <el-radio-group v-model="formData.icon">
          <el-radio v-for="(item, index) in icons" :key="index" :label="item">
            <img :src="item" />
          </el-radio>
        </el-radio-group>
      </el-form-item>
    </el-form>
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave"
          ><Save color="#fff" :size="18" />保存
        </el-button>
      </span>
    </template>
  </el-dialog>
  <UserTaskConfig
    ref="userTask"
    :tenant="tenant"
    :id="selectElement.id"
    :config="config"
  />
</template>
<script>
import OperateDialog from "./components/OperateDialog";
import UserTaskConfig from "./components/UserTaskConfig";
import {
  AlignCenterHorizontal,
  AlignCenterVertical,
  AlignEndHorizontal,
  AlignEndVertical,
  AlignStartHorizontal,
  AlignStartVertical,
  Download,
  Eraser,
  Image,
  EggFried,
  Redo2Icon,
  Save,
  Undo2,
  Clock12,
  Stamp,
  View,
} from "lucide-vue-next";
import BpmnModeler from "bpmn-js/lib/Modeler";
import {
  BpmnPropertiesPanelModule,
  BpmnPropertiesProviderModule,
} from "bpmn-js-properties-panel";
// 导入汉化包
import customTranslate from "@/components/customTranslate/customTranslate";
import activitiPropertiesProvider from "@/components/activiti";
import magicModdleDescriptor from "@/components/activiti/descriptors/activiti.json";
import {
  saveDevDesign,
  modelDeploment,
  startDevDesign,
  getDevDesign,
  processActionCancel,
} from "@/api/DevForDesignApi";
// 自定义palette
import customDevPaletteControlsModule from "@/components/palette/dev";
import customDevRenderer from "@/components/render/DevDesign";
import { getBusinessObject, is } from "bpmn-js/lib/util/ModelUtil";
import { PROCESS_ICONS } from "@/constants";
export default {
  name: "DesignDev",
  components: {
    UserTaskConfig,
    OperateDialog,
    EggFried,
    View,
    Stamp,
    Clock12,
    Undo2,
    Redo2Icon,
    Download,
    Image,
    Eraser,
    Save,
    AlignStartVertical,
    AlignCenterVertical,
    AlignEndVertical,
    AlignStartHorizontal,
    AlignCenterHorizontal,
    AlignEndHorizontal,
  },
  data() {
    return {
      // 每个节点的配置
      config: {
        // 每个节点的配置
        nodeConfig: {},
        // 全局表单配置
        forms: [],
      },
      selectElement: {
        id: "",
        element: null,
        bpmnModeler: null,
        businessObject: null,
      },
      tempTenantId: "",
      // 集成模式初始化的id
      initModelId: "",
      zoom: 100,
      codeXml: "",
      palette: true,
      designViewer: true,
      containerEl: null,
      propertiesEl: null,
      bpmnModeler: null,
      fileList: [],
      processInstanceId: null,
      dialogFormVisible: false,
      icons: PROCESS_ICONS,
      // 设计页面的办理按钮跳转页面配置
      configUrl: {
        viewerDev: "/#/viewer-dev/:id",
        handleDev: "/#/handler-dev/:id",
      },
      formData: {
        name: "",
        category: "",
        modelId: "",
        key: "",
        content: "",
        tenant: "",
        description: "",
      },
      formDataRules: {
        name: [
          {
            required: true,
            message: "名称是必填的",
            trigger: "blur",
          },
        ],
      },
    };
  },
  computed: {
    modelId() {
      return this.initModelId || this.$route.params.id;
    },
    category() {
      return this.$route.query.category;
    },
    tenant() {
      return this.tempTenantId || this.$route.query.tenant;
    },
    name() {
      return this.$route.query.name;
    },
  },
  mounted() {
    window.document.title = "开发人员流程设计器";
    this.containerEl = document.getElementById("container");
    this.propertiesEl = document.getElementById("properties");
    // 添加翻译组件
    var customTranslateModule = {
      translate: ["value", customTranslate],
    };
    this.bpmnModeler = new BpmnModeler({
      container: this.containerEl,
      propertiesPanel: {
        parent: this.propertiesEl,
      },
      additionalModules: [
        BpmnPropertiesPanelModule,
        BpmnPropertiesProviderModule,
        activitiPropertiesProvider,
        customTranslateModule,
        customDevPaletteControlsModule,
        customDevRenderer,
      ],
      moddleExtensions: {
        activiti: magicModdleDescriptor,
      },
    });
    // 监听事件
    let eventBus = this.bpmnModeler.get("eventBus");
    eventBus.on("element.contextmenu", (e) => {
      e.preventDefault();
      if (is(e.element, "bpmn:UserTask")) {
        let businessObject = getBusinessObject(e.element);
        let itxinfeiType = businessObject.get("itxinfeiType");
        e.element.translate = this.bpmnModeler.get("translate");
        this.$refs.userTask.show(this.bpmnModeler, businessObject, e.element);
        this.selectElement.id = e.element.id;
      }
    });
    let meta = this.$route.meta || {};
    this.tempTenantId = meta.tenant || "";
    this.initModelId = meta.id || "";
    if (meta.configUrl) {
      this.configUrl = meta.configUrl;
    }
    this.initData();
  },
  methods: {
    // 部署一个流程
    handlerDeployment() {
      var parms = { ...this.formData, _tenant: this.tenant };
      modelDeploment(parms).then((res) => {
        if (res.success) {
          if (res.data.deployId) {
            this.$notify.success({
              title: "提示",
              message: "部署成功",
              showClose: false,
            });
          }
        } else {
          let temp = res.errorMessage;
          let msg = temp;
          try {
            msg = eval("(" + temp + ")");
            msg = msg.msg || temp;
          } catch (e) {}
          this.$notify.error({
            title: "提示",
            message: msg,
            showClose: false,
          });
        }
      });
    },
    async initData() {
      let temp = true;
      if (this.modelId) {
        let _this = this;
        await getDevDesign({
          modelId: this.modelId,
          _tenant: this.tenant,
        }).then((res) => {
          this.formData = res.data.model;
          if (res.data.model.content) {
            _this.setContent(res.data.model.content);
            _this.config = JSON.parse(res.data.model.configJson);
            temp = false;
          } else {
            this.$notify.warning({
              title: "提示",
              message: "未找到对应的流程文件，为你新建了一个，开始设计吧~",
              showClose: false,
            });
          }
        });
      }
      if (temp) {
        this.initXml();
      }
    },
    initXml() {
      var initialDiagram =
        '<?xml version="1.0" encoding="UTF-8" standalone="yes"?> ' +
        '<definitions xmlns="http://www.omg.org/spec/BPMN/20100524/MODEL" ' +
        'xmlns:bpmndi="http://www.omg.org/spec/BPMN/20100524/DI" ' +
        'xmlns:dc="http://www.omg.org/spec/DD/20100524/DC" ' +
        'xmlns:di="http://www.omg.org/spec/DD/20100524/DI" ' +
        'xmlns:tns="http://www.activiti.org/testm1685269119653" ' +
        'xmlns:xsd="http://www.w3.org/2001/XMLSchema" ' +
        'xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" ' +
        'expressionLanguage="http://www.w3.org/1999/XPath" id="itxinfei_flow_' +
        new Date().getTime() +
        '" name="" ' +
        'targetNamespace="http://www.activiti.org/testm1685269119653" typeLanguage="http://www.w3.org/2001/XMLSchema">' +
        '<process id="itxinfei_process_' +
        new Date().getTime() +
        '" name="itxinfei_process" isExecutable="true">' +
        '   <startEvent id="StartEvent_1"/>' +
        '<userTask id="Activity_1xi315o">\n' +
        "      <incoming>Flow_109kst5</incoming>\n" +
        "    </userTask>\n" +
        '    <sequenceFlow id="Flow_109kst5" sourceRef="StartEvent_1" targetRef="Activity_1xi315o" />' +
        "</process>" +
        '<bpmndi:BPMNDiagram id="BPMNDiagram_1">' +
        '   <bpmndi:BPMNPlane id="BPMNPlane_1" bpmnElement="Process_1">' +
        '   <bpmndi:BPMNShape id="_BPMNShape_StartEvent_2" bpmnElement="StartEvent_1">' +
        '       <dc:Bounds height="36.0" width="36.0" x="173.0" y="102.0"/>' +
        "   </bpmndi:BPMNShape>" +
        '<bpmndi:BPMNShape id="Activity_1xi315o_di" bpmnElement="Activity_1xi315o">\n' +
        '        <dc:Bounds x="330" y="80" width="100" height="80" />\n' +
        "      </bpmndi:BPMNShape>\n" +
        '      <bpmndi:BPMNEdge id="Flow_109kst5_di" bpmnElement="Flow_109kst5">\n' +
        '        <di:waypoint x="209" y="120" />\n' +
        '        <di:waypoint x="330" y="120" />\n' +
        "      </bpmndi:BPMNEdge>" +
        "</bpmndi:BPMNPlane>" +
        "</bpmndi:BPMNDiagram>" +
        "</definitions>";
      this.setContent(initialDiagram);
    },
    async setContent(xml) {
      await this.bpmnModeler.importXML(xml);
      const canvasTemp = this.bpmnModeler.get("canvas");
      canvasTemp.zoom("fit-viewport");
      this.updateProcessId();
    },
    updateProcessId() {
      let rootElement;
      let id = "itxinfei_process_12_" + new Date().getTime();
      let elementRegistry = this.bpmnModeler.get("elementRegistry");
      let elements = elementRegistry._elements;
      for (let key in elements) {
        let element = elements[key].element;
        if (is(element, "bpmn:Process")) {
          rootElement = element;
          break;
        }
      }
      if (rootElement) {
        const modeling = this.bpmnModeler.get("modeling");
        modeling.updateProperties(rootElement, {
          id: id,
        });
      }
    },
    handlerAuthFlow() {
      if (this.processInstanceId) {
        let url = this.configUrl.handleDev;
        url = url.replace(":id", this.processInstanceId);
        window.open(url, "_blank");
      } else {
        this.$notify.warning({
          title: "提示",
          message: "你没有在当前页面中启动成功过流程，请先启动流程~",
          showClose: false,
        });
      }
    },
    handlerStartFlowShow() {
      this.$refs.start.show();
    },
    handlerStartFlow(data, messageAuth) {
      var parms = { ...this.formData, ...data, _tenant: this.tenant };
      return startDevDesign(parms, messageAuth).then((res) => {
        this.processInstanceId = res.data.processInstanceId;
        return res;
      });
    },
    handleRemove(file) {
      for (let i = 0; i < this.fileList.length; i++) {
        if (file.name === this.fileList[i].name) {
          this.fileList.splice(i, 1);
        }
      }
    },
    beforeRemove(file) {
      return this.$confirm(`确定移除 ${file.name}？`);
    },
    // 开关palette
    handlerPalette() {
      this.bpmnModeler.get("palette").toggle();
    },
    // 后退
    handleUndo() {
      this.bpmnModeler.get("commandStack").undo();
    },
    // 前进
    handleRedo() {
      this.bpmnModeler.get("commandStack").redo();
    },
    handleDownloadXml() {
      this.bpmnModeler.saveXML({ format: true }, (err, data) => {
        const dataTrack = "bpmn";
        const a = document.createElement("a");
        const name = `diagram.${dataTrack}`;
        a.setAttribute(
          "href",
          `data:application/bpmn20-xml;charset=UTF-8,${encodeURIComponent(
            data
          )}`
        );
        a.setAttribute("target", "_blank");
        a.setAttribute("dataTrack", `diagram:download-${dataTrack}`);
        a.setAttribute("download", name);
        document.body.appendChild(a);
        a.click();
        document.body.removeChild(a);
      });
    },
    async handleViewXml() {
      if (!this.designViewer) {
        const result = await this.bpmnModeler.saveXML({ format: true });
        const { xml } = result;
        this.codeXml = xml;
      }
    },
    handleDownloadPic() {
      this.bpmnModeler.saveSVG({ format: true }, (err, data) => {
        const dataTrack = "svg";
        const a = document.createElement("a");
        const name = `diagram.${dataTrack}`;
        a.setAttribute(
          "href",
          `data:application/bpmn20-xml;charset=UTF-8,${encodeURIComponent(
            data
          )}`
        );
        a.setAttribute("target", "_blank");
        a.setAttribute("dataTrack", `diagram:download-${dataTrack}`);
        a.setAttribute("download", name);
        document.body.appendChild(a);
        a.click();
        document.body.removeChild(a);
      });
    },
    handleZoom0() {
      this.zoom = this.bpmnModeler.get("canvas").zoom("fit-viewport") * 100;
    },
    handleZoomOut() {
      this.zoom = this.zoom - 10;
      if (this.zoom < 10) {
        this.zoom = 10;
      }
      this.bpmnModeler.get("canvas").zoom(this.zoom / 100);
    },
    handleZoomIn() {
      this.zoom = this.zoom + 10;
      this.bpmnModeler.get("canvas").zoom(this.zoom / 100);
    },
    handleAlign(pos) {
      var modeling = this.bpmnModeler.get("modeling");
      var selection = this.bpmnModeler.get("selection");
      var align = this.bpmnModeler.get("alignElements");

      if (!align) return this.$message.error("当前模式不支持自动对齐");
      if (modeling && selection) {
        const e = selection.get();
        if (!e || e.length <= 1)
          return this.$message.warning(
            "请按住 Shift 键选择多个元素之后，再对齐"
          );
        align.trigger(e, pos);
      }
    },
    clearAll() {
      var commandStack = this.bpmnModeler.get("commandStack");
      if (commandStack) {
        commandStack.clear();
      }
    },
    handleSaveShow() {
      this.dialogFormVisible = true;
    },
    async handleSave() {
      const result = await this.bpmnModeler.saveXML({ format: true });
      const { xml } = result;
      this.formData.content = xml;
      this.formData.configJson = JSON.stringify(this.config);
      this.formData.category = this.category;
      this.formData._tenant = this.tenant;
      if (!this.formData.category || !this.formData._tenant) {
        this.$notify.error({
          title: "提示",
          message: "分类和应用ID不能为空",
          showClose: false,
        });
        return;
      }
      saveDevDesign(this.formData)
        .then((res) => {
          this.formData.modelId = res.data.modelId;
          this.dialogFormVisible = false;
          this.$notify.success({
            title: "提示",
            message: "保存成功",
            showClose: false,
          });
        })
        .catch((res) => {
          this.$notify.error({
            title: "提示",
            message: "保存失败",
            showClose: false,
          });
        });
    },
  },
};
</script>
<style>
html,
body {
  padding: 0px;
  margin: 0px;
  overflow: hidden;
}
.bio-properties-panel-scroll-container {
  text-align: left;
}
.hide {
  display: none;
}
.show {
  display: block;
}
.itxinfei-workflow-header {
  border: none;
  background-color: #fefefe;
  height: 42px;
}
.itxinfei-workflow-code-body {
  border-top: 1px solid #dfdfdf;
  height: calc(100vh - 55px);
  text-align: left;
  background-color: #f6f6f6;
}
.itxinfei-workflow-container-box {
  height: 100vh;
  width: 100%;
  position: relative;
}
.itxinfei-workflow-main {
  padding: 0px;
  margin: 0px;
}
.itxinfei-workflow-container {
  border-top: 1px solid #dfdfdf;
  width: calc(100% - 263px);
  height: calc(100vh - 55px);
  float: left;
}
.itxinfei-workflow-properties {
  border: 1px solid #dfdfdf;
  height: calc(100vh - 53px);
  width: 260px;
  float: right;
}
.bio-properties-panel {
  display: block;
}
.bio-properties-panel-scroll-container {
  height: 100%;
}
.djs-palette.two-column.open {
  width: 105px;
}
.bjs-powered-by {
  display: none;
}
.bpmn-icon-parallel-mi-marker,
.bpmn-icon-sequential-mi-marker {
  display: none;
}
.djs-context-pad .group {
  display: block;
  clear: both;
}
.djs-context-pad .entry {
  float: left;
}
/*.djs-visual rect{*/
/*  -webkit-filter: drop-shadow(0 0 5px #afafaf);*/
/*}*/
</style>
