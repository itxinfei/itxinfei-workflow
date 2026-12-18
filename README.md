<p align="center"><img src="docs/brand/banner.png" alt="心飞流程 · ITXINFEI WORKFLOW" width="100%"/></p>

<h1 align="center">心飞流程</h1>

<p align="center">
  <b>基于 Activiti 8 流程引擎 + Lowcode 低代码的流程中心教学工程：运营后台 / 流程设计端 / 移动审批三端，覆盖流程图设计、表单设计、审批办理与流程状态图</b><br/>
  526 个 Java 文件、260 个 Vue 组件，Spring Boot 4.0.10 + JDK 25 + Activiti 8.8.2，Vue 3.5 + Vite 8
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-workflow/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-workflow/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-workflow/demo/design/"><b>🎨 流程设计端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-workflow/demo/mobile/"><b>📱 移动审批演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-workflow.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-workflow.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-workflow.pages.dev/demo/design/"><b>🎨 流程设计端演示</b></a> ·
  <a href="https://itxinfei-workflow.pages.dev/demo/mobile/"><b>📱 移动审批演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-workflow" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-workflow" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-workflow/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-workflow/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-workflow/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-workflow/members"><img src="https://gitee.com/itxinfei/itxinfei-workflow/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="docs/badges/jdk.svg" alt="Java 25"/>
  <img src="docs/badges/spring-boot.svg" alt="Spring Boot 4.0.10"/>
  <img src="docs/badges/license.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / demo123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「启动命令」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

定位：一套基于 Activiti 流程引擎 + Lowcode 低代码的流程中心，覆盖流程图设计、表单设计、审批办理与流程状态图，可作为 OA / 审批系统的学习与二次开发底座。

### 痛点与解法

| 你关心的 | 这套怎么解 |
|---|---|
| 审批流程写死在代码里，改一次发一次版 | Activiti7 流程引擎，流程可视化设计，改流程不改代码 |
| 开发人员和业务人员对流程的理解对不上 | 多模式流程图：开发版、业务横版、业务竖版 |
| 表单每个页面重写一遍 | Lowcode 低代码表单设计器，拖拽生成 |
| 加签、抄送、驳回等办理功能自己实现成本高 | 内置 22 个办理功能的开发范例 |

<div align="center">

  <div style="display: flex; align-items: center;">
    如果觉得 心飞流程 流程中心 对您有帮助的话，请帮忙在右上角点个⭐ Star 和 Fork，您的支持是 心飞流程 流程中心 变得更好最大的动力，请多多支持！
  </div>
</div>

在线演示：<https://itxinfei-workflow.pages.dev/demo/>（访问码 `itxinfei`，静态 mock 数据）



### 适用人群：

具备SpringBoot基础，且有一定Java项目经验的人群。



### 系统演示：

**业务人员流程设计器**

![img](README.assets/1.png)

**开发人员流程设计器**

![img](README.assets/2.png)

**表单设计器**

![img](README.assets/3.png)

**业务人员流程状态图**![img](README.assets/4.png)



### 项目学习收获：

1、熟悉BPMN 36种图例；

2、熟悉BPMN 条件分支、网关分支、协同分支的控制；

3、掌握BPMN图例绘制复杂流程图的能力

4、了解OA系统的特点和核心功能的开发过程

5、掌握Activiti7 加签、抄送、驳回等22个办理功能的开发能力

6、掌握Activiti7 流程状态图的开发能力

7、掌握Lowcode低代码表单开发能力

8、掌握Activiti与Lowcode低代码表单的整合能力

9、掌握一定的BPMN xml文件解析的能力

10、掌握一定的Activiti7 底层命令修改的能力

11、掌握一定的参数化单元测试的开发能力

12、掌握一定的编程式事务、事务传播的开发能力

13、掌握命令模式、责任链模式的开发能力

14、掌握Netty底层通信的开发能力

 

### 业务架构：

完整的审批功能，还远企业真实业务场景，让你掌握复杂业务逻辑的技术实现技巧，开发事半功倍

![img](README.assets/clip_image002.gif)

### 技术架构：

基于Activiti7流程引擎+Lowcode低代码的双前沿技术架构，让你掌握一线前沿技术

![img](README.assets/clip_image004.gif)

 

### 项目解决方案：

**解决方案一：多模式流程图绘制**

主流应用场景：

1、 开发人员流程图绘制

2、 业务人员横版流程图绘制

3、 业务人员竖版流程图绘制

企业技术难题：

1、 解决企业Activiti7开发流程设计器开发的技术+成本问题

2、 解决企业Activiti7业务流程设计器开发的技术+成本问题

核心技术优势：

1、 基于bpmn-js框架，定制化开发支持Activiti7的开发流程图设计器

2、 基于bpmn-js框架，定时和开发支持Activiti7的业务流程图设计器

3、 设计器生成的xml最终都支持按bpmn协议输出

 

**解决方案二：实时流程状态图**

主流应用场景：

1、 通过状态图查看当前流程的办理进度

2、 通过状态图了解流程的办理人信息

3、 通过状态图了解表单数据

企业技术难题：

1、 解决企业对流程状态图需求实现难的问题

2、 解决企业对流程状态图与自有表单整合与表单权限控制的问题

3、 解决企业通过流程状态控制流程办理功能按钮权限问题

核心技术优势：

1、 完全基于Activiti7表和API实现状态图的展示

2、 支持开发、业务两种流程图的状态显示

3、 完全基于bpmn-js框架实现状态图高亮、悬浮提示等功能扩展

 

**解决方案三：国产特色流程办理**

主流应用场景：

1、 OA/CRM/ERP系统请假、采购、调动等审批场景

2、 电商系统中退货、补货等场景

3、 金融/保险项目中不同产品不同的业务流程自动化控制场景

企业技术难题：

1、 解决任意节点跳转实现问题

2、 解决动态人员的加签、抄送、知会的实现问题

3、 解决不启动流程完成流程表单填写的问题

核心技术优势：

1、 基于Activiti7底层实现原理设计办理功能的实现

2、 基于Activiti7命令实现模式进行办理功能的开发

3、 提供场景国产办理功能的全套实现思路

 

**解决方案四：低代码表单**

主流应用场景：

1、 金融领域应用于客户服务、风险管理、内部审计、投资管理等场景

2、 医疗保险领域用于于患者管理、电子病历、预约管理等场景

3、 零售&电子商务领域应用于CRM、ERP等系统或场景

企业技术难题：

1、 解决企业表单设计器开发的技术+成本问题

2、 解决企业低代码表单与工作流引擎整合的问题

3、 解决低代码表单的自管理实现问题

核心技术优势：

1、 基于Mybatis-plus主流技术实现

2、 通过事务传播行为完美解决DML和DDL的隐式事务问题

3、 与工作流整合后的表单权限细粒度控制



### 环境要求：

> 以下为当前根 POM 与前端工程的实测基线（2026-12 复核）；下方课程正文中若出现 JDK 11 / node 16 等旧版本描述，为课程教学当时版本，实际构建以本节与 `itxinfei-workflow-center/pom.xml`、各前端 `package.json` / `.nvmrc` 为准。

- JDK：25（`itxinfei-workflow-center/pom.xml` 中 `java.version=25`、`maven.compiler.release=25`）
- Spring Boot：4.0.10（`spring-boot-starter-parent`）
- Activiti：8.8.2（`activiti.version`）
- 前端：Node.js 24.16.0（根 `.nvmrc`）、Vue 3.5.46、Vite 8.4.1
- MySQL：8.0+
- Redis：5.6+

## 关键数字

以下来自「项目学习收获」与环境要求，是工程与课程内容统计，不是性能压测数据：

- **36 种** BPMN 图例，**22 个** Activiti 办理功能（加签 / 抄送 / 驳回等）
- **9 项**学习收获，覆盖流程图、条件 / 网关 / 协同分支、表单、XML 解析
- **3 种**流程图绘制模式：开发版、业务横版、业务竖版
- 工程规模（实测）：**526 个 Java 文件**（`itxinfei-workflow-center`，1 个启动类、24 个 Mapper）、**260 个 Vue 组件**、484 个 JS/TS 文件；**3 个演示端**（admin / design / mobile）
- 环境基线：**JDK 25 / Spring Boot 4.0.10 / Activiti 8.8.2 / Node 24.16.0 / Vue 3.5 / Vite 8 / MySQL 8.0+ / Redis 5.6+**

## 启动命令

工程为前后端分离（流程中心后端 + Lowcode 前端），按下述环境准备后启动：

```bash
# 环境：JDK 25 / MySQL 8.0+ / Redis 5.6+ / Node 24.16.0
# 后端：cd itxinfei-workflow-center && mvn clean install，再启动 itxinfei-workflow-server 启动类（Spring Boot 4.0.10）
# 前端（三端，分别安装启动）：
#   cd process-center-ui  && npm install && npm run dev   # 运营后台（object-admin-pure）
#   cd process-designer-ui && npm install && npm run dev   # 流程设计器
#   cd process-form-ui     && npm install && npm run dev   # 表单设计器
```

> 各前端工程的 `package.json` 名称与端口以其自身配置为准；`properties-panel/` 为 bpmn-js 属性面板依赖库，不是独立启动应用。

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="运营后台 · 流程概览" width="100%">
</div>

<p align="center"><sub>运营后台 · 流程概览</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="运营后台 · 实例列表" width="100%">
</div>

<p align="center"><sub>运营后台 · 实例列表</sub></p>

<div align="center">
<img src="docs/screenshots/demo-design-01.png" alt="流程设计端 · 流程设计" width="100%">
</div>

<p align="center"><sub>流程设计端 · 流程设计</sub></p>

<div align="center">
<img src="docs/screenshots/demo-design-02.png" alt="流程设计端 · 表单设计" width="100%">

<p align="center"><sub>以上截图取自在线演示环境（全假数据，非生产实例）</sub></p>
</div>

<p align="center"><sub>流程设计端 · 表单设计</sub></p>

## 边界

- 这是 Activiti + 低代码的课程与开源项目，`docs/demo/` 提供 admin / design / mobile 三端静态 mock 演示（访问码 `itxinfei`，账号 `admin/demo123456`），不对接真实后端。
- README 中 `README.assets/` 的课程设计器截图为教学界面，`docs/screenshots/` 为在线演示站实拍，均非生产系统；未做生产级压测与安全审计。

## License

本项目基于 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0) 开源，详见根目录 [LICENSE](LICENSE)。

## 联系

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞
- Gitee：[gitee.com/itxinfei/itxinfei-workflow](https://gitee.com/itxinfei/itxinfei-workflow)

## 商业交付方案

本仓源码以 Apache-2.0 协议开源，可自由修改与商用，不收授权费。若需要在此基础上部署上线、按你的业务改造，或由我方承担交付，请先看方案：

- [在线查看方案](docs/paid/商业交付方案-workflow.md)　|　[下载 Word 版](docs/paid/商业交付方案-workflow.docx)
- 咨询与报价：itxinfei@gmail.com
