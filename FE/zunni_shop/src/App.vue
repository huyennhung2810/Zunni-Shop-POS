<template>
  <div class="d-flex min-vh-100 bg-white">
    <aside
      class="fixed-top fixed-start vh-100 bg-white shadow-lg d-flex flex-column justify-content-between z-index-2"
      style="width: 16rem"
    >
      <div>
        <div
          class="d-flex align-items-center justify-content-center border-bottom"
          style="height: 4rem"
        >
          <span class="fs-4 fw-bold text-primary d-flex align-items-center">
            🛍️ Zunni Shop
          </span>
        </div>

        <nav class="flex-grow-1 px-2 py-4 overflow-auto nav flex-column">
          <RouterLink
            to="/"
            class="nav-link d-flex align-items-center px-3 py-2 rounded-3 mb-1"
            active-class="active"
          >
            <span class="me-3 fs-5">🏠</span> Trang chủ
          </RouterLink>

          <RouterLink
            to="/pos"
            class="nav-link d-flex align-items-center px-3 py-2 rounded-3 mb-1"
            active-class="active"
          >
            <span class="me-3 fs-5">💰</span> Bán hàng tại quầy
          </RouterLink>

          <RouterLink
            to="/orders"
            class="nav-link d-flex align-items-center px-3 py-2 rounded-3 mb-1"
            active-class="active"
          >
            <span class="me-3 fs-5">📦</span> Quản lý đơn hàng
          </RouterLink>

          <div class="mb-1">
            <a
              @click.prevent="toggleProductsMenu"
              href="#"
              class="nav-link d-flex align-items-center justify-content-between px-3 py-2 rounded-3"
              :class="{
                active:
                  $route.path.startsWith('/sanPham') ||
                  $route.path.startsWith('/products'),
              }"
            >
              <span class="d-flex align-items-center">
                <span class="me-3 fs-5">🛒</span> Quản lý sản phẩm
              </span>
              <span class="transform transition-transform duration-100">
                {{ isProductsOpen ? "▲" : "▼" }}
              </span>
            </a>

            <div v-if="isProductsOpen" class="ms-4 mt-1 nav flex-column">
              <RouterLink
                to="/sanPham/tong-quan"
                class="nav-link px-3 py-2 rounded-3"
                active-class="active"
              >
                Sản phẩm
              </RouterLink>
              <RouterLink
                to="/sanPham/hoa-tiet"
                class="nav-link px-3 py-2 rounded-3"
                active-class="active"
              >
                Họa tiết
              </RouterLink>
              <RouterLink
                to="/sanPham/chat-lieu-vai"
                class="nav-link px-3 py-2 rounded-3"
                active-class="active"
              >
                Chất liệu vải
              </RouterLink>
              <RouterLink
                to="/sanPham/kich-thuoc"
                class="nav-link px-3 py-2 rounded-3"
                active-class="active"
              >
                Kích thước
              </RouterLink>
              <RouterLink
                to="/sanPham/kieu-dang"
                class="nav-link px-3 py-2 rounded-3"
                active-class="active"
              >
                Kiểu dáng
              </RouterLink>
              <RouterLink
                to="/sanPham/mau-sac"
                class="nav-link px-3 py-2 rounded-3"
                active-class="active"
              >
                Màu sắc
              </RouterLink>
            </div>
          </div>

          <RouterLink
            to="/customers"
            class="nav-link d-flex align-items-center px-3 py-2 rounded-3 mb-1"
            active-class="active"
          >
            <span class="me-3 fs-5">👥</span> Khách hàng
          </RouterLink>

          <RouterLink
            to="/employee"
            class="nav-link d-flex align-items-center px-3 py-2 rounded-3 mb-1"
            active-class="active"
          >
            <span class="me-3 fs-5">🧑‍💼</span> Nhân viên
          </RouterLink>

          <RouterLink
            to="/discounts"
            class="nav-link d-flex align-items-center px-3 py-2 rounded-3 mb-1"
            active-class="active"
          >
            <span class="me-3 fs-5">🏷️</span> Phiếu giảm giá
          </RouterLink>
        </nav>
      </div>

      <div class="px-3 py-3 border-top">
        <button
          @click="logout"
          class="btn btn-link d-flex align-items-center w-100 text-danger text-decoration-none px-3 py-2"
        >
          <span class="me-3 fs-5">🚪</span> Logout
        </button>
      </div>
    </aside>

    <div style="margin-left: 16rem; width: calc(100% - 16rem)">
      <Header />
      <main class="bg-white min-vh-100" style="padding-top: 4rem">
        <RouterView />
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, watchEffect } from "vue";
import { RouterLink, RouterView, useRoute, useRouter } from "vue-router";
import Header from "./layout/header.vue"; // Hãy nhớ viết lại file này!

const $route = useRoute();
const router = useRouter();

const isProductsOpen = ref(
  $route.path.startsWith("/sanPham") || $route.path.startsWith("/products")
);

watchEffect(() => {
  if (
    $route.path.startsWith("/sanPham") ||
    $route.path.startsWith("/products")
  ) {
    isProductsOpen.value = true;
  }
});

function toggleProductsMenu() {
  isProductsOpen.value = !isProductsOpen.value;
  if (isProductsOpen.value && !$route.path.startsWith("/sanPham")) {
    router.push("/sanPham/tong-quan");
  }
}

function logout() {
  console.log("Logout clicked");
  router.push("/login");
}
</script>

<style>
/* Bootstrap xử lý reset body, nên bạn không cần "body { margin: 0 ... }"
  Tuy nhiên, chúng ta cần định nghĩa style cho .nav-link.active
  vì RouterLink không tự động thêm class "active" của Bootstrap.
  Code trên đã dùng "active-class='active'" để giải quyết việc này.
*/

/* Bạn có thể tùy chỉnh màu "active" của Bootstrap tại đây
  nếu bạn không thích màu xanh dương mặc định
*/
.nav-link.active {
  background-color: #0d6efd; /* Màu primary mặc định của Bootstrap */
  color: white !important;
}
</style>
