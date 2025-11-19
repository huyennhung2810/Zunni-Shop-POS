<template>
  <div class="w-100 p-4">
    <div class="bg-white shadow-sm rounded-3 p-4 mb-4 w-100">
      <h4 class="h5 fw-semibold mb-3 text-dark">
        {{ form.id ? "Cập nhật Sản phẩm" : "Thêm mới Sản phẩm" }}
      </h4>
      <div class="row g-3 mb-4">
        <div class="col-md-6">
          <label class="form-label">Mã sản phẩm (*)</label>
          <input
            v-model="form.maSanPham"
            placeholder="Mã sản phẩm"
            class="form-control"
            :class="{ 'is-invalid': !form.maSanPham && isSubmitting }"
          />
          <div v-if="!form.maSanPham && isSubmitting" class="invalid-feedback">
            Mã sản phẩm không được trống.
          </div>
        </div>

        <div class="col-md-6">
          <label class="form-label">Tên sản phẩm (*)</label>
          <input
            v-model="form.tenSanPham"
            placeholder="Tên sản phẩm"
            class="form-control"
            :class="{ 'is-invalid': !form.tenSanPham && isSubmitting }"
          />
          <div v-if="!form.tenSanPham && isSubmitting" class="invalid-feedback">
            Tên sản phẩm không được trống.
          </div>
        </div>

        <div class="col-12">
          <label class="form-label d-block mb-2">Trạng thái:</label>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Hoạt động"
              v-model="form.trangThai"
              id="radioSP_HD"
            />
            <label class="form-check-label" for="radioSP_HD">Hoạt động</label>
          </div>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Không hoạt động"
              v-model="form.trangThai"
              id="radioSP_KHD"
            />
            <label class="form-check-label" for="radioSP_KHD"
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
            role="status"
            aria-hidden="true"
          ></span>
          <span v-if="isSubmitting">Đang thêm...</span>
          <span v-else>Thêm</span>
        </button>

        <button
          v-else
          @click="handleUpdate"
          class="btn btn-primary"
          :disabled="isSubmitting"
        >
          <span
            v-if="isSubmitting"
            class="spinner-border spinner-border-sm me-2"
            role="status"
            aria-hidden="true"
          ></span>
          <span v-if="isSubmitting">Đang cập nhật...</span>
          <span v-else>Cập nhật</span>
        </button>
        <button @click="resetForm" class="btn btn-secondary">
          Hủy/Tạo mới
        </button>
      </div>
    </div>

    <div class="bg-white shadow-sm rounded-3 p-4 mb-4 w-100">
      <div class="d-flex gap-3">
        <input
          v-model="searchKeyword"
          @keyup.enter="handleSearch"
          placeholder="Tìm kiếm Sản phẩm theo tên, mã..."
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
      <h4 class="h5 fw-semibold mb-3 text-dark">Danh sách sản phẩm</h4>

      <div class="table-responsive">
        <table class="table table-hover table-sm align-middle">
          <thead class="table-light">
            <tr>
              <th class="border-bottom">#</th>
              <th class="border-bottom">Mã sản phẩm</th>
              <th class="border-bottom">Tên sản phẩm</th>
              <th class="border-bottom">Trạng thái</th>
              <th class="border-bottom">Ngày tạo</th>
              <th class="border-bottom">Hành động</th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="(sp, index) in paginatedItems"
              :key="sp.id"
              @click="selectSanPham(sp)"
              :class="{
                'table-primary': sp.id === form.id,
                'cursor-pointer': true,
              }"
            >
              <td class="border-bottom">{{ indexOfFirstItem + index + 1 }}</td>
              <td class="border-bottom">{{ sp.maSanPham }}</td>
              <td class="border-bottom">{{ sp.tenSanPham }}</td>
              <td class="border-bottom">
                <span
                  :class="
                    sp.trangThai === 'Hoạt động'
                      ? 'badge bg-success'
                      : 'badge bg-danger'
                  "
                >
                  {{ sp.trangThai }}
                </span>
              </td>
              <td class="border-bottom">{{ formatDate(sp.createdDate) }}</td>
              <td class="border-bottom">
                <button
                  @click.stop="goToChiTiet(sp)"
                  class="btn btn-link btn-sm text-success p-0"
                  title="Thêm chi tiết cho sản phẩm này"
                >
                  Thêm chi tiết
                </button>

                <button
                  @click.stop="
                    handleToggleStatus(sp.id, sp.tenSanPham, sp.trangThai)
                  "
                  class="btn btn-link btn-sm text-danger p-0 ms-3"
                >
                  {{ sp.trangThai === "Hoạt động" ? "Tắt" : "Bật" }}
                </button>
                <button
                  @click.stop="selectSanPham(sp)"
                  class="btn btn-link btn-sm text-primary p-0 ms-3"
                >
                  Sửa
                </button>
              </td>
            </tr>
            <tr v-if="!paginatedItems.length">
              <td colspan="6" class="p-3 text-center text-muted">
                Không tìm thấy Sản phẩm.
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
</template>

<script>
import axios from "axios";

// CẤU HÌNH API
const API_BASE_URL = "http://localhost:8080/api/v1/admin/sanPham";
const USERNAME = "user";
const PASSWORD = "281003";

// CẤU HÌNH AUTH CHO AXIOS
const AUTH_CONFIG = {
  headers: {
    Authorization: "Basic " + btoa(`${USERNAME}:${PASSWORD}`),
    "Content-Type": "application/json",
  },
};

export default {
  // Đổi tên component cho nhất quán
  name: "SanPhamTong",
  data() {
    return {
      sanPhams: [],
      filteredItems: [],
      searchKeyword: "",
      currentPage: 1,
      itemsPerPage: 10,
      isSubmitting: false,
      notification: {
        show: false,
        message: "",
        type: "",
      },
      form: {
        id: null,
        maSanPham: "",
        tenSanPham: "",
        trangThai: "Hoạt động",
        createdDate: null,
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
    this.fetchSanPhams();
  },

  methods: {
    // --- HÀM ĐIỀU HƯỚNG ĐÃ SỬA ---
    goToChiTiet(sanPham) {
      // Đường dẫn này phải khớp với router của bạn
      const chiTietPath = "/sanPham/san-pham-chi-tiet";

      this.$router.push({
        path: chiTietPath,
        query: {
          sanPhamId: sanPham.id,
          tenSanPham: sanPham.tenSanPham,
        },
      });
    },
    // --- KẾT THÚC SỬA ---

    showNotification(message, type = "success", duration = 3000) {
      alert(`[${type}] ${message}`);
    },

    formatApiDataToForm(sp) {
      return {
        id: sp.id || null,
        maSanPham: sp.maSanPham || "",
        tenSanPham: sp.tenSanPham || "",
        trangThai: sp.trangThai || "Không hoạt động",
        createdDate: sp.createdDate || null,
      };
    },
    buildPayloadForApi() {
      return {
        maSanPham: this.form.maSanPham,
        tenSanPham: this.form.tenSanPham,
        trangThai: this.form.trangThai === "Hoạt động" ? 1 : 0,
      };
    },

    formatDate(timestamp) {
      if (!timestamp) return "";
      try {
        const date = new Date(timestamp);
        if (isNaN(date)) return "Ngày không hợp lệ";

        return date.toLocaleDateString("vi-VN", {
          year: "numeric",
          month: "2-digit",
          day: "2-digit",
          hour: "2-digit",
          minute: "2-digit",
        });
      } catch (e) {
        return "Lỗi định dạng ngày";
      }
    },

    resetForm() {
      this.form = {
        id: null,
        maSanPham: "",
        tenSanPham: "",
        trangThai: "Hoạt động",
        createdDate: null,
      };
      this.isSubmitting = false;
    },
    selectSanPham(sp) {
      Object.assign(this.form, sp);
    },

    validateBeforeSend() {
      if (!this.form.maSanPham || !this.form.maSanPham.trim()) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }

      if (!this.form.tenSanPham || !this.form.tenSanPham.trim()) {
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }
      return true;
    },

    async handleCreate() {
      if (!this.validateBeforeSend()) return;
      this.isSubmitting = true;
      try {
        const payload = this.buildPayloadForApi();
        await axios.post(API_BASE_URL, payload, AUTH_CONFIG);
        this.showNotification("Thêm Sản phẩm thành công!", "success");
        this.resetForm();
        await this.fetchSanPhams();
      } catch (err) {
        const msg =
          err.response?.data?.message || "Lỗi server (ví dụ: Trùng mã)";
        this.showNotification(`Lỗi khi thêm Sản phẩm: ${msg}`, "error", 5000);
      } finally {
        this.isSubmitting = false;
      }
    },

    async handleUpdate() {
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
        this.showNotification("Cập nhật Sản phẩm thành công!", "success");
        this.resetForm();
        await this.fetchSanPhams();
      } catch (err) {
        const msg =
          err.response?.data?.message || "Lỗi server (ví dụ: Trùng mã)";
        this.showNotification(`Lỗi khi cập nhật: ${msg}`, "error", 5000);
      } finally {
        this.isSubmitting = false;
      }
    },

    async handleToggleStatus(id, tenSanPham, currentTrangThai) {
      const currentStatus = currentTrangThai === "Hoạt động" ? 1 : 0;
      const newStatus = 1 - currentStatus;
      const action = newStatus === 0 ? "Tắt hoạt động" : "Kích hoạt";

      if (!confirm(`Bạn có chắc chắn muốn ${action} Sản phẩm ${tenSanPham}?`))
        return;

      try {
        const spToToggle = this.sanPhams.find((sp) => sp.id === id);
        if (!spToToggle) return;
        const payload = {
          maSanPham: spToToggle.maSanPham,
          tenSanPham: spToToggle.tenSanPham,
          trangThai: newStatus,
        };
        await axios.put(`${API_BASE_URL}/${id}`, payload, AUTH_CONFIG);
        this.showNotification(
          `Chuyển trạng thái thành công: ${action}!`,
          "success"
        );
        this.resetForm();
        await this.fetchSanPhams();
      } catch (err) {
        const msg = err.response?.data?.message || "Lỗi server";
        this.showNotification(`Lỗi khi ${action}: ${msg}`, "error", 5000);
      }
    },

    applySearchFilter() {
      const keyword = this.searchKeyword.trim().toLowerCase();
      if (!keyword) {
        this.filteredItems = this.sanPhams;
      } else {
        this.filteredItems = this.sanPhams.filter(
          (sp) =>
            (sp.tenSanPham && sp.tenSanPham.toLowerCase().includes(keyword)) ||
            (sp.maSanPham && sp.maSanPham.toLowerCase().includes(keyword))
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

    async fetchSanPhams() {
      try {
        const res = await axios.get(API_BASE_URL, AUTH_CONFIG);
        const rawData = res.data.data || res.data;

        if (Array.isArray(rawData)) {
          this.sanPhams = rawData.map(this.formatApiDataToForm);
        } else {
          this.sanPhams = [];
        }
        this.applySearchFilter();
      } catch (err) {
        this.showNotification(
          "Lỗi khi tải dữ liệu: " +
            (err.response?.data?.message || "Kết nối thất bại."),
          "error",
          5000
        );
      }
    },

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
</style>
