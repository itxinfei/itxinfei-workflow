<!-- // 业务办理页面 -->
<template>
  <Handler
    mode="BIS"
    :key="processId"
    :process-id="processId"
    :current-route-path="currentRoutePath"
    :integration="integration"
  ></Handler>
</template>
<script>
import Handler from "./components/Handler";
export default {
  components: { Handler },
  data() {
    return {
      integration: false,
      processId: "",
      currentRoutePath: "",
    };
  },
  mounted() {
    let meta = this.$route.meta || {};
    this.integration = meta.integration || false;
    this.currentRoutePath = meta.currentRoutePath || "/handler-bis/:id";
    this.processId = meta.id || "";
  },
};
</script>
<style scoped></style>
