<p align="center"><img src="docs/brand/banner.png" alt="心飞流程 · ITXINFEI WORKFLOW" width="100%"/></p>

<h1 align="center">心飞流程</h1>

<p align="center">
  <b>基于 Activiti 8 流程引擎 + Lowcode 低代码表单的流程中心教学与二次开发工程：流程设计、表单设计、审批办理、流程状态图三端协同</b><br/>
  单体后端（5 个一级 Maven 模块、1 个启动类、526 个 Java 文件）+ 运营后台 / 流程设计器 / 表单设计器三个 Vue3 前端，Spring Boot 4.0.10 + JDK 25 + Activiti 8.8.2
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

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / demo123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

审批流程如果写死在代码里，改一个节点就要重新发版；业务人员和开发人员对同一张流程图的理解也常常对不上。这套工程把流程引擎、可视化设计器和低代码表单拼在一起：开发人员用 bpmn-js 画 BPMN 流程图，业务人员看横版 / 竖版流程图，表单用拖拽设计器生成，审批办理（加签、抄送、驳回、跳转等）由 Activiti 引擎驱动。

| 你关心的事 | 心飞流程怎么处理 |
| --- | --- |
| 审批流程写死在代码里，改一次发一次版 | Activiti 8.8.2 流程引擎，流程定义可视化设计，改流程不改代码 |
| 开发与业务对流程图理解不一致 | 多模式流程图：开发版、业务横版、业务竖版，另带实时流程状态图 |
| 表单每个页面重写一遍 | Lowcode 低代码表单设计器（`process-form-ui`），拖拽生成并与流程整合 |
| 加签、抄送、驳回、任意跳转自己实现成本高 | 课程内置 22 个办理功能范例，基于 Activiti 命令模式实现 |
| 流程状态与表单数据、办理人对不上 | 基于 Activiti 表与 API 实现状态图高亮、悬浮提示与按钮权限 |
| 想先看三端界面又不想起后端 | `docs/demo/` 静态 mock（运营后台 / 流程设计 / 移动审批），访问码 `itxinfei` |

> 这是一套**教学与二次开发参考工程**，不是开箱即用的生产 OA：后端为单体流程中心（非微服务），前端三个工程技术栈不完全一致，完整跑通需要 MySQL 与相应配置，见文末[边界](#边界)。

---

## 三条主线

```text
设计主线   流程设计器 process-designer-ui（bpmn-js）→ BPMN XML → Activiti 部署
           表单设计器 process-form-ui（低代码）→ 表单定义 → 与流程节点绑定

办理主线   运营后台 process-center-ui（TDesign）→ 发起流程 → 待办 / 审批 → 加签 / 抄送 / 驳回 / 跳转
           移动审批 demo/mobile（静态演示）→ 查看待办与流程状态图

引擎主线   WorkflowServerApplication(8081) → Activiti 8.8.2（流程定义/实例/任务）→ MySQL 引擎表 + 业务表
```

以上是模块职责与调用关系的梳理。22 个办理功能、状态图高亮、低代码表单与引擎整合等运行时行为未在完整环境逐项验证，见文末[边界](#边界)。

---

## 关键数字

| 指标 | 结果 | 口径 |
| --- | --- | --- |
| 后端一级 Maven 模块 | **5 个** | 根 `itxinfei-workflow-center/pom.xml` 聚合 core-common / core-starter / api-appearance / api-web / core-components（2026-12-19 实测） |
| 可启动应用 | **1 个** | `WorkflowServerApplication`（workflow-server-spring-boot-starter，端口 8081） |
| Java 源文件 | **526 个** | 不含 `target/`，2026-12-19 实测 |
| Controller / Mapper | **3 个 / 24 个** | `*Controller.java` 与 `*Mapper.java` 实测 |
| 前端工程 | **3 个应用 + 1 个库** | admin（169 个 `.vue`）/ designer（25）/ form（34）+ properties-panel（bpmn-js 属性面板库） |
| 在线演示端 | **3 个** | 运营后台 / 流程设计端 / 移动审批，均为静态 mock（demo 目录另含 assets） |
| 流程办理范例 | **22 个** | 课程教学统计（加签 / 抄送 / 驳回 / 跳转等），来自项目教学说明 |
| 技术基线 | **Boot 4.0.10 / JDK 25** | Activiti 8.8.2 · MyBatis-Plus 3.5.18.1 · Vue 3.5 · Vite 8 · Node 24.16.0 |
| 构建验证 | **后端 compile 通过** | 2026-12-19 本机 `mvn -DskipTests compile` EXIT=0 |

<sub>数字来自仓库源码结构、`package.json` 与本机构建统计，不是性能压测数据；「22 个办理功能」「36 种 BPMN 图例」为课程教学口径。演示站只证明界面，不证明后端。</sub>

---

## 为什么选它

| 差异点 | 做到什么 |
| --- | --- |
| **流程设计器可定制** | 基于 bpmn-js 定制开发，支持开发版与业务横版 / 竖版流程图，生成 XML 按 BPMN 协议输出 |
| **实时流程状态图** | 基于 Activiti 表与 API 展示当前办理进度、办理人与表单数据，支持高亮与悬浮提示 |
| **国产特色办理功能** | 加签、抄送、知会、驳回、任意节点跳转、不启动流程先填表单等 22 个范例，基于 Activiti 命令模式实现 |
| **低代码表单整合** | `process-form-ui` 拖拽表单设计器，与工作流引擎整合，支持表单权限细粒度控制 |
| **三端前端工程齐全** | 运营后台（TDesign + ECharts）、流程设计器（Element Plus + bpmn-js）、表单设计器（TDesign）独立工程 |
| **教学脉络完整** | 从 BPMN 图例、条件 / 网关 / 协同分支到 Activiti 底层命令、事务传播、命令与责任链模式，适合学习与二次开发 |
| **附带三端可点演示** | `docs/demo/` 静态站覆盖运营后台、流程设计、移动审批，不起后端就能看界面原型 |

<details>
<summary>展开：后端模块与前端工程明细</summary>

### 后端模块（`itxinfei-workflow-center`，单体多模块）

| 模块 | 职责 |
| --- | --- |
| `itxinfei-workflow-core-common` | 公共能力：`core-common-cmd`（命令模式）、`core-message`（消息收发，含 receiver / sender）、`core-model`（模型） |
| `itxinfei-workflow-core-components` | 核心组件：`core-activiti`（Activiti 引擎封装）、`core-form`（低代码表单） |
| `itxinfei-workflow-core-starter` | Spring Boot Starter 集合：`workflow-server-spring-boot-starter`（**唯一启动模块**）、HTTP / TCP 消息收发 starter |
| `itxinfei-workflow-api-appearance` | 外观层 API（含 client / server 子模块，目录名 `apperance` 为历史拼写） |
| `itxinfei-workflow-api-web` | Web 层 API，含 `itxinfei-workflow-api-web-oa`（OA 场景） |
| `template/src` | 代码生成模板（RuoYi-Vue、Yanglao 两套），非运行时业务模块 |

### 前端工程

| 目录 | 包名 | 技术栈 | 说明 |
| --- | --- | --- | --- |
| `process-center-ui` | `itxinfei-workflow-admin` | Vue3 + Vite 8 + TDesign Vue Next + ECharts + Pinia | 运营后台，`dev` 脚本，vite 端口 3000 |
| `process-designer-ui` | `itxinfei-workflow-designer` | Vue3 + Vite + Element Plus + bpmn-js + @bpmn-io/properties-panel | 流程设计器，**仅提供 `build` 脚本，无 `dev`** |
| `process-form-ui` | `itxinfei-workflow-form` | Vue3 + Vite 8 + TDesign Vue Next + ECharts + Pinia | 低代码表单设计器，`dev` 脚本，vite 端口 3000 |
| `properties-panel` | `@bpmn-io/properties-panel` | bpmn-js 属性面板库 | 依赖库，不是独立启动应用 |

</details>

---

## 界面

> ⚠️ 以下为仓库自带静态演示站 `docs/demo/` 的 **mock 截图**（2026-12-15 用 Chrome 实拍），数据全为前端假数据，**不对接真实后端、非 192.168.20.88 运行环境**；真实流程实例与审批数据需后端部署后替换。移动审批端暂无截图。

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-01.png" alt="运营后台流程概览" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 流程概览</b> · 流程定义 / 实例入口（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-02.png" alt="运营后台实例列表" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 实例列表</b> · 审批实例与状态（mock）</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-design-01.png" alt="流程设计端流程设计" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>流程设计端 · 流程设计</b> · bpmn-js 画布（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-design-02.png" alt="流程设计端表单设计" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>流程设计端 · 表单设计</b> · 低代码表单拖拽（mock）</sub>
</td>
</tr>
</table>

完整可点界面见[在线演示](https://itxinfei-workflow.pages.dev/demo/)。`README.assets/` 下另有 7 张课程教学截图（开发版 / 业务版设计器、表单设计器、状态图与架构 GIF），为教学时期界面，与 `docs/screenshots/` 的在线演示实拍不同。

---

## 架构

```text
设计层   流程设计器 process-designer-ui（bpmn-js）· 低代码表单设计器 process-form-ui
接入层   运营后台 process-center-ui（TDesign + ECharts）· 移动审批 demo/mobile（静态演示）
引擎层   WorkflowServerApplication（8081）· Activiti 8.8.2 流程定义 / 实例 / 任务
办理层   22 个办理功能范例（待办 / 加签 / 抄送 / 驳回 / 跳转，命令模式）
数据层   MySQL（Activiti 引擎表 + 业务表，库 itxinfei-workflow-demo）
```

<p align="center"><img src="docs/workflow-architecture.svg" alt="心飞流程分层架构" width="92%"/></p>

<details>
<summary>展开：配置现状与口径说明</summary>

- 后端唯一启动模块为 `itxinfei-workflow-server-spring-boot-starter`，`application.yml` 端口 **8081**，应用名 `itxinfei-workflow-server-spring-boot-starter`。
- 数据源为 MySQL，库名 `itxinfei-workflow-demo`，URL 中主机用 `${ip}` 占位（文件内默认注释值 `192.168.200.129`，需替换为实际数据库 IP），账号密码走环境变量 `MYSQL_USERNAME` / `MYSQL_PASSWORD`。
- Activiti 配置：`database-schema-update: true`（启动时自动维护引擎表结构）、`history-level: full`、`check-process-definitions: false`（关闭启动自动部署）、`deployment-mode: never-fail`。
- 消息能力：内置邮件（SMTP，账号走 `EMAIL` / `EMAIL_PASSWORD` 环境变量）、TCP 消息（默认端口 10003）与 HTTP 消息接收 / 发送 starter，均为可选集成。
- 架构图 `docs/workflow-architecture.svg` 中「Activiti 7」为课程历史标注，**当前 `pom.xml` 实际版本为 Activiti 8.8.2**，以 pom 为准。
- 仓库**未检出 Redis 依赖**（2026-12-19 全量 pom 扫描），流程引擎与业务数据均落 MySQL；旧资料中「Redis 5.6+」并非当前后端必需。

</details>

---

## 技术栈

| 层 | 选型 |
| --- | --- |
| 后端 | JDK 25 · Spring Boot **4.0.10** · Activiti **8.8.2**（activiti-dependencies BOM） |
| 持久 | MyBatis-Plus 3.5.18.1（spring-boot4-starter + jsqlparser）· MySQL 驱动（版本由 Boot BOM 管理） |
| 工具 | Hutool 5.8.18 · fastjson 2.0.58 · Lombok · Netty（消息 starter）· JavaMail |
| 流程设计 | bpmn-js · bpmn-js-properties-panel · @bpmn-io/properties-panel（`process-designer-ui` / `properties-panel`） |
| 运营后台前端 | Vue 3.5 · Vite 8 · TypeScript · TDesign Vue Next · ECharts · Pinia · Vue Router · Axios（`process-center-ui`） |
| 表单设计前端 | Vue 3.5 · Vite 8 · TypeScript · TDesign Vue Next · ECharts · Pinia（`process-form-ui`） |
| 流程设计前端 | Vue 3 · Vite · Element Plus · bpmn-js · highlight.js（`process-designer-ui`） |
| 构建与 CI | Maven 多模块（根 POM 聚合 5 模块）· GitHub Actions（`ci.yml` 编译 + `deploy-cf-pages.yml` 官网部署）· 前端 npm / Vite |

<sub>版本取自后端根 `pom.xml`、各模块 `pom.xml` 与三个前端 `package.json` 实测（2026-12-19）；MySQL 运行版本以部署手册与现场环境为准。本工程为单体后端，未使用 Spring Cloud / Nacos / 网关。</sub>

---

## 启动

**前置环境**：JDK 25、Maven 3.9+、MySQL 8.0+（Activiti 引擎表由 `database-schema-update=true` 自动创建，仓库**未附带 SQL 脚本**，业务表与种子数据需按教学资料自行准备）、Node 24.16.0（根 `.nvmrc` 已固化；三个前端子目录无独立 `.nvmrc`）。邮件、TCP / HTTP 消息为可选能力，不启用不影响核心流程启动。

**第 1 步：准备数据库与环境变量。**

```bash
# 1) 建库（字符集建议 utf8mb4）
mysql -uroot -p -e "CREATE DATABASE IF NOT EXISTS \`itxinfei-workflow-demo\` DEFAULT CHARACTER SET utf8mb4;"
# 2) 配置数据源：编辑 workflow-server-spring-boot-starter/src/main/resources/application.yml
#    将 ${ip} 改为实际 MySQL 主机，并设置环境变量 MYSQL_USERNAME / MYSQL_PASSWORD
```

**第 2 步：构建并启动后端（端口 8081）。**

```bash
cd itxinfei-workflow-center
mvn -DskipTests clean install
# 启动唯一启动类（模块 itxinfei-workflow-server-spring-boot-starter）
mvn -pl itxinfei-workflow-core-starter/itxinfei-workflow-server-spring-boot-starter -am spring-boot:run
# 或在 IDE 运行 com.itxinfei.workflow.server.WorkflowServerApplication
```

> 2026-12-19 本机 `mvn -DskipTests compile` 通过；server 模块配置了 `spring-boot-maven-plugin`，也可 `mvn -pl ... -am package` 后运行 fat jar。首次启动 Activiti 会按 `database-schema-update=true` 维护引擎表，业务表缺失时相关接口可能报错，以启动日志为准。

**第 3 步：启动前端（三个工程分别安装依赖）。**

```bash
# 运营后台（vite 端口 3000）
cd process-center-ui && npm install && npm run dev

# 低代码表单设计器（vite 端口 3000，与后台同机需错开端口）
cd process-form-ui && npm install && npm run dev

# 流程设计器：当前 package.json 仅提供 build 脚本，没有 dev
cd process-designer-ui && npm install && npm run build
# 如需本地开发，可自行补充 vite dev 脚本或用 vite preview 预览构建产物
```

> `process-center-ui` 与 `process-form-ui` 的 vite 配置均为 `port: 3000`，同机同时启动需修改其中一个端口；`process-designer-ui` 的 `vite.config.ts` 未显式配置端口。前端调用后端的地址 / 代理以各工程 `vite.config.ts` 与环境变量为准，联调时指向 `http://localhost:8081`。

**配置替换提醒：**

- `application.yml` 中 `${ip}`、`${MYSQL_USERNAME}`、`${MYSQL_PASSWORD}`、`${EMAIL}`、`${EMAIL_PASSWORD}` 均为占位，部署必须替换或通过环境变量注入，不要把真实口令提交进仓库。
- 邮件 SMTP 默认指向 `smtp.126.com:465`（SSL），TCP 消息默认端口 10003，HTTP 消息接收端内置 JWT 令牌占位，生产前需更换。
- 开发默认配置不得直接用于生产；Activiti 自动建表仅适合开发 / 教学，生产环境应关闭 `database-schema-update` 并走版本化 DDL。

**只想看界面、不起后端：** 直接访问[在线演示](https://itxinfei-workflow.pages.dev/demo/)，入口访问码 `itxinfei`（Cloudflare 与 GitHub Pages 一致）；演示账号 `admin / demo123456` 已预填，直接点「登录」即可（静态演示不校验密码），所有写操作只在前端模拟。

> 以上启动步骤依据 `pom.xml`、`application.yml`、三个前端 `package.json` 与 `vite.config.ts` 整理；22 个办理功能、低代码表单与引擎整合未在完整环境逐项跑通，首次启动请以各服务日志为准。

---

## 文档与资源

| 内容 | 位置 |
| --- | --- |
| 在线演示（运营后台 / 流程设计 / 移动审批） | [`docs/demo/`](docs/demo/)（部署产物见官网 `/demo/`） |
| 分层架构图 | [`docs/workflow-architecture.svg`](docs/workflow-architecture.svg) |
| 课程教学截图（7 张，历史界面） | [`README.assets/`](README.assets/) |
| 后端工程 | [`itxinfei-workflow-center/`](itxinfei-workflow-center/) |
| 运营后台前端 | [`process-center-ui/`](process-center-ui/)（包名 `itxinfei-workflow-admin`） |
| 流程设计器前端 | [`process-designer-ui/`](process-designer-ui/)（包名 `itxinfei-workflow-designer`） |
| 表单设计器前端 | [`process-form-ui/`](process-form-ui/)（包名 `itxinfei-workflow-form`） |
| bpmn-js 属性面板库 | [`properties-panel/`](properties-panel/)（`@bpmn-io/properties-panel`，非应用） |
| 官网静态产物（Astro 构建） | [`docs/index.html`](docs/index.html)（源码在 Astro 母版工程，勿手改构建产物） |
| 商业交付方案 | [`docs/paid/商业交付方案-workflow.md`](docs/paid/商业交付方案-workflow.md)　|　[Word 版](docs/paid/商业交付方案-workflow.docx) |
| 贡献指南 | [`CONTRIBUTING.md`](CONTRIBUTING.md) |
| 开源协议 | [`LICENSE`](LICENSE)（Apache-2.0） |

---

## 边界

诚实说清楚，免得你踩坑：

- **教学 / 二次开发工程，不是开箱即用的生产 OA**：后端为单体流程中心，课程正文（学习收获、四个解决方案、环境要求）保留了教学时期的描述，部分旧版本号（如 Activiti7、JDK 11、Node 16）以当前 `pom.xml` / `package.json` 实测为准（Activiti 8.8.2、JDK 25、Node 24.16.0）。
- **演示站是静态 mock，不是可运行后端**：`docs/demo/` 三端数据全为前端假数据，不连 8081 后端，不能验证流程部署、审批流转、加签抄送与表单持久化。
- **未附带 SQL 脚本**（2026-12-19 实测 0 个 `.sql`）：Activiti 引擎表可由 `database-schema-update=true` 自动创建，但业务表、流程定义与种子数据需自行准备；仓库也未提供 docker-compose / Dockerfile。
- **前端工程形态不统一**：运营后台与表单设计器用 TDesign + Vite（均有 `dev`，默认 3000 端口），流程设计器用 Element Plus + bpmn-js 且**只有 `build` 脚本、没有 `dev`**；三个工程需分别 `npm install`，同机启动注意端口冲突。
- **集成点运行时效果未完整验证**：22 个办理功能、流程状态图、低代码表单与 Activiti 整合、邮件 / TCP / HTTP 消息、代码生成模板（RuoYi / Yanglao）以代码与配置为准，未在完整环境逐项跑通。
- **配置默认指向开发环境**：`application.yml` 中 `${ip}`、数据库与邮箱环境变量、HTTP 消息 JWT 占位不得直接用于生产；生产应关闭 Activiti 自动建表并使用版本化 DDL 与密钥管理。
- **无压测报告与安全审计**：关键数字是源码结构、`package.json` 与本机编译统计，不是性能或生产数据；接真实审批、邮件与消息前请自行完成容量、安全、密钥与备份评估。

---

## 开源版与商业交付

> 本仓商业交付方案（模块划分、价格、工期、验收口径与常见问题）：[在线查看方案](docs/paid/商业交付方案-workflow.md)　|　[下载 Word 版](docs/paid/商业交付方案-workflow.docx)

Apache-2.0 开源，源码自由使用，这部分不收费。上面边界那节是实话：开源版提供 Activiti 流程中心后端骨架、三个前端工程与教学范例，但业务表、流程模板、生产部署与联调仍需补齐。

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 流程引擎 | Activiti 8.8.2 后端 + 22 个办理功能范例 | 按真实审批场景跑通发起 / 审批 / 加签 / 抄送 / 驳回 / 跳转并出验证记录 |
| 前端 | 运营后台 + 流程设计器 + 表单设计器源码 | 按品牌与组织架构定制三端界面、移动端审批 |
| 表单 | 低代码表单设计器 | 与流程节点、权限、数据落库和外部系统打通 |
| 数据与部署 | 无 SQL / 无 compose | MySQL 业务表与流程模板初始化、Docker 编排与部署文档 |
| 集成 | 邮件 / TCP / HTTP 消息 starter | 钉钉 / 企业微信 / 飞书通知、单点登录与业务系统对接 |
| 业务改造 | 自己改 | OA / CRM / ERP 审批、请假采购、退货补货等流程按实际重做 |

常见合作方式：私有化部署、按审批流程定制、按年维护。

报价按模块算，不按仓库算。咨询写明「流程 商业咨询」，说清审批场景数量、并发规模与上线时间，我按这个出方案与报价。

## 授权与联系

本项目基于 [Apache License 2.0](LICENSE) 开源，可免费使用、修改与分发，详见 [LICENSE](LICENSE)。

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞（回复 `itxinfei-workflow` 获取演示入口与资料）
- Gitee：[gitee.com/itxinfei/itxinfei-workflow](https://gitee.com/itxinfei/itxinfei-workflow)
- GitHub：[github.com/itxinfei/itxinfei-workflow](https://github.com/itxinfei/itxinfei-workflow)

---

## FAQ

**这套工程是微服务吗？**
不是。后端 `itxinfei-workflow-center` 是单体多模块工程，只有一个启动类 `WorkflowServerApplication`（8081），未使用 Spring Cloud / Nacos / 网关；前端是三个独立 Vite 工程。

**流程设计器为什么 `npm run dev` 报错？**
`process-designer-ui` 的 `package.json` 当前只提供 `ui:check`、`ui:baseline`、`build` 三个脚本，没有 `dev`。本地开发可执行 `npm run build` 后用 `vite preview`，或自行在 `package.json` 补充 `dev: vite` 脚本；运营后台与表单设计器则有 `npm run dev`。

**数据库脚本在哪里？**
仓库未附带 `.sql` 文件。Activiti 引擎表可由 `database-schema-update=true` 在首次启动时自动创建；业务表、流程定义与种子数据需按教学资料或自行设计准备，生产环境建议关闭自动建表并走版本化 DDL。

**演示环境怎么进？**
入口 `https://itxinfei-workflow.pages.dev/demo/`（Cloudflare 与 GitHub Pages 同一访问码 `itxinfei`）；演示账号 `admin / demo123456` 已预填，直接点「登录」即可，全部数据是 mock，不连后端。GitHub Pages 为备用镜像。

**架构图里写的 Activiti 7 是版本错了吗？**
架构图 `docs/workflow-architecture.svg` 是课程时期绘制的历史图，标注「Activiti 7」；当前后端根 `pom.xml` 实际锁定 Activiti 8.8.2，技术选型与版本以 pom 为准。

**这套系统适合拿来做什么？**
作为 Activiti 流程引擎与低代码表单整合的学习 / 二次开发参考：看 BPMN 设计器、状态图、国产办理功能与表单引擎怎么接；可作为 OA / 审批系统的底座参考，不建议未经评估直接用于生产。

---

## 参与贡献

Issue 与 PR 都欢迎，方向先在 Issue 里聊清楚再动手。主分支统一为 `master`（不使用 `main`）；提交信息遵循 Conventional Commits（`type(scope): 中文简述`）；PR 前在 `itxinfei-workflow-center` 执行 `mvn -q -DskipTests clean package`，前端改动在对应工程执行 `npm run build`。详见 [`CONTRIBUTING.md`](CONTRIBUTING.md)。

---

<p align="center"><sub>心飞流程 · JDK 25 · Spring Boot 4.0.10 · Activiti 8.8.2 · Apache-2.0</sub></p>