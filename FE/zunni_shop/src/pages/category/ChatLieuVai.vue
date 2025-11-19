<template>
  <div class="w-100 p-4">
    <div class="bg-white shadow-sm rounded-3 p-4 mb-4 w-100">
      <div class="row g-3 mb-4">
        <div class="col-md-6">
          <label class="form-label">Mã chất liệu vải</label>
          <input
            v-model="form.maChatLieu"
            placeholder="Mã chất liệu"
            class="form-control"
            :class="{ 'is-invalid': !form.maChatLieu && isSubmitting }"
          />
          <div v-if="!form.maChatLieu && isSubmitting" class="invalid-feedback">
            Mã chất liệu không được trống.
          </div>
        </div>

        <div class="col-md-6">
          <label class="form-label">Tên chất liệu vải</label>
          <input
            v-model="form.tenChatLieu"
            placeholder="Tên chất liệu"
            class="form-control"
            :class="{ 'is-invalid': !form.tenChatLieu && isSubmitting }"
          />
          <div
            v-if="!form.tenChatLieu && isSubmitting"
            class="invalid-feedback"
          >
            Tên chất liệu không được trống.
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
              id="radioCLV_HD"
            />
            <label class="form-check-label" for="radioCLV_HD">Hoạt động</label>
          </div>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Không hoạt động"
              v-model="form.trangThai"
              id="radioCLV_KHD"
            />
            <label class="form-check-label" for="radioCLV_KHD"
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
          placeholder="Tìm kiếm Chất liệu vải theo tên, mã..."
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
      <h4 class="h5 fw-semibold mb-3 text-dark">Danh sách chất liệu vải</h4>

      <div class="table-responsive">
        <table class="table table-hover table-sm align-middle">
          <thead class="table-light">
            <tr>
              <th class="border-bottom">#</th>
              <th class="border-bottom">Mã chất liệu</th>
              <th class="border-bottom">Tên chất liệu</th>
              <th class="border-bottom">Trạng thái</th>
              <th class="border-bottom">Ngày tạo</th>
              <th class="border-bottom">Hành động</th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="(clv, index) in paginatedItems"
              :key="clv.id"
              @click="selectChatLieuVai(clv)"
              :class="{
                'table-primary': clv.id === form.id,
                'cursor-pointer': true,
              }"
            >
              <td class="border-bottom">{{ indexOfFirstItem + index + 1 }}</td>
              <td class="border-bottom">{{ clv.maChatLieu }}</td>
              <td class="border-bottom">{{ clv.tenChatLieu }}</td>
              <td class="border-bottom">
                <span
                  :class="
                    clv.trangThai === 'Hoạt động'
                      ? 'badge bg-success'
                      : 'badge bg-danger'
                  "
                >
                  {{ clv.trangThai }}
                </span>
              </td>
              <td class="border-bottom">{{ formatDate(clv.ngayTao) }}</td>
              <td class="border-bottom">
                <button
                  @click.stop="
                    handleToggleStatus(clv.id, clv.tenChatLieu, clv.trangThai)
                  "
                  class="btn btn-link btn-sm text-danger p-0"
                >
                  {{ clv.trangThai === "Hoạt động" ? "Tắt" : "Bật" }}
                </button>
                <button
                  @click.stop="selectChatLieuVai(clv)"
                  class="btn btn-link btn-sm text-primary p-0 ms-3"
                >
                  Sửa
                </button>
              </td>
            </tr>
            <tr v-if="!paginatedItems.length">
              <td colspan="6" class="p-3 text-center text-muted">
                Không tìm thấy Chất liệu.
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
const API_BASE_URL = "http://localhost:8080/api/v1/admin/chatLieuVai";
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
  name: "ChatLieuVaiManagement",
  data() {
    return {
      // Dữ liệu gốc từ API
      chatLieuVais: [],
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
        maChatLieu: "",
        tenChatLieu: "",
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
    this.fetchChatLieuVais();
  },

  methods: {
    // --- UTILS ---
    showNotification(message, type = "success", duration = 3000) {
      this.notification = { show: true, message, type };
      setTimeout(() => {
        this.notification.show = false;
      }, duration);
    },

    formatApiDataToForm(clv) {
      return {
        id: clv.id || null,
        maChatLieu: clv.maChatLieu || "",
        tenChatLieu: clv.tenChatLieu || "",
        trangThai:
          clv.trangThai === 1 || clv.trangThai === "Hoạt động"
            ? "Hoạt động"
            : "Không hoạt động",
        ngayTao: clv.createdDate || null, // Đảm bảo gán ngày tạo từ API
      };
    },
    buildPayloadForApi(statusOverride = null) {
      // statusOverride dùng cho handleToggleStatus
      return {
        maChatLieu: this.form.maChatLieu,
        tenChatLieu: this.form.tenChatLieu,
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
        maChatLieu: "",
        tenChatLieu: "",
        trangThai: "Hoạt động",
        ngayTao: null,
      };
      this.isSubmitting = false;
    },
    selectChatLieuVai(clv) {
      // Đảm bảo Object.assign gán cả ngayTao
      Object.assign(this.form, this.formatApiDataToForm(clv));
    },

    validateBeforeSend() {
      // Không cần gán this.isSubmitting = true ở đây.

      // Kiểm tra trường 1
      if (!this.form.maChatLieu || !this.form.maChatLieu.trim()) {
        // Kích hoạt cờ tạm thời để hiển thị lỗi, rồi tắt ngay
        this.isSubmitting = true;
        setTimeout(() => (this.isSubmitting = false), 100);
        return false;
      }

      // Kiểm tra trường 2
      if (!this.form.tenChatLieu || !this.form.tenChatLieu.trim()) {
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

        this.showNotification("Thêm Chất liệu thành công!", "success");
        this.resetForm();
        await this.fetchChatLieuVais();
      } catch (err) {
        console.error("Lỗi khi thêm:", err.response || err);
        const msg =
          err.response?.data?.message ||
          err.response?.data?.error ||
          "Lỗi server";
        this.showNotification(`Lỗi khi thêm Chất liệu: ${msg}`, "error", 5000);
      } finally {
        this.isSubmitting = false;
      }
    },

    async handleUpdate() {
      if (!this.form.id)
        return this.showNotification(
          "Vui lòng chọn Chất liệu để sửa.",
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

        this.showNotification("Cập nhật Chất liệu thành công!", "success");
        this.resetForm();
        await this.fetchChatLieuVais();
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
    async handleToggleStatus(id, tenChatLieu, currentTrangThai) {
      const currentStatus = currentTrangThai === "Hoạt động" ? 1 : 0;
      const newStatus = 1 - currentStatus;
      const action = newStatus === 0 ? "Tắt hoạt động" : "Kích hoạt";

      if (!confirm(`Bạn có chắc chắn muốn ${action} Chất liệu ${tenChatLieu}?`))
        return;

      try {
        const clvToToggle = this.chatLieuVais.find((clv) => clv.id === id);
        if (!clvToToggle) return;

        // Xây dựng payload với trạng thái mới (chuyển đổi trạng thái)
        const payload = {
          maChatLieu: clvToToggle.maChatLieu,
          tenChatLieu: clvToToggle.tenChatLieu,
          trangThai: newStatus,
        };

        await axios.put(`${API_BASE_URL}/${id}`, payload, AUTH_CONFIG);

        this.showNotification(
          `Chuyển trạng thái thành công: ${action}!`,
          "success"
        );
        this.resetForm();
        await this.fetchChatLieuVais();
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
        this.filteredItems = this.chatLieuVais;
      } else {
        this.filteredItems = this.chatLieuVais.filter(
          (ht) =>
            (ht.tenChatLieu &&
              ht.tenChatLieu.toLowerCase().includes(keyword)) ||
            (ht.maChatLieu && ht.maChatLieu.toLowerCase().includes(keyword))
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
    async fetchChatLieuVais() {
      try {
        const res = await axios.get(API_BASE_URL, AUTH_CONFIG);
        const rawData = res.data.data || res.data;

        if (Array.isArray(rawData)) {
          this.chatLieuVais = rawData.map(this.formatApiDataToForm);
        } else {
          this.chatLieuVais = [];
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
