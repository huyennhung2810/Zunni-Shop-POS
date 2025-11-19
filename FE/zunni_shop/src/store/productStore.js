import { defineStore } from 'pinia'
import API from '../services/api'

export const useProductStore = defineStore('product', {
  state: () => ({
    products: [],
    loading: false,
    categories: [] // if you need categories
  }),
  actions: {
    async fetchProducts(params = {}) {
      this.loading = true
      try {
        // public products endpoint
        const res = await API.get('/public/san-pham', { params })
        // assuming res.data is an array
        this.products = res.data
        return this.products
      } finally {
        this.loading = false
      }
    },
    async getProduct(id){
      const res = await API.get(`/public/san-pham/${id}`)
      return res.data
    }
  }
})
