<template>
  <div class="w-100 p-4">
    <div class="bg-white shadow-sm rounded-3 p-4 mb-4 w-100">
      <h4 class="h5 fw-semibold mb-3 text-dark">
        <span v-if="preselectedProductId">Thêm chi tiết cho sản phẩm</span>
        <span v-else-if="form.id">Cập nhật Chi tiết sản phẩm</span>
        <span v-else>Thêm mới Chi tiết sản phẩm</span>
      </h4>

      <div class="row g-3 mb-4">
        <div class="col-md-4">
          <label class="form-label">Mã SP Chi tiết (*)</label>
          <input
            v-model="form.maSanPhamChiTiet"
            placeholder="Mã SP Chi tiết"
            class="form-control"
            :class="{ 'is-invalid': !form.maSanPhamChiTiet && isSubmitting }"
          />
          <div
            v.if="!form.maSanPhamChiTiet && isSubmitting"
            class="invalid-feedback"
          >
            Mã không được trống.
          </div>
        </div>
        <div class="col-md-8">
          <label class="form-label">Sản phẩm (*)</label>
          <select
            v-model="form.idSanPham"
            class="form-select"
            :class="{ 'is-invalid': !form.idSanPham && isSubmitting }"
            :disabled="preselectedProductId"
          >
            <option :value="null" disabled>-- Chọn Sản phẩm --</option>
            <option
              v-for="sp in dropdowns.sanPhams"
              :key="sp.id"
              :value="sp.id"
            >
              {{ sp.maSanPham }} - {{ sp.tenSanPham }}
            </option>
          </select>
        </div>

        <div class="col-md-3">
          <label class="form-label">Màu sắc (*)</label>
          <select
            v-model="form.idMauSac"
            class="form-select"
            :class="{ 'is-invalid': !form.idMauSac && isSubmitting }"
          >
            <option :value="null" disabled>-- Chọn Màu sắc --</option>
            <option
              v-for="item in dropdowns.mauSacs"
              :key="item.id"
              :value="item.id"
            >
              {{ item.tenMauSac }}
            </option>
          </select>
        </div>
        <div class="col-md-3">
          <label class="form-label">Kích thước (*)</label>
          <select
            v-model="form.idKichThuoc"
            class="form-select"
            :class="{ 'is-invalid': !form.idKichThuoc && isSubmitting }"
          >
            <option :value="null" disabled>-- Chọn Kích thước --</option>
            <option
              v-for="item in dropdowns.kichThuocs"
              :key="item.id"
              :value="item.id"
            >
              {{ item.tenKichThuoc }}
            </option>
          </select>
        </div>
        <div class="col-md-3">
          <label class="form-label">Chất liệu (*)</label>
          <select
            v-model="form.idChatLieu"
            class="form-select"
            :class="{ 'is-invalid': !form.idChatLieu && isSubmitting }"
          >
            <option :value="null" disabled>-- Chọn Chất liệu --</option>
            <option
              v-for="item in dropdowns.chatLieus"
              :key="item.id"
              :value="item.id"
            >
              {{ item.tenChatLieu }}
            </option>
          </select>
        </div>
        <div class="col-md-3">
          <label class="form-label">Kiểu dáng (*)</label>
          <select
            v-model="form.idKieuDang"
            class="form-select"
            :class="{ 'is-invalid': !form.idKieuDang && isSubmitting }"
          >
            <option :value="null" disabled>-- Chọn Kiểu dáng --</option>
            <option
              v-for="item in dropdowns.kieuDangs"
              :key="item.id"
              :value="item.id"
            >
              {{ item.tenKieuDang }}
            </option>
          </select>
        </div>

        <div class="col-md-3">
          <label class="form-label">Họa tiết (*)</label>
          <select
            v-model="form.idHoaTiet"
            class="form-select"
            :class="{ 'is-invalid': !form.idHoaTiet && isSubmitting }"
          >
            <option :value="null" disabled>-- Chọn Họa tiết --</option>
            <option
              v-for="item in dropdowns.hoaTiets"
              :key="item.id"
              :value="item.id"
            >
              {{ item.tenHoaTiet }}
            </option>
          </select>
        </div>
        <div class="col-md-3">
          <label class="form-label">Số lượng (*)</label>
          <input
            v-model.number="form.soLuong"
            type="number"
            min="0"
            placeholder="Số lượng"
            class="form-control"
            :class="{
              'is-invalid':
                (form.soLuong === null || form.soLuong < 0) && isSubmitting,
            }"
          />
        </div>
        <div class="col-md-3">
          <label class="form-label">Giá nhập (*)</label>
          <input
            v-model.number="form.giaNhap"
            type="number"
            min="0"
            placeholder="Giá nhập"
            class="form-control"
            :class="{
              'is-invalid':
                (!form.giaNhap || form.giaNhap <= 0) && isSubmitting,
            }"
          />
        </div>
        <div class="col-md-3">
          <label class="form-label">Đơn giá (*)</label>
          <input
            v-model.number="form.donGia"
            type="number"
            min="0"
            placeholder="Đơn giá"
            class="form-control"
            :class="{
              'is-invalid': (!form.donGia || form.donGia <= 0) && isSubmitting,
            }"
          />
        </div>

        <div class="col-12">
          <label class="form-label d-block mb-2">Trạng thái:</label>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Hoạt động"
              v-model="form.trangThai"
              id="radioSPCT_HD"
            />
            <label class="form-check-label" for="radioSPCT_HD">Hoạt động</label>
          </div>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Không hoạt động"
              v-model="form.trangThai"
              id="radioSPCT_KHD"
            />
            <label class="form-check-label" for="radioSPCT_KHD"
              >Không hoạt động</label
            >
          </div>
        </div>
      </div>

      <div class="d-flex flex-wrap gap-2">
        <button
          v-if="!form.id"
          @click="handleCreate"
          class="btn btn-primary"
          :disabled="isSubmitting"
        >
          <span
            v-if="isSubmitting"
            class="spinner-border spinner-border-sm me-2"
          ></span>
          <span>{{ isSubmitting ? "Đang thêm..." : "Thêm" }}</span>
        </button>

        <button
          v-else
          v-if="!preselectedProductId"
          @click="handleUpdate"
          class="btn btn-primary"
          :disabled="isSubmitting"
        >
          <span
            v-if="isSubmitting"
            class="spinner-border spinner-border-sm me-2"
          ></span>
          <span>{{ isSubmitting ? "Đang cập nhật..." : "Cập nhật" }}</span>
        </button>

        <button @click="resetForm" class="btn btn-secondary">
          {{ preselectedProductId ? "Reset Form" : "Hủy/Tạo mới" }}
        </button>
      </div>
    </div>

    <div v-if="!preselectedProductId">
      <div class="bg-white shadow-sm rounded-3 p-4 mb-4 w-100">
        <div class="d-flex gap-3">
          <input
            v-model="searchKeyword"
            @keyup.enter="handleSearch"
            placeholder="Tìm kiếm SPCT (mã, tên SP, màu, kích thước...)"
            class="form-control flex-grow-1"
          />
          <button @click="handleSearch" class="btn btn-primary px-4">
            Tìm kiếm
          </button>
          <button @click="handleResetSearch" class="btn btn-secondary px-4">
            Reset
          </button>
        </div>
      </div>

      <div class="bg-white shadow-sm rounded-3 p-4 w-100">
        <h4 class="h5 fw-semibold mb-3 text-dark">
          Danh sách chi tiết sản phẩm
        </h4>

        <div class="table-responsive">
          <table class="table table-hover table-sm align-middle">
            <thead class="table-light">
              <tr>
                <th class="border-bottom">#</th>
                <th class="border-bottom">Mã SPCT</th>
                <th class="border-bottom">Sản phẩm</th>
                <th class="border-bottom">Thuộc tính</th>
                <th class="border-bottom">SL</th>
                <th class="border-bottom">Đơn giá</th>
                <th class="border-bottom">Trạng thái</th>
                <th class="border-bottom">Ngày tạo</th>
                <th class="border-bottom">Hành động</th>
              </tr>
            </thead>
            <tbody>
              <tr
                v-for="(spct, index) in paginatedItems"
                :key="spct.id"
                @click="selectSanPhamChiTiet(spct)"
                :class="{
                  'table-primary': spct.id === form.id,
                  'cursor-pointer': true,
                }"
              >
                <td class="border-bottom">
                  {{ indexOfFirstItem + index + 1 }}
                </td>
                <td class="border-bottom">{{ spct.maSanPhamChiTiet }}</td>
                <td class="border-bottom">{{ spct.tenSanPham }}</td>
                <td class="border-bottom" style="min-width: 200px">
                  <strong>{{ spct.tenMauSac }} / {{ spct.tenKichThuoc }}</strong
                  ><br />
                  <small class="text-muted"
                    >{{ spct.tenKieuDang }} / {{ spct.tenHoaTiet }} /
                    {{ spct.tenChatLieu }}</small
                  >
                </td>
                <td class="border-bottom">{{ spct.soLuong }}</td>
                <td class="border-bottom">{{ formatCurrency(spct.donGia) }}</td>
                <td class="border-bottom">
                  <span
                    :class="
                      spct.trangThai === 'Hoạt động'
                        ? 'badge bg-success'
                        : 'badge bg-danger'
                    "
                  >
                    {{ spct.trangThai }}
                  </span>
                </td>
                <td class="border-bottom">
                  {{ formatDate(spct.createdDate) }}
                </td>
                <td class="border-bottom">
                  <button
                    @click.stop="handleToggleStatus(spct)"
                    class="btn btn-link btn-sm text-danger p-0"
                  >
                    {{ spct.trangThai === "Hoạt động" ? "Tắt" : "Bật" }}
                  </button>
                  <button
                    @click.stop="selectSanPhamChiTiet(spct)"
                    class="btn btn-link btn-sm text-primary p-0 ms-3"
                  >
                    Sửa
                  </button>
                </td>
              </tr>
              <tr v-if="!paginatedItems.length">
                <td colspan="9" class="p-3 text-center text-muted">
                  Không tìm thấy Chi tiết sản phẩm.
                </td>
              </tr>
            </tbody>
          </table>
        </div>

        <nav class="d-flex justify-content-end mt-3">
          <ul class="pagination pagination-sm mb-0">
            <li class="page-item" :class="{ disabled: currentPage === 1 }">
              <button
                class="page-link"
                @click="prevPage"
                :disabled="currentPage === 1"
              >
                Trước
              </button>
            </li>
            <li class="page-item disabled">
              <span class="page-link"
                >Trang {{ currentPage }} / {{ totalPages }}</span
              >
            </li>
            <li
              class="page-item"
              :class="{ disabled: currentPage === totalPages }"
            >
              <button
                class="page-link"
                @click="nextPage"
                :disabled="currentPage === totalPages"
              >
                Sau
              </button>
            </li>
          </ul>
        </nav>
      </div>
    </div>
  </div>
</template>

<script>
import axios from "axios";

// --- CẤU HÌNH API ---
const API_BASE_URL = "http://localhost:8080/api/v1/admin/sanPhamChiTiet";
const API_SANPHAM_URL = "http://localhost:8080/api/v1/admin/sanPham";
const API_MAUSAC_URL = "http://localhost:8080/api/v1/admin/mauSac";
const API_KICHTHUOC_URL = "http://localhost:8080/api/v1/admin/kichThuoc";
const API_CHATLIEU_URL = "http://localhost:8080/api/v1/admin/chatLieuVai";
const API_KIEUDANG_URL = "http://localhost:8080/api/v1/admin/kieuDang";
const API_HOATIET_URL = "http://localhost:8080/api/v1/admin/hoaTiet";

const USERNAME = "user";
const PASSWORD = "281003";
const AUTH_CONFIG = {
  headers: {
    Authorization: "Basic " + btoa(`${USERNAME}:${PASSWORD}`),
    "Content-Type": "application/json",
  },
};
// --- HẾT CẤU HÌNH ---

export default {
  name: "SanPhamChiTietManagement",
  data() {
    return {
      // Dữ liệu bảng (chỉ dùng cho mode "Full")
      sanPhamChiTiets: [],
      filteredItems: [],
      searchKeyword: "",

      // ID được truyền từ URL (nếu có)
      preselectedProductId: null,

      // State Phân trang (chỉ dùng cho mode "Full")
      currentPage: 1,
      itemsPerPage: 5,

      // State UI
      isSubmitting: false,
      notification: { show: false, message: "", type: "" },

      // Form
      form: {
        id: null,
        maSanPhamChiTiet: "",
        giaNhap: null,
        soLuong: null,
        donGia: null,
        trangThai: "Hoạt động",
        createdDate: null,
        idSanPham: null,
        idMauSac: null,
        idKichThuoc: null,
        idChatLieu: null,
        idKieuDang: null,
        idHoaTiet: null,
      },

      // Dropdowns
      dropdowns: {
        sanPhams: [],
        mauSacs: [],
        kichThuocs: [],
        chatLieus: [],
        kieuDangs: [],
        hoaTiets: [],
      },
    };
  },

  computed: {
    totalPages() {
      return Math.ceil(this.filteredItems.length / this.itemsPerPage) || 1;
    },
    indexOfFirstItem() {
      return (this.currentPage - 1) * this.itemsPerPage;
    },
    paginatedItems() {
      const start = this.indexOfFirstItem;
      const end = start + this.itemsPerPage;
      return this.filteredItems.slice(start, end);
    },
  },

  mounted() {
    // Luôn tải dropdowns
    this.fetchDropdownData();
    // Kiểm tra URL để quyết định "mode"
    this.checkRouteQuery();
  },

  methods: {
    // Quyết định logic chạy
    checkRouteQuery() {
      const sanPhamId = this.$route.query.sanPhamId;
      if (sanPhamId) {
        // --- CHẠY CHẾ ĐỘ "THÊM CHI TIẾT" ---
        this.preselectedProductId = sanPhamId;
        // KHÔNG tải bảng (fetchSanPhamChiTiets)
      } else {
        // --- CHẠY CHẾ ĐỘ "FULL CRUD" ---
        this.preselectedProductId = null;
        // TẢI bảng
        this.fetchSanPhamChiTiets();
      }
    },

    // --- UTILS ---
    showNotification(message, type = "success", duration = 3000) {
      alert(`[${type}] ${message}`);
    },

    formatApiDataToForm(spct) {
      return {
        id: spct.id || null,
        maSanPhamChiTiet: spct.maSanPhamChiTiet || "",
        giaNhap: spct.giaNhap || 0,
        soLuong: spct.soLuong || 0,
        donGia: spct.donGia || 0,
        trangThai: spct.trangThai || "Không hoạt động",
        createdDate: spct.createdDate || null,
        idSanPham: spct.idSanPham || null,
        idMauSac: spct.idMauSac || null,
        idKichThuoc: spct.idKichThuoc || null,
        idChatLieu: spct.idChatLieu || null,
        idKieuDang: spct.idKieuDang || null,
        idHoaTiet: spct.idHoaTiet || null,
        tenSanPham: spct.tenSanPham || "",
        tenMauSac: spct.tenMauSac || "",
        tenKichThuoc: spct.tenKichThuoc || "",
        tenChatLieu: spct.tenChatLieu || "",
        tenKieuDang: spct.tenKieuDang || "",
        tenHoaTiet: spct.tenHoaTiet || "",
      };
    },

    buildPayloadForApi() {
      return {
        maSanPhamChiTiet: this.form.maSanPhamChiTiet,
        giaNhap: this.form.giaNhap,
        soLuong: this.form.soLuong,
        donGia: this.form.donGia,
        trangThai: this.form.trangThai === "Hoạt động" ? 1 : 0,
        idSanPham: this.form.idSanPham,
        idMauSac: this.form.idMauSac,
        idKichThuoc: this.form.idKichThuoc,
        idChatLieu: this.form.idChatLieu,
        idKieuDang: this.form.idKieuDang,
        idHoaTiet: this.form.idHoaTiet,
      };
    },

    formatDate(dateValue) {
      if (!dateValue) return "";
      try {
        const date = new Date(dateValue);
        if (isNaN(date)) return "Ngày không hợp lệ";
        return date.toLocaleDateString("vi-VN", {
          year: "numeric",
          month: "2-digit",
          day: "2-digit",
          hour: "2-digit",
          minute: "2-digit",
        });
      } catch (e) {
        return "Lỗi ngày";
      }
    },

    formatCurrency(value) {
      return new Intl.NumberFormat("vi-VN", {
        style: "currency",
        currency: "VND",
      }).format(value || 0);
    },

    // --- FORM ACTIONS ---
    resetForm() {
      // Lưu lại ID sản phẩm nếu đang ở mode "Thêm chi tiết"
      const selectedId = this.preselectedProductId ? this.form.idSanPham : null;

      this.form = {
        id: null,
        maSanPhamChiTiet: "",
        giaNhap: null,
        soLuong: null,
        donGia: null,
        trangThai: "Hoạt động",
        createdDate: null,
        idSanPham: selectedId, // Gán lại ID (nếu có)
        idMauSac: null,
        idKichThuoc: null,
        idChatLieu: null,
        idKieuDang: null,
        idHoaTiet: null,
      };
      this.isSubmitting = false;
    },
    selectSanPhamChiTiet(spct) {
      // Hàm này chỉ được gọi từ bảng (mode "Full")
      Object.assign(this.form, spct);
    },

    validateBeforeSend() {
      // (Logic validate không đổi)
      if (!this.form.maSanPhamChiTiet || !this.form.maSanPhamChiTiet.trim()) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      if (!this.form.idSanPham) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      // ... (Tất cả các hàm check khác)
      if (!this.form.idMauSac) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      if (!this.form.idKichThuoc) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      if (!this.form.idChatLieu) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      if (!this.form.idKieuDang) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      if (!this.form.idHoaTiet) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      if (this.form.soLuong === null || this.form.soLuong < 0) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      if (!this.form.giaNhap || this.form.giaNhap <= 0) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      if (!this.form.donGia || this.form.donGia <= 0) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      return true;
    },

    // --- CRUD ---
    async handleCreate() {
      if (!this.validateBeforeSend()) return;
      this.isSubmitting = true;
      try {
        const payload = this.buildPayloadForApi();
        await axios.post(API_BASE_URL, payload, AUTH_CONFIG);

        this.showNotification("Thêm SP Chi tiết thành công!", "success");
        this.resetForm(); // Reset form để thêm cái mới

        // Nếu ở mode "Full", tải lại bảng
        if (!this.preselectedProductId) {
          await this.fetchSanPhamChiTiets();
        }
      } catch (err) {
        const msg =
          err.response?.data?.message || "Lỗi server (ví dụ: Trùng biến thể)";
        this.showNotification(`Lỗi khi thêm: ${msg}`, "error", 5000);
      } finally {
        this.isSubmitting = false;
      }
    },

    async handleUpdate() {
      // Hàm này chỉ chạy ở mode "Full"
      if (!this.form.id) return;
      if (!this.validateBeforeSend()) return;
      this.isSubmitting = true;
      try {
        const payload = this.buildPayloadForApi();
        await axios.put(
          `${API_BASE_URL}/${this.form.id}`,
          payload,
          AUTH_CONFIG
        );

        this.showNotification("Cập nhật SP Chi tiết thành công!", "success");
        this.resetForm();
        await this.fetchSanPhamChiTiets(); // Tải lại bảng
      } catch (err) {
        const msg =
          err.response?.data?.message || "Lỗi server (ví dụ: Trùng biến thể)";
        this.showNotification(`Lỗi khi cập nhật: ${msg}`, "error", 5000);
      } finally {
        this.isSubmitting = false;
      }
    },

    async handleToggleStatus(spctToToggle) {
      // Hàm này chỉ chạy ở mode "Full"
      const currentStatus = spctToToggle.trangThai === "Hoạt động" ? 1 : 0;
      const newStatus = 1 - currentStatus;
      const action = newStatus === 0 ? "Tắt hoạt động" : "Kích hoạt";

      if (
        !confirm(
          `Bạn có chắc muốn ${action} SPCT: ${spctToToggle.maSanPhamChiTiet}?`
        )
      )
        return;

      try {
        const payload = {
          maSanPhamChiTiet: spctToToggle.maSanPhamChiTiet,
          giaNhap: spctToToggle.giaNhap,
          soLuong: spctToToggle.soLuong,
          donGia: spctToToggle.donGia,
          trangThai: newStatus,
          idSanPham: spctToToggle.idSanPham,
          idMauSac: spctToToggle.idMauSac,
          idKichThuoc: spctToToggle.idKichThuoc,
          idChatLieu: spctToToggle.idChatLieu,
          idKieuDang: spctToToggle.idKieuDang,
          idHoaTiet: spctToToggle.idHoaTiet,
        };

        await axios.put(
          `${API_BASE_URL}/${spctToToggle.id}`,
          payload,
          AUTH_CONFIG
        );

        this.showNotification(`Chuyển trạng thái thành công!`, "success");
        this.resetForm();
        await this.fetchSanPhamChiTiets(); // Tải lại bảng
      } catch (err) {
        const msg = err.response?.data?.message || "Lỗi server";
        this.showNotification(`Lỗi khi ${action}: ${msg}`, "error", 5000);
      }
    },

    // --- SEARCH/FILTER (Chỉ dùng cho mode "Full") ---
    applySearchFilter() {
      const keyword = this.searchKeyword.trim().toLowerCase();
      if (!keyword) {
        this.filteredItems = this.sanPhamChiTiets;
      } else {
        this.filteredItems = this.sanPhamChiTiets.filter(
          (spct) =>
            (spct.maSanPhamChiTiet &&
              spct.maSanPhamChiTiet.toLowerCase().includes(keyword)) ||
            (spct.tenSanPham &&
              spct.tenSanPham.toLowerCase().includes(keyword)) ||
            (spct.tenMauSac &&
              spct.tenMauSac.toLowerCase().includes(keyword)) ||
            (spct.tenKichThuoc &&
              spct.tenKichThuoc.toLowerCase().includes(keyword))
        );
      }
      this.currentPage = 1;
    },
    handleSearch() {
      this.applySearchFilter();
    },
    handleResetSearch() {
      this.searchKeyword = "";
      this.applySearchFilter();
    },

    // --- API CALLS ---
    // Chỉ tải bảng khi ở mode "Full"
    async fetchSanPhamChiTiets() {
      try {
        const res = await axios.get(API_BASE_URL, AUTH_CONFIG);
        const rawData = res.data.data || res.data;

        if (Array.isArray(rawData)) {
          this.sanPhamChiTiets = rawData.map(this.formatApiDataToForm);
        } else {
          this.sanPhamChiTiets = [];
        }
        this.applySearchFilter();
      } catch (err) {
        this.showNotification(
          "Lỗi khi tải dữ liệu SPCT: " +
            (err.response?.data?.message || "Kết nối thất bại."),
          "error",
          5000
        );
      }
    },

    // Luôn tải dữ liệu cho dropdowns
    async fetchDropdownData() {
      const headers = AUTH_CONFIG.headers;
      const urls = [
        API_SANPHAM_URL,
        API_MAUSAC_URL,
        API_KICHTHUOC_URL,
        API_CHATLIEU_URL,
        API_KIEUDANG_URL,
        API_HOATIET_URL,
      ];

      try {
        const responses = await Promise.all(
          urls.map((url) => axios.get(url, { headers }))
        );

        const getData = (res) => {
          const data = res.data.data || res.data || [];
          // Lọc các thuộc tính đang "Hoạt động"
          return data.filter(
            (item) => item.trangThai === "Hoạt động" || item.trangThai === 1
          );
        };

        this.dropdowns.sanPhams = getData(responses[0]);
        this.dropdowns.mauSacs = getData(responses[1]);
        this.dropdowns.kichThuocs = getData(responses[2]);
        this.dropdowns.chatLieus = getData(responses[3]);
        this.dropdowns.kieuDangs = getData(responses[4]);
        this.dropdowns.hoaTiets = getData(responses[5]);

        // Tự động chọn sản phẩm từ URL (nếu có)
        if (this.preselectedProductId) {
          const exists = this.dropdowns.sanPhams.some(
            (sp) => sp.id === this.preselectedProductId
          );
          if (exists) {
            this.form.idSanPham = this.preselectedProductId;
          }
        }
      } catch (err) {
        console.error("Lỗi khi tải dữ liệu dropdowns:", err);
        this.showNotification(
          "Lỗi: Không thể tải dữ liệu thuộc tính (màu sắc, kích thước...)",
          "error"
        );
      }
    },

    // --- PAGINATION (Chỉ dùng cho mode "Full") ---
    prevPage() {
      if (this.currentPage > 1) this.currentPage--;
    },
    nextPage() {
      if (this.currentPage < this.totalPages) this.currentPage++;
    },
  },
};
</script>

<style scoped>
.cursor-pointer {
  cursor: pointer;
}
.table-sm th,
.table-sm td {
  font-size: 0.9rem;
  padding: 0.5rem;
}
</style>
