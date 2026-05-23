import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getRecommendSections } from '@/api/recommend'

export const useRecommendStore = defineStore('recommend', () => {
  const sections = ref(null)

  async function loadRecommendSections() {
    sections.value = await getRecommendSections()
    return sections.value
  }

  return {
    sections,
    loadRecommendSections,
  }
})
