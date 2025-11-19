<template>
  <div class="border rounded p-3 bg-white shadow-sm">
    <img
      :src="product.image || placeholder"
      class="w-full h-40 object-cover rounded"
      alt=""
    />
    <h3 class="mt-2 text-sm font-medium">{{ product.name }}</h3>
    <p class="text-sm text-gray-500">{{ product.categoryName || "" }}</p>
    <div class="flex items-center justify-between mt-2">
      <div class="text-lg font-semibold">{{ formatPrice(product.price) }}</div>
      <button
        @click="$emit('add', product)"
        class="px-3 py-1 bg-indigo-600 text-white rounded"
      >
        Add
      </button>
    </div>
  </div>
</template>

<script setup>
import { computed } from "vue";

const props = defineProps({
  product: { type: Object, required: true },
});

const placeholder = "https://via.placeholder.com/300x200?text=No+Image";
const formatPrice = (p) => {
  if (p == null) return "0đ";
  return new Intl.NumberFormat("vi-VN").format(p) + " đ";
};
</script>
