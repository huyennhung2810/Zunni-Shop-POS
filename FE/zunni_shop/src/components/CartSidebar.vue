<template>
  <aside class="w-96 bg-white p-4 shadow-lg">
    <h2 class="text-lg font-bold">Giỏ hàng ({{ cart.itemCount }})</h2>
    <div v-if="cart.items.length === 0" class="py-6 text-gray-500">
      Chưa có sản phẩm
    </div>
    <div v-else class="space-y-3 mt-3">
      <div
        v-for="it in cart.items"
        :key="it.product.id"
        class="flex items-center justify-between"
      >
        <div>
          <div class="font-medium">{{ it.product.name }}</div>
          <div class="text-sm text-gray-500">
            {{ formatPrice(it.price) }} x {{ it.qty }}
          </div>
        </div>
        <div class="flex items-center gap-2">
          <input
            type="number"
            min="1"
            v-model.number="it.qty"
            @change="update(it)"
            class="w-16 border rounded px-2 py-1"
          />
          <button @click="remove(it.product.id)" class="text-red-500">X</button>
        </div>
      </div>
      <div class="border-t pt-3 mt-3">
        <div class="flex justify-between">
          <div>Tổng</div>
          <div class="font-bold">{{ formatPrice(cart.total) }}</div>
        </div>
        <div class="mt-3 flex gap-2">
          <button
            @click="$emit('checkout')"
            class="flex-1 bg-green-600 text-white py-2 rounded"
          >
            Thanh toán
          </button>
          <button @click="clear" class="flex-1 border">Xóa</button>
        </div>
      </div>
    </div>
  </aside>
</template>

<script setup>
import { useCartStore } from "../store/cartStore";
const cart = useCartStore();
function formatPrice(p) {
  return new Intl.NumberFormat("vi-VN").format(p) + " đ";
}
function remove(id) {
  cart.removeFromCart(id);
}
function update(item) {
  cart.updateQty(item.product.id, item.qty);
}
function clear() {
  cart.clearCart();
}
</script>
