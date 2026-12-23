# 参与贡献

欢迎为 itxinfei-workflow 提 Issue 和 Pull Request。

## 提交 Issue

- 说明问题场景、复现步骤、期望行为与实际行为。
- 缺陷请附环境信息（JDK、Activiti 8.8.2 版本、node、MySQL / Redis 版本）。
- 功能建议请说明要解决的具体审批 / 流程场景问题。

## 提交 Pull Request

1. Fork 仓库，从 `master` 切出功能分支，如 `feat/countersign`。
2. 代码风格与现有模块保持一致，流程定义放资源目录，表单按低代码规范。
3. 提交信息用中文，格式 `type: 简述`（type 取 feat / fix / refactor / docs / chore）。
4. PR 描述写清改了哪些流程 / 表单、为什么改、怎么验证。

## 本地验证

准备好 JDK 11 / MySQL 8.0+ / Redis 5.6+ / node 16+，启动后端 `itxinfei-workflow-center` 与前端 `process-center-ui`，验证改动的流程能跑通再提交 PR。

## 约定

- 不提交包含真实账号、密钥、内网地址的配置。
- 版本变更以部署手册基线为准，不在 PR 里自行升降中间件版本。
