# 更新日志

本文件记录本仓库的版本变更。

## v0.1.1（2026-12-25）

### 修复

- fix: fastjson2全仓拉齐2.0.66（父POM属性与生成模板）
- fix: workflow server starter 的 spring-boot-maven-plugin 对齐 Boot 4.0.10
- fix(analytics): 修复 GitHub Pages 云统计信标未加载

### 文档与维护

- docs: 官网与演示链接切换到 Cloudflare Pages
- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(security): 新增安全策略，漏洞上报走邮箱而非 issue
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- style: 去重重复的 Noto Sans SC 字体声明
- build(ui): 同步 process-center / designer 的共享依赖构建产物
- style: 字体栈统一 Noto Sans SC 优先，清理商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- docs: 演示站文案 Activiti7 订正为 Activiti 8.8.2（对外口径与实际版本一致）
- refactor: 脚手架导出类与模板去 RuoYi 命名改 itxinfei，管理端页面改「脚手架集成」
- docs: 同步官网最新文案（流程中心口径纠错）
- chore: 同步 lockfile（依赖去 ^/~ 钉版后）
- chore: 同步两个 UI lockfile（TDesign 钉版 1.20.11）
- chore: TDesign 四处钉版 1.20.11，其余依赖去 ^
- chore: 去除整仓 -SNAPSHOT，版本转正式（规范禁止 SNAPSHOT）
- docs: 补 .github issue/PR 模板并放开 .github 忽略


## v0.1.0（2026-12-20）

首个开源快照，此前开发过程未打 tag。

### 近期提交
- docs: 按九段模板统一 README 结构并核对技术栈与合规边界 - refactor: 统一作者署名格式为 @author itxinfei - fix(itxinfei-workflow): 个人内网地址改为 localhost - fix(itxinfei-workflow): 清理个人本机路径与陈旧第三方引用 - fix(itxinfei-workflow): 清理残留第三方 @author - refactor(itxinfei-workflow): 去第三方血统并品牌化为 itxinfei（代码标识/署名/资产） - ci(analytics): 新增 Cloudflare Pages 自动部署 workflow（docs 变更触发，dedupe 省额度） - feat(analytics): 官网接入 Cloudflare Web Analytics 双轨埋点 - docs: 价目表补充声明——模板参考价，非最终报价（2026-12-18） - docs: 商业交付方案价格整体上浮 30%，年维护最低 1.5 万（2026-12-18）
