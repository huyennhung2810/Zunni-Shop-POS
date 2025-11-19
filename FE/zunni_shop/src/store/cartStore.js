import { defineStore } from 'pinia'

export const useCartStore = defineStore('cart', {
  state: () => ({
    items: [], // { product, qty, price }
    customer: null,
    note: ''
  }),
  getters: {
    total: (state) => state.items.reduce((s,i)=> s + (i.qty * i.price), 0),
    itemCount: (state) => state.items.reduce((s,i)=> s + i.qty, 0)
  },
  actions: {
    addToCart(product, qty = 1){
      const idx = this.items.findIndex(i => i.product.id === product.id)
      if (idx === -1) {
        this.items.push({ product, qty, price: product.price || 0 })
      } else {
        this.items[idx].qty += qty
      }
    },
    removeFromCart(productId){
      this.items = this.items.filter(i => i.product.id !== productId)
    },
    updateQty(productId, qty){
      const item = this.items.find(i => i.product.id === productId)
      if (item) item.qty = qty
    },
    clearCart(){
      this.items = []
      this.customer = null
      this.note = ''
    },
    setCustomer(cust){
      this.customer = cust
    }
  }
})
