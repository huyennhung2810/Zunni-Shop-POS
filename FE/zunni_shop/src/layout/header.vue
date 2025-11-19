<template>
  <header
    class="fixed-top bg-white shadow-sm d-flex align-items-center justify-content-between px-4 z-index-1"
    style="left: 16rem; right: 0; height: 4rem"
  >
    <div class="fs-5 fw-semibold d-flex align-items-center gap-2">
      <span v-for="(item, index) in breadcrumb" :key="index">
        <span
          :class="
            index === breadcrumb.length - 1
              ? 'text-dark fw-bold'
              : 'text-secondary'
          "
        >
          {{ item }}
        </span>
        <span v-if="index < breadcrumb.length - 1" class="text-muted">
          &gt;
        </span>
      </span>
    </div>

    <div class="d-flex align-items-center gap-3">
      <button
        class="position-relative p-2 rounded-circle btn btn-light lh-1"
        style="width: 40px; height: 40px"
      >
        🔔
        <span
          class="position-absolute top-0 end-0 translate-middle-y badge rounded-pill bg-danger"
        >
          3
          <span class="visually-hidden">thông báo mới</span>
        </span>
      </button>

      <div class="d-flex align-items-center gap-2">
        <img
          src="https://i.pravatar.cc/32"
          alt="User"
          class="rounded-circle"
          width="32"
          height="32"
        />
        <span class="d-none d-sm-inline text-dark fw-medium">Nhung</span>
      </div>
    </div>
  </header>
</template>

<script setup>
import { computed } from "vue";
import { useRoute } from "vue-router";

const route = useRoute();

// Breadcrumb động theo route, sử dụng đường dẫn Nested Routes
const breadcrumb = computed(() => {
  const path = route.path;

  if (path === "/") return ["Trang chủ"];
  if (path === "/pos") return ["Bán hàng tại quầy"];
  if (path === "/orders") return ["Quản lý đơn hàng"];

  // Logic cho nhóm Quản lý sản phẩm (Đã ánh xạ từ số sang tên)
  if (path.startsWith("/sanPham") || path.startsWith("/products")) {
    if (path === "/sanPham/tong-quan") return ["Quản lý sản phẩm", "Sản phẩm"];
    if (path === "/sanPham/hoa-tiet") return ["Quản lý sản phẩm", "Họa tiết"];
    if (path === "/sanPham/chat-lieu-vai")
      return ["Quản lý sản phẩm", "Chất liệu vải"]; // SỬA: Không phải "Màu sắc"
    if (path === "/sanPham/kich-thuoc")
      return ["Quản lý sản phẩm", "Kích thước"];
    if (path === "/sanPham/kieu-dang") return ["Quản lý sản phẩm", "Kiểu dáng"]; // SỬA: Không phải "màu sắc"
    if (path === "/sanPham/mau-sac") return ["Quản lý sản phẩm", "Màu sắc"];

    if (path === "/products/categories")
      return ["Quản lý sản phẩm", "Danh mục"];

    return ["Quản lý sản phẩm"];
  }

  if (path === "/customers") return ["Khách hàng"];
  if (path === "/employee") return ["Nhân viên"];
  if (path === "/discounts") return ["Phiếu giảm giá"];

  return [];
});
</script>

<style scoped>
/* Bạn có thể bỏ qua file style này nếu muốn,
   vì z-index đã được xử lý bằng class Bootstrap "z-index-1"
*/
header {
  /* z-index: 40; */
}
</style>
