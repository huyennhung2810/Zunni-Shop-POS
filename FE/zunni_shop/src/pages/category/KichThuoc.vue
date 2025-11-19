<template>
  <div class="w-100 p-4">
    <div class="bg-white shadow-sm rounded-3 p-4 mb-4 w-100">
      <div class="row g-3 mb-4">
        <div class="col-md-6">
          <label class="form-label">Mã kích thước</label>
          <input
            v-model="form.maKichThuoc"
            placeholder="Mã kích thước"
            class="form-control"
            :class="{ 'is-invalid': !form.maKichThuoc && isSubmitting }"
          />
          <div
            v-if="!form.maKichThuoc && isSubmitting"
            class="invalid-feedback"
          >
            Mã kích thước không được trống.
          </div>
        </div>

        <div class="col-md-6">
          <label class="form-label">Tên Kích thước</label>
          <input
            v-model="form.tenKichThuoc"
            placeholder="Tên Kích thước"
            class="form-control"
            :class="{ 'is-invalid': !form.tenKichThuoc && isSubmitting }"
          />
          <div
            v-if="!form.tenKichThuoc && isSubmitting"
            class="invalid-feedback"
          >
            Tên kích thước không được trống.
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
              id="radioKT_HD"
            />
            <label class="form-check-label" for="radioKT_HD">Hoạt động</label>
          </div>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Không hoạt động"
              v-model="form.trangThai"
              id="radioKT_KHD"
            />
            <label class="form-check-label" for="radioKT_KHD"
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
          placeholder="Tìm kiếm kích thước theo tên, mã..."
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
      <h4 class="h5 fw-semibold mb-3 text-dark">Danh sách kích thước</h4>

      <div class="table-responsive">
        <table class="table table-hover table-sm align-middle">
          <thead class="table-light">
            <tr>
              <th class="border-bottom">#</th>
              <th class="border-bottom">Mã kích thước</th>
              <th class="border-bottom">Tên kích thước</th>
              <th class="border-bottom">Trạng thái</th>
              <th class="border-bottom">Ngày tạo</th>
              <th class="border-bottom">Hành động</th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="(kt, index) in paginatedItems"
              :key="kt.id"
              @click="selectKichThuoc(kt)"
              :class="{
                'table-primary': kt.id === form.id,
                'cursor-pointer': true,
              }"
            >
              <td class="border-bottom">{{ indexOfFirstItem + index + 1 }}</td>
              <td class="border-bottom">{{ kt.maKichThuoc }}</td>
              <td class="border-bottom">{{ kt.tenKichThuoc }}</td>
              <td class="border-bottom">
                <span
                  :class="
                    kt.trangThai === 'Hoạt động'
                      ? 'badge bg-success'
                      : 'badge bg-danger'
                  "
                >
                  {{ kt.trangThai }}
                </span>
              </td>
              <td class="border-bottom">{{ formatDate(kt.ngayTao) }}</td>
              <td class="border-bottom">
                <button
                  @click.stop="
                    handleToggleStatus(kt.id, kt.tenKichThuoc, kt.trangThai)
                  "
                  class="btn btn-link btn-sm text-danger p-0"
                >
                  {{ kt.trangThai === "Hoạt động" ? "Tắt" : "Bật" }}
                </button>
                <button
                  @click.stop="selectKichThuoc(kt)"
                  class="btn btn-link btn-sm text-primary p-0 ms-3"
                >
                  Sửa
                </button>
              </td>
            </tr>
            <tr v-if="!paginatedItems.length">
              <td colspan="6" class="p-3 text-center text-muted">
                Không tìm thấy kích thước.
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
const API_BASE_URL = "http://localhost:8080/api/v1/admin/kichThuoc";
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
  name: "KichThuocManagement",
  data() {
    return {
      // Dữ liệu gốc từ API
      kichThuocs: [],
      filteredItems: [],
      searchKeyword: "",

      // State Phân trang
      currentPage: 1,
      itemsPerPage: 10,

      // State quản lý UI/UX
      isSubmitting: false, // Trạng thái đang gửi (Loading)
      notification: {
        show: false,
        message: "",
        type: "", // success/error
      },

      // Form nhập liệu
      form: {
        id: null,
        maKichThuoc: "",
        tenKichThuoc: "",
        trangThai: "Hoạt động",
        ngayTao: null, // Đảm bảo trường này tồn tại để gán dữ liệu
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
    this.fetchKichThuocs();
  },

  methods: {
    // --- UTILS ---
    showNotification(message, type = "success", duration = 3000) {
      this.notification = { show: true, message, type };
      setTimeout(() => {
        this.notification.show = false;
      }, duration);
    },

    formatApiDataToForm(kt) {
      return {
        id: kt.id || null,
        maKichThuoc: kt.maKichThuoc || "",
        tenKichThuoc: kt.tenKichThuoc || "",
        trangThai:
          kt.trangThai === 1 || kt.trangThai === "Hoạt động"
            ? "Hoạt động"
            : "Không hoạt động",
        ngayTao: kt.createdDate || null, // Đảm bảo gán ngày tạo từ API
      };
    },
    buildPayloadForApi(statusOverride = null) {
      // statusOverride dùng cho handleToggleStatus
      return {
        maKichThuoc: this.form.maKichThuoc,
        tenKichThuoc: this.form.tenKichThuoc,
        trangThai:
          statusOverride !== null
            ? statusOverride
            : this.form.trangThai === "Hoạt động"
            ? 1
            : 0,
      };
    },

    // ĐÃ FIX: Hàm format ngày tháng đầy đủ (bao gồm giờ và phút)
    formatDate(dateString) {
      if (!dateString) return "";

      try {
        const date = new Date(dateString);

        // Kiểm tra xem date có phải là ngày hợp lệ không
        if (isNaN(date)) {
          // Thử định dạng khác nếu cần
          return "Ngày không hợp lệ";
        }

        return date.toLocaleDateString("vi-VN", {
          year: "numeric",
          month: "2-digit",
          day: "2-digit",
          hour: "2-digit",
          minute: "2-digit",
          second: "2-digit",
          hour12: false,
        });
      } catch (e) {
        return "Lỗi định dạng ngày";
      }
    },

    // --- FORM ACTIONS ---
    // ĐÃ FIX: Hàm resetForm đã đúng (đảm bảo gán lại trạng thái ban đầu)
    resetForm() {
      this.form = {
        id: null,
        maKichThuoc: "",
        tenKichThuoc: "",
        trangThai: "Hoạt động",
        ngayTao: null,
      };
      this.isSubmitting = false;
    },
    selectKichThuoc(kt) {
      // Đảm bảo Object.assign gán cả ngayTao
      Object.assign(this.form, this.formatApiDataToForm(kt));
    },

    validateBeforeSend() {
      // Không cần gán this.isSubmitting = true ở đây.

      // Kiểm tra trường 1
      if (!this.form.maKichThuoc || !this.form.maKichThuoc.trim()) {
        // Kích hoạt cờ tạm thời để hiển thị lỗi, rồi tắt ngay
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }

      // Kiểm tra trường 2
      if (!this.form.tenKichThuoc || !this.form.tenKichThuoc.trim()) {
        // Kích hoạt cờ tạm thời để hiển thị lỗi, rồi tắt ngay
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

        this.showNotification("Thêm kích thước thành công!", "success");
        this.resetForm();
        await this.fetchKichThuocs();
      } catch (err) {
        console.error("Lỗi khi thêm:", err.response || err);
        const msg =
          err.response?.data?.message ||
          err.response?.data?.error ||
          "Lỗi server";
        this.showNotification(`Lỗi khi thêm kích thước: ${msg}`, "error", 5000);
      } finally {
        this.isSubmitting = false;
      }
    },

    async handleUpdate() {
      if (!this.form.id)
        return this.showNotification(
          "Vui lòng chọn kích thước để sửa.",
          "error"
        );
      if (!this.validateBeforeSend()) return;
      this.isSubmitting = true;
      try {
        const payload = this.buildPayloadForApi();
        await axios.put(
          `${API_BASE_URL}/${this.form.id}`,
          payload,
          AUTH_CONFIG
        );

        this.showNotification("Cập nhật kích thước thành công!", "success");
        this.resetForm();
        await this.fetchKichThuocs();
      } catch (err) {
        console.error("Lỗi khi cập nhật:", err.response || err);
        const msg =
          err.response?.data?.message ||
          err.response?.data?.error ||
          "Lỗi server";
        this.showNotification(`Lỗi khi cập nhật: ${msg}`, "error", 5000);
      } finally {
        this.isSubmitting = false;
      }
    },

    // Hàm riêng biệt cho việc chuyển đổi trạng thái từ bảng
    async handleToggleStatus(id, tenKichThuoc, currentTrangThai) {
      const currentStatus = currentTrangThai === "Hoạt động" ? 1 : 0;
      const newStatus = 1 - currentStatus;
      const action = newStatus === 0 ? "Tắt hoạt động" : "Kích hoạt";

      if (
        !confirm(`Bạn có chắc chắn muốn ${action} kích thước ${tenKichThuoc}?`)
      )
        return;

      try {
        const ktToToggle = this.kichThuocs.find((kt) => kt.id === id);
        if (!ktToToggle) return;

        // Xây dựng payload với trạng thái mới (chuyển đổi trạng thái)
        const payload = {
          maKichThuoc: ktToToggle.maKichThuoc,
          tenKichThuoc: ktToToggle.tenKichThuoc,
          trangThai: newStatus,
        };

        await axios.put(`${API_BASE_URL}/${id}`, payload, AUTH_CONFIG);

        this.showNotification(
          `Chuyển trạng thái thành công: ${action}!`,
          "success"
        );
        this.resetForm();
        await this.fetchKichThuocs();
      } catch (err) {
        console.error("Lỗi khi chuyển đổi trạng thái:", err.response || err);
        const msg =
          err.response?.data?.message ||
          err.response?.data?.error ||
          "Lỗi server";
        this.showNotification(`Lỗi khi ${action}: ${msg}`, "error", 5000);
      }
    },

    // --- SEARCH/FILTER ---
    applySearchFilter() {
      const keyword = this.searchKeyword.trim().toLowerCase();
      if (!keyword) {
        this.filteredItems = this.kichThuocs;
      } else {
        this.filteredItems = this.kichThuocs.filter(
          (ht) =>
            (ht.tenKichThuoc &&
              ht.tenKichThuoc.toLowerCase().includes(keyword)) ||
            (ht.maKichThuoc && ht.maKichThuoc.toLowerCase().includes(keyword))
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
    async fetchKichThuocs() {
      try {
        const res = await axios.get(API_BASE_URL, AUTH_CONFIG);
        const rawData = res.data.data || res.data;

        if (Array.isArray(rawData)) {
          this.kichThuocs = rawData.map(this.formatApiDataToForm);
        } else {
          this.kichThuocs = [];
        }
        this.applySearchFilter();
      } catch (err) {
        console.error("Lỗi khi tải danh sách:", err.response || err);
        this.showNotification(
          "Lỗi khi tải dữ liệu: " +
            (err.response?.data?.message || "Kết nối thất bại."),
          "error",
          5000
        );
      }
    },

    // --- PAGINATION ---
    prevPage() {
      if (this.currentPage > 1) this.currentPage--;
    },
    nextPage() {
      if (this.currentPage < this.totalPages) this.currentPage++;
    },
  },
};
</script>
