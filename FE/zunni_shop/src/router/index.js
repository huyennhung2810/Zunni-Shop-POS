import { createRouter, createWebHistory } from 'vue-router'
import PublicHome from '../pages/Home.vue'
import POS from '../pages/POS.vue'
import Products from '../pages/Products.vue'
import Orders from '../pages/Orders.vue'
import Customers from '../pages/Customers.vue'
import Discounts from '../pages/Discounts.vue'
import Employee from '../pages/Employee.vue'
import SanPhamTong from '../pages/category/SanPhamTong.vue'
import HoaTiet from '../pages/category/HoaTiet.vue'
import ChatLieuVai from '../pages/category/ChatLieuVai.vue'
import KichThuoc from '../pages/category/KichThuoc.vue'
import KieuDang from '../pages/category/KieuDang.vue'
import MauSac from '../pages/category/MauSac.vue'
import SanPhamChiTiet from '../pages/category/SanPhamChiTiet.vue'


const routes = [
  { path: '/', name: 'Home', component: PublicHome },
  { path: '/pos', name: 'POS', component: POS },
  // { path: '/products', name: 'Products', component: Products },
  { path: '/orders', name: 'Orders', component: Orders },
  { path: '/customers', name: 'Customers', component: Customers },
  { path: '/discounts', name: 'Discounts', component: Discounts },
  { path: '/employee', name: 'Employee', component: Employee },
  // { path: '/sanPham/:id', name: 'sanPham', component: sanPham },
  { 
    path: '/sanPham', 
    name: 'sanPhamManagement', 
    component: Products, // Dùng component Products.vue làm layout cha
    redirect: '/sanPham/tong-quan', // Chuyển hướng mặc định khi vào /sanPham
    
    // 3. Định nghĩa các Route CON
    children: [
     { 
        path: 'tong-quan', // Dùng cho trang Sản phẩm (Sản phẩm 1 trong Sidebar cũ)
        name: 'sanPhamTong', 
        component: SanPhamTong 
      },
      { 
        path: 'hoa-tiet', // Đường dẫn: /sanPham/hoa-tiet
        name: 'hoaTiet', 
        component: HoaTiet 
      },
      { 
        path: 'chat-lieu-vai', // Đường dẫn: /sanPham/chat-lieu-vai
        name: 'chatLieuVai', 
        component: ChatLieuVai 
      },
      { 
        path: 'kich-thuoc', // Đường dẫn: /sanPham/kich-thuoc
        name: 'kichThuoc', 
        component: KichThuoc 
      },
      { 
        path: 'kieu-dang', // Đường dẫn: /sanPham/kieu-dang
        name: 'kieuDang', 
        component: KieuDang 
      },
      { 
        path: 'mau-sac', // Đường dẫn: /sanPham/mau-sac
        name: 'mauSac', 
        component: MauSac 
      },
      { 
        path: 'san-pham-chi-tiet', // 2. Đường dẫn sẽ là /sanPham/san-pham-chi-tiet
        name: 'sanPhamChiTiet', 
        component: SanPhamChiTiet // 3. Gán component
      },
    ]
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes
})
export default router
