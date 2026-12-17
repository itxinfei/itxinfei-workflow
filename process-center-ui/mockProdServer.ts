//  mockProdServer.ts
//  vite-plugin-mock 3.x：createProdMockServer 从 'vite-plugin-mock/client' 导出
//  （旧子路径 'vite-plugin-mock/es/createProdMockServer' 已移除）
import { createProdMockServer } from 'vite-plugin-mock/client';

import mockModule from './mock/index';

export function setupProdMockServer() {
  createProdMockServer([...mockModule]);
}
