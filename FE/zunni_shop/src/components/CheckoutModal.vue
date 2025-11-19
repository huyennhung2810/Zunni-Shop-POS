<template>
  <div class="fixed inset-0 bg-black/40 flex items-center justify-center">
    <div class="bg-white p-6 rounded w-2/5">
      <h3 class="text-xl font-bold mb-4">Thanh toán</h3>
      <label class="block mb-2">Khách hàng</label>
      <input
        v-model="customer"
        class="w-full border p-2 rounded"
        placeholder="Tên khách hoặc mã khách"
      />
      <label class="block mt-3 mb-2">Ghi chú</label>
      <input
        v-model="note"
        class="w-full border p-2 rounded"
        placeholder="Ghi chú đơn hàng"
      />
      <div class="mt-4 flex justify-end gap-2">
        <button @click="$emit('close')" class="px-4 py-2 border rounded">
          Hủy
        </button>
        <button
          @click="submit"
          class="px-4 py-2 bg-blue-600 text-white rounded"
        >
          Xác nhận
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from "vue";
import { useCartStore } from "../store/cartStore";
import API from "../services/api";

const emit = defineEmits(["close", "paid"]);
const customer = ref("");
const note = ref("");
const cart = useCartStore();

async function submit() {
  // Build order payload
  const payload = {
    customer: customer.value,
    note: note.value,
    total: cart.total,
    items: cart.items.map((i) => ({
      productId: i.product.id,
      qty: i.qty,
      price: i.price,
    })),
  };
  try {
    const res = await API.post("/manage/hoa-don", payload);
    // success
    cart.clearCart();
    emit("paid", res.data);
    emit("close");
  } catch (err) {
    console.error(err);
    alert("Thanh toán thất bại");
  }
}
</script>
