import { defineStore } from 'pinia'

// 城市状态：localStorage 持久化键名（localmate_city）
export const useCityStore = defineStore('city', {
  state: () => ({
    city: localStorage.getItem('localmate_city') || '',
  }),
  actions: {
    setCity(city) {
      this.city = city
      if (city) {
        localStorage.setItem('localmate_city', city)
      } else {
        localStorage.removeItem('localmate_city')
      }
    },
  },
})
