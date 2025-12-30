<template>
  <div>
    <svg-icon icon-class="question" @click="goto" />
  </div>
</template>

<script>
export default {
  name: 'RuoYiDoc',
  data() {
    return {
      url: 'https://blog.csdn.net/cc365'
    }
  },
  methods: {
    goto() {
      window.open(this.url)
    }
  }
}
</script>