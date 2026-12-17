/**
 * stylelint 18 配置（.cjs：package.json 为 type:module，cosmiconfig 按 ESM 加载 .js）
 * - 移除 stylelint-config-prettier（停更在 9.0.5，peer 封顶 stylelint <15，与 stylelint 18 不兼容）
 * - extends 改为 stylelint-config-standard 41.1.0（peer stylelint ^18）
 * - stylelint 14 起不再内置 less/scss 解析，less 走 stylelint-less 5.0.0（peer stylelint ^18）
 * - .vue 文件的 <style> 用 postcss-html 2.0.1 提取后解析
 */
module.exports = {
  defaultSeverity: 'error',
  extends: ['stylelint-config-standard'],
  plugins: ['stylelint-less'],
  overrides: [
    {
      files: ['**/*.vue'],
      customSyntax: 'postcss-html'
    }
  ]
}
