/**
 * ESLint flat config（eslint 10）
 * 旧 .eslintrc（eslint 7 链：airbnb-base / eslint-plugin-prettier / @typescript-eslint 4.x）已废弃删除，
 * 存量 lint 债不修、只记档，以 build 能过为准。
 *
 * 迁移说明：
 * - eslint-config-airbnb-base 最新 15.0.0 peer 只支持 eslint ^7.32||^8.2，eslint 10 用不了，链移除
 * - eslint-plugin-prettier@4 peer eslint ^7，移除；格式化统一交给 prettier 3 + eslint-config-prettier 关冲突
 * - @typescript-eslint/* 4.x → typescript-eslint 8.74.0（统一包）
 * - eslint 10 移除 --ext，lint 脚本改为 `eslint .`（flat config 自动扫全部文件）
 */
import js from '@eslint/js'
import tseslint from 'typescript-eslint'
import pluginVue from 'eslint-plugin-vue'
import scopedCss from 'eslint-plugin-vue-scoped-css'
import prettier from 'eslint-config-prettier'

export default [
  {
    // 对齐旧 .eslintignore（对齐旧行为，存量 lint 债记档不修）
    ignores: [
      'snapshot*/',
      'dist/',
      'lib/',
      'es/',
      'esm/',
      'node_modules/',
      'src/_common/',
      'static/',
      'cypress/',
      'script/test/cypress/',
      '_site/',
      'temp*/',
      'mock/'
    ]
  },
  js.configs.recommended,
  ...tseslint.configs.recommended,
  ...pluginVue.configs['flat/recommended'],
  ...scopedCss.configs['base'],
  // 关闭与 prettier 3 冲突的格式类规则
  prettier,
  {
    files: ['**/*.{js,mjs,cjs,ts,vue}'],
    languageOptions: {
      globals: {
        defineProps: 'readonly',
        defineEmits: 'readonly'
      }
    },
    rules: {
      // —— 以下为旧 .eslintrc 沿用的宽松项，存量代码不动 ——
      'no-console': 'off',
      'consistent-return': 'off',
      'no-continue': 'off',
      'no-lonely-if': 'off',
      'no-restricted-syntax': 'off',
      'no-plusplus': 'off',
      'no-param-reassign': 'off',
      'default-case': 'off',
      'no-shadow': 'off',
      'guard-for-in': 'off',
      'prefer-destructuring': 'off',
      'no-use-before-define': 'off',
      'no-unused-expressions': 'off',
      'class-methods-use-this': 'off',
      '@typescript-eslint/no-explicit-any': 'off',
      '@typescript-eslint/no-unused-vars': [
        'error',
        { argsIgnorePattern: '^_', varsIgnorePattern: '^_' }
      ],
      'no-unused-vars': [
        'error',
        { argsIgnorePattern: '^_', varsIgnorePattern: '^_' }
      ],
      // vue 旧宽松项
      'vue/first-attribute-linebreak': 'off',
      'vue/v-on-event-hyphenation': 'off',
      'vue/attribute-hyphenation': 'off',
      'vue/require-default-prop': 'off',
      'vue/multi-word-component-names': 'off',
      'vue/no-reserved-props': 'off',
      'vue/no-v-html': 'off'
    }
  },
  {
    // ts/tsx：旧 overrides 里关掉的 TS 建议规则
    files: ['**/*.ts', '**/*.tsx'],
    rules: {
      'no-undef': 'off'
    }
  }
]
