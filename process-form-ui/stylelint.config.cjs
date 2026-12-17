/**
 * stylelint 18（2026-12 前端基线升级）
 * 移除停更的 stylelint-config-prettier 链（与 prettier 3 官方队友方案冲突）
 * 语法：.vue/.html 走 postcss-html，.less 走 postcss-less（stylelint-less 5 只提供规则集）
 * 存量样式债另由 ui:check 守卫（stylelint.ui-guard.cjs + 基线）管理，不在此挂门禁
 */
module.exports = {
  defaultSeverity: "error",
  plugins: ["stylelint-less"],
  rules: {
    "comment-no-empty": true
  },
  overrides: [
    {
      files: ["**/*.vue", "**/*.html"],
      customSyntax: "postcss-html"
    },
    {
      files: ["**/*.less"],
      customSyntax: "postcss-less"
    }
  ]
};
