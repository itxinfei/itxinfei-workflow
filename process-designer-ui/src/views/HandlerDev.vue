<template>
  <Handler mode="DEV" :key="processId" :process-id="processId" :current-route-path="currentRoutePath" :integration="integration" ></Handler>
</template>
<script>
import Handler from "./components/Handler";
let vueApp;
export default {
  components: { Handler },
  data() {
    return {
      integration : false,
      processId : '',
      currentRoutePath:''
    }
  },
  mounted() {
    let meta = this.$route.meta || {}
    this.integration = meta.integration || false
    this.currentRoutePath = meta.currentRoutePath || '/handler-dev/:id'
    this.processId = meta.id || ''
  },
};
</script>
<style scoped></style>
