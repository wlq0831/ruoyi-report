<template>
  <i-frame :src="url" style="height: 100%;" />
</template>
<script>
  import iFrame from "@/components/iFrame/index";
  export default {
    name: "DapingReport",
    components: { iFrame },
    data() {
      return {
        url: this.jimureport+'/jmreport/view/825620212997939200',
        queryParams:{},
      };
    },
    created() {

    },
  };
</script>
