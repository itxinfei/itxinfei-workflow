// 通用声明
declare type ClassName = { [className: string]: any } | ClassName[] | string;

declare interface ImportMeta {
  env: {
    MODE: 'mock' | 'development' | 'test' | 'release';
    // vite/client 标准字段（BASE_URL/DEV/PROD/SSR），旧声明漏了 PROD 导致入口取不到
    BASE_URL: string;
    DEV: boolean;
    PROD: boolean;
    SSR: boolean;
  };
  // eslint-disable-next-line no-unused-vars
  glob: (url: string) => { url };
}

declare module '*.svg' {
  const CONTENT: string;
  export default CONTENT;
}
