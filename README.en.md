# Xinfei Workflow (itxinfei-workflow)

<p>
  <a href="https://gitee.com/itxinfei/itxinfei-workflow/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-workflow/badge/star.svg?theme=gvp" alt="star" /></a>
</p>

A workflow center built on Activiti7 + Lowcode: flow design, form design, approval handling and process status diagrams. Useful for learning and as a base for OA / approval systems.

[中文文档](README.md)

## Highlights

- BPMN: 36 diagram elements, conditional / gateway / collaborative branches.
- Activiti7: 22 handling functions (countersign, CC, reject, etc.).
- Lowcode form designer integrated with the workflow engine.
- Three flow chart modes: developer, business horizontal, business vertical.

## Architecture

Activiti7 workflow engine + Lowcode form engine. The demo screenshots in `README.assets/` show the flow designer and form designer.

## Requirements

node 16+, JDK 11, MySQL 8.0+, Redis 5.6+.

## Quick Start

```bash
# Start backend hiss-center (Spring Boot)
# cd process-center-ui && npm install && npm run dev
```

## License

Apache License 2.0. See [LICENSE](LICENSE).
