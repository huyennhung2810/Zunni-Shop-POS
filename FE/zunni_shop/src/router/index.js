import { createRouter, createWebHistory } from 'vue-router'

// 1. Import các trang chính
import PublicHome from '../pages/Home.vue'
import POS from '../pages/POS.vue'
import Orders from '../pages/Orders.vue'
import Customers from '../pages/Customers.vue'
import Discounts from '../pages/Discounts.vue'
import Employee from '../pages/Employee.vue'

// 2. Import trang Layout cha (cho phần Sản phẩm)
import Products from '../pages/Products.vue'

// 3. Import các trang con của Sản phẩm
import SanPhamTong from '../pages/category/SanPhamTong.vue'
import SanPhamChiTiet from '../pages/category/SanPhamChiTiet.vue'

// --- THAY ĐỔI QUAN TRỌNG: ---
// Thay vì import 5 file lẻ, ta chỉ import file gộp này
import ThuocTinhSanPham from '../pages/category/ThuocTinhSanPham.vue' 


const routes = [
  { path: '/', name: 'Home', component: PublicHome },
  { path: '/pos', name: 'POS', component: POS },
  { path: '/orders', name: 'Orders', component: Orders },
  { path: '/customers', name: 'Customers', component: Customers },
  { path: '/discounts', name: 'Discounts', component: Discounts },
  { path: '/employee', name: 'Employee', component: Employee },

  // --- CẤU HÌNH ROUTE SẢN PHẨM ---
  { 
    path: '/sanPham', 
    name: 'sanPhamManagement', 
    component: Products, // Layout cha
    redirect: '/sanPham/tong-quan', 
    
    children: [
      // 1. Trang quản lý danh sách sản phẩm tổng
      { 
        path: 'tong-quan', 
        name: 'sanPhamTong', 
        component: SanPhamTong 
      },

      // 2. Trang Chi tiết sản phẩm
      { 
        path: 'san-pham-chi-tiet', 
        name: 'sanPhamChiTiet', 
        component: SanPhamChiTiet 
      },

      // 3. --- ROUTE GỘP CHO TẤT CẢ THUỘC TÍNH ---
      // Đường dẫn mới sẽ là: /sanPham/thuoc-tinh
      // Ở trang này sẽ có các Tab để chọn Màu sắc, Kích thước, v.v...
      {
        path: 'thuoc-tinh',
        name: 'thuocTinhSanPham',
        component: ThuocTinhSanPham
      }
    ]
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router