<script setup>
defineProps({
  title: {
    type: String,
    required: true,
  },
  subtitle: {
    type: String,
    default: '',
  },
})
</script>

<template>
  <div class="section-title">
    <div>
      <h2 class="title-with-dot">{{ title }}</h2>
      <p v-if="subtitle" class="text-muted">{{ subtitle }}</p>
    </div>
    <slot name="extra" />
  </div>
</template>

<style scoped>
.section-title {
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 18px;
}

h2 {
  margin: 0 0 8px;
  font-size: 28px;
}

p {
  margin: 0;
}
</style>
