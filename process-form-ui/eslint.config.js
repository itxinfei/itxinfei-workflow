/**
 * ESLint flat config（2026-12 前端基线升级：eslint 10 + typescript-eslint 8 + eslint-plugin-vue 10）
 * 旧 .eslintrc 链（airbnb-base / prettier 插件 / vue-scoped-css）已随升级移除：
 * - airbnb-base 与 eslint-plugin-prettier 只支持 eslint 7/8，且与 eslint-config-prettier 10 功能重叠
 * - vue-scoped-css 新版 peer 强依赖 postcss-styl（Stylus 解析器），本项目无 Stylus 代码，规则停用
 */
import pluginVue from 'eslint-plugin-vue'
import { withVueTs, vueTsConfigs } from '@vue/eslint-config-typescript'
import prettier from 'eslint-config-prettier'

export default withVueTs(
  pluginVue.configs['flat/recommended'],
  vueTsConfigs.recommended,
  {
    ignores: [
      'dist/**',
      'node_modules/**',
      'public/**',
      'coverage/**',
      '*.d.ts'
    ]
  },
  {
    languageOptions: {
      globals: {
        defineProps: 'readonly',
        defineEmits: 'readonly'
      }
    },
    rules: {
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
      '@typescript-eslint/no-explicit-any': 'off',
      '@typescript-eslint/explicit-module-boundary-types': 'off',
      'vue/first-attribute-linebreak': 'off',
      'vue/v-on-event-hyphenation': 'off',
      'vue/attribute-hyphenation': 'off',
      '@typescript-eslint/no-unused-vars': [
        'error',
        { argsIgnorePattern: '^_', varsIgnorePattern: '^_' }
      ],
      'no-unused-vars': [
        'error',
        { argsIgnorePattern: '^_', varsIgnorePattern: '^_' }
      ],
      'no-use-before-define': 'off',
      '@typescript-eslint/no-use-before-define': 'off',
      '@typescript-eslint/ban-ts-comment': 'off',
      '@typescript-eslint/ban-types': 'off',
      'class-methods-use-this': 'off',
      'vue/require-default-prop': 'off',
      'vue/multi-word-component-names': 'off',
      'vue/no-reserved-props': 'off',
      'vue/no-v-html': 'off'
    }
  },
  prettier
)
