<template>
  <div class="grid grid-cols-4 gap-4">
    <ProductCard v-for="p in products" :key="p.id" :product="p" @add="onAdd" />
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import ProductCard from './ProductCard.vue'
import { useProductStore } from '../store/productStore'
import { useCartStore } from '../store/cartStore'

const productStore = useProductStore()
const cart = useCartStore()

const props = defineProps({ })

onMounted(async () => {
  if (productStore.products.length === 0) await productStore.fetchProducts()
})

const products = productStore.products
function onAdd(product){
  cart.addToCart(product, 1)
}
</script>
