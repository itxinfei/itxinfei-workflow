<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI WORKFLOW" width="100%"/></p>

<h1 align="center">ITXINFEI WORKFLOW</h1>

<p align="center">
  <b>A workflow-center teaching project built on Activiti 8 + Lowcode: admin console, process designer and mobile approval, covering flow design, form design, approval handling and process status diagrams</b><br/>
  526 Java files, 260 Vue components · Spring Boot 4.0.10 + JDK 25 + Activiti 8.8.2 · Vue 3.5 + Vite 8
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-workflow/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-workflow/demo/admin/"><b>🖥 Admin demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-workflow/demo/design/"><b>🎨 Designer demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-workflow/demo/mobile/"><b>📱 Mobile demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-workflow.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-workflow.pages.dev/demo/admin/"><b>🖥 Admin demo</b></a> ·
  <a href="https://itxinfei-workflow.pages.dev/demo/design/"><b>🎨 Designer demo</b></a> ·
  <a href="https://itxinfei-workflow.pages.dev/demo/mobile/"><b>📱 Mobile demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-workflow" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-workflow" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-workflow/releases">Releases</a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demos use static mock data and do not connect to a real backend. Access code <code>itxinfei</code> (identical on Cloudflare and GitHub Pages); demo account <code>admin / demo123456</code> is prefilled — just click “Sign in”. To run the full stack locally, follow “Quick start”. GitHub Pages is the backup mirror.</sub></p>

---

## Overview

ITXINFEI WORKFLOW (心飞流程) is a course-grade workflow center built on the **Activiti** process engine and a **Lowcode** form designer. It covers visual flow design, drag-and-drop form design, approval handling (countersign, CC, reject, jump, etc.) and live process status diagrams, and can serve as a learning base or a secondary-development foundation for OA / approval systems.

The Chinese README keeps the full course text (learning outcomes, business/technical architecture, four solution write-ups and environment setup) below the top section.

## Key numbers

- **36** BPMN diagram elements, **22** Activiti handling functions (countersign / CC / reject / etc.).
- **3** flow-chart modes: developer view, business horizontal view, business vertical view.
- **526 Java files** in `itxinfei-workflow-center` (1 boot application class, 24 Mappers), **260 Vue components** and 484 JS/TS files.
- **3 static demo clients**: admin console, process designer, mobile approval.
- Baseline: **JDK 25 / Spring Boot 4.0.10 / Activiti 8.8.2 / Node 24.16.0 / Vue 3.5 / Vite 8 / MySQL 8.0+ / Redis 5.6+**.

## Tech stack

| Layer | Selection (from module poms / package.json) |
| --- | --- |
| Backend framework | Spring Boot 4.0.10 (`spring-boot-starter-parent`), JDK 25 |
| Workflow engine | Activiti 8.8.2 (`activiti-dependencies`) |
| Persistence | MyBatis-Plus (`mybatis-plus-spring-boot4-starter` + jsqlparser), MySQL |
| Cache | Redis |
| Backend modules | `itxinfei-workflow-core-common`, `itxinfei-workflow-core-components` (activiti / form), `itxinfei-workflow-core-starter`, `itxinfei-workflow-api-web`, `itxinfei-workflow-api-appearance` |
| Frontend | Vue 3.5.46 + Vite 8.4.1 (three apps: `process-center-ui`, `process-designer-ui`, `process-form-ui`) |
| Flow diagram | bpmn-js (custom designer), `properties-panel` (@bpmn-io/properties-panel) |
| Node baseline | 24.16.0 (root `.nvmrc`) |

> Some course text in the Chinese README still mentions older versions (JDK 11 / node 16 / Activiti 7). Those are the versions used at teaching time; the actual build follows `itxinfei-workflow-center/pom.xml`, each frontend `package.json` and the root `.nvmrc`.

## Quick start

The project is a separated frontend/backend setup. Prepare JDK 25, MySQL 8.0+, Redis 5.6+ and Node 24.16.0, then:

```bash
# Backend: build itxinfei-workflow-center and start the itxinfei-workflow-server boot class
cd itxinfei-workflow-center && mvn clean install

# Frontend (three apps, install and start separately)
cd process-center-ui   && npm install && npm run dev   # admin console
cd process-designer-ui && npm install && npm run dev   # process designer
cd process-form-ui     && npm install && npm run dev   # form designer
```

The exact frontend package names and ports follow each app's own configuration. `properties-panel/` is a bpmn-js properties-panel library, not a standalone runnable app.

## Screenshots

The screenshots below are real captures of the bundled static demo site (`docs/demo/`, mock data, no real backend), taken on 2026-12-15 in Chrome, unmodified.

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="Admin console · process overview" width="100%">
</div>

<p align="center"><sub>Admin console · process overview</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="Admin console · instance list" width="100%">
</div>

<p align="center"><sub>Admin console · instance list</sub></p>

<div align="center">
<img src="docs/screenshots/demo-design-01.png" alt="Designer · process design" width="100%">
</div>

<p align="center"><sub>Designer · process design</sub></p>

<div align="center">
<img src="docs/screenshots/demo-design-02.png" alt="Designer · form design" width="100%">
</div>

<p align="center"><sub>Designer · form design</sub></p>

## Boundaries

- This is a course-learning / technology-selection project. `docs/demo/` provides three static mock clients (admin / design / mobile, access code `itxinfei`); it has not undergone production load testing or a security audit.
- The `README.assets/` images are teaching screenshots of the designer; `docs/screenshots/` are captures of the online demo. Neither is a production system.

## License

Apache License 2.0 — see [LICENSE](LICENSE).

## Contact

Part of the ITXINFEI project family, maintained and iterated continuously.

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
