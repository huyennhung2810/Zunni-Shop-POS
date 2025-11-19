<template>
  <div class="w-100 p-4">
    <div class="bg-white shadow-sm rounded-3 p-3 mb-4">
      <ul class="nav nav-pills nav-fill gap-2">
        <li class="nav-item" v-for="(config, key) in ENTITY_CONFIG" :key="key">
          <a
            class="nav-link cursor-pointer fw-bold"
            :class="{ active: activeTab === key }"
            @click="switchTab(key)"
            href="javascript:void(0)"
          >
            Quản lý {{ config.label }}
          </a>
        </li>
      </ul>
    </div>

    <div class="bg-white shadow-sm rounded-3 p-4 mb-4 w-100">
      <h5 class="mb-3 text-primary border-bottom pb-2">
        Thông tin {{ currentConfig.label }}
      </h5>
      <div class="row g-3 mb-4">
        <div class="col-md-6">
          <label class="form-label"
            >Mã {{ currentConfig.label.toLowerCase() }}</label
          >
          <input
            v-model="form.code"
            :placeholder="'Nhập mã ' + currentConfig.label.toLowerCase()"
            class="form-control"
            :class="{ 'is-invalid': !form.code && isSubmitting }"
          />
          <div v-if="!form.code && isSubmitting" class="invalid-feedback">
            Mã không được để trống.
          </div>
        </div>

        <div class="col-md-6">
          <label class="form-label"
            >Tên {{ currentConfig.label.toLowerCase() }}</label
          >
          <input
            v-model="form.name"
            :placeholder="'Nhập tên ' + currentConfig.label.toLowerCase()"
            class="form-control"
            :class="{ 'is-invalid': !form.name && isSubmitting }"
          />
          <div v-if="!form.name && isSubmitting" class="invalid-feedback">
            Tên không được để trống.
          </div>
        </div>

        <div class="col-12">
          <label class="form-label d-block mb-2">Trạng thái:</label>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Hoạt động"
              v-model="form.status"
              :id="'radio_HD_' + activeTab"
            />
            <label class="form-check-label" :for="'radio_HD_' + activeTab"
              >Hoạt động</label
            >
          </div>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Không hoạt động"
              v-model="form.status"
              :id="'radio_KHD_' + activeTab"
            />
            <label class="form-check-label" :for="'radio_KHD_' + activeTab"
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
          {{ isSubmitting ? "Đang thêm..." : "Thêm mới" }}
        </button>

        <button
          v-else
          @click="handleUpdate"
          class="btn btn-warning text-white"
          :disabled="isSubmitting"
        >
          <span
            v-if="isSubmitting"
            class="spinner-border spinner-border-sm me-2"
          ></span>
          {{ isSubmitting ? "Đang cập nhật..." : "Cập nhật" }}
        </button>

        <button @click="resetForm" class="btn btn-secondary">
          Làm mới / Hủy
        </button>
      </div>
    </div>

    <div class="bg-white shadow-sm rounded-3 p-4 mb-4 w-100">
      <div class="d-flex gap-3">
        <input
          v-model="searchKeyword"
          @keyup.enter="handleSearch"
          :placeholder="'Tìm kiếm ' + currentConfig.label + ' theo tên, mã...'"
          class="form-control flex-grow-1"
        />
        <button @click="handleSearch" class="btn btn-primary px-4">
          Tìm kiếm
        </button>
        <button
          @click="handleResetSearch"
          class="btn btn-outline-secondary px-4"
        >
          Reset
        </button>
      </div>
    </div>

    <div class="bg-white shadow-sm rounded-3 p-4 w-100">
      <h4 class="h5 fw-semibold mb-3 text-dark">
        Danh sách {{ currentConfig.label }}
      </h4>

      <div class="table-responsive">
        <table class="table table-hover table-sm align-middle">
          <thead class="table-light">
            <tr>
              <th class="border-bottom">#</th>
              <th class="border-bottom">Mã {{ currentConfig.label }}</th>
              <th class="border-bottom">Tên {{ currentConfig.label }}</th>
              <th class="border-bottom">Trạng thái</th>
              <th class="border-bottom">Ngày tạo</th>
              <th class="border-bottom">Hành động</th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="(item, index) in paginatedItems"
              :key="item.id"
              @click="selectItem(item)"
              :class="{
                'table-primary': item.id === form.id,
                'cursor-pointer': true,
              }"
            >
              <td>{{ indexOfFirstItem + index + 1 }}</td>
              <td>{{ item[currentConfig.codeField] }}</td>
              <td>{{ item[currentConfig.nameField] }}</td>
              <td>
                <span
                  :class="
                    getStatusLabel(item.trangThai) === 'Hoạt động'
                      ? 'badge bg-success'
                      : 'badge bg-danger'
                  "
                >
                  {{ getStatusLabel(item.trangThai) }}
                </span>
              </td>
              <td>{{ formatDate(item.createdDate || item.ngayTao) }}</td>
              <td>
                <button
                  @click.stop="handleToggleStatus(item)"
                  class="btn btn-link btn-sm text-danger p-0"
                >
                  {{
                    getStatusLabel(item.trangThai) === "Hoạt động"
                      ? "Tắt"
                      : "Bật"
                  }}
                </button>
                <button
                  @click.stop="selectItem(item)"
                  class="btn btn-link btn-sm text-primary p-0 ms-3"
                >
                  Sửa
                </button>
              </td>
            </tr>
            <tr v-if="!paginatedItems.length">
              <td colspan="6" class="p-4 text-center text-muted">
                Không tìm thấy dữ liệu {{ currentConfig.label }}.
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <nav class="d-flex justify-content-end mt-3" v-if="totalPages > 1">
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

    <div
      v-if="notification.show"
      class="position-fixed bottom-0 end-0 p-3"
      style="z-index: 1055"
    >
      <div
        class="toast show align-items-center text-white border-0 shadow"
        :class="notification.type === 'success' ? 'bg-success' : 'bg-danger'"
      >
        <div class="d-flex">
          <div class="toast-body">{{ notification.message }}</div>
          <button
            type="button"
            class="btn-close btn-close-white me-2 m-auto"
            @click="notification.show = false"
          ></button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import axios from "axios";

// CONFIG CHUNG
const BASE_URL = "http://localhost:8080/api/v1/admin";
const USERNAME = "user";
const PASSWORD = "281003";
const AUTH_CONFIG = {
  headers: {
    Authorization: "Basic " + btoa(`${USERNAME}:${PASSWORD}`),
    "Content-Type": "application/json",
  },
};

export default {
  name: "ThuocTinhSanPhamManagement",
  data() {
    return {
      // --- CẤU HÌNH ĐỘNG CHO 5 LOẠI ---
      // Đây là phần quan trọng nhất để mapping dữ liệu từ 5 file cũ
      ENTITY_CONFIG: {
        mauSac: {
          key: "mauSac",
          endpoint: "/mauSac",
          label: "Màu sắc",
          codeField: "maMauSac",
          nameField: "tenMauSac",
        },
        kichThuoc: {
          key: "kichThuoc",
          endpoint: "/kichThuoc",
          label: "Kích thước",
          codeField: "maKichThuoc",
          nameField: "tenKichThuoc",
        },
        chatLieu: {
          key: "chatLieu",
          endpoint: "/chatLieuVai",
          label: "Chất liệu vải",
          codeField: "maChatLieu",
          nameField: "tenChatLieu",
        },
        hoaTiet: {
          key: "hoaTiet",
          endpoint: "/hoaTiet",
          label: "Họa tiết",
          codeField: "maHoaTiet",
          nameField: "tenHoaTiet",
        },
        kieuDang: {
          key: "kieuDang",
          endpoint: "/kieuDang",
          label: "Kiểu dáng",
          codeField: "maKieuDang",
          nameField: "tenKieuDang",
        },
      },

      activeTab: "mauSac", // Tab mặc định khi vào trang

      // Data
      items: [],
      filteredItems: [],
      searchKeyword: "",

      // Pagination
      currentPage: 1,
      itemsPerPage: 10,

      // State
      isSubmitting: false,
      notification: { show: false, message: "", type: "" },

      // Form Generic (Dùng chung cho cả 5)
      form: {
        id: null,
        code: "", // Ánh xạ tới mã (maMauSac, maKichThuoc...)
        name: "", // Ánh xạ tới tên (tenMauSac, tenKichThuoc...)
        status: "Hoạt động",
        createdDate: null,
      },
    };
  },

  computed: {
    // Lấy config của tab hiện tại
    currentConfig() {
      return this.ENTITY_CONFIG[this.activeTab];
    },
    // URL API hiện tại
    currentApiUrl() {
      return BASE_URL + this.currentConfig.endpoint;
    },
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

  watch: {
    // Khi chuyển tab thì reset và load dữ liệu mới
    activeTab() {
      this.resetForm();
      this.searchKeyword = "";
      this.fetchData();
    },
  },

  mounted() {
    this.fetchData();
  },

  methods: {
    // --- LOGIC CHUYỂN ĐỔI DỮ LIỆU ---

    // Chuyển tab
    switchTab(key) {
      this.activeTab = key;
    },

    // Helper chuyển trạng thái (số/chữ) sang hiển thị chuẩn UI
    getStatusLabel(status) {
      return status === 1 || status === "Hoạt động"
        ? "Hoạt động"
        : "Không hoạt động";
    },

    // Chuyển từ Item API (có trường riêng biệt) về Form Generic (code, name)
    mapItemToForm(item) {
      return {
        id: item.id,
        code: item[this.currentConfig.codeField],
        name: item[this.currentConfig.nameField],
        status: this.getStatusLabel(item.trangThai),
        createdDate: item.createdDate || item.ngayTao,
      };
    },

    // Chuyển từ Form Generic về Payload API (có trường riêng biệt)
    buildPayload(statusOverride = null) {
      const payload = {};

      // Gán key động (ví dụ: nếu đang ở Màu Sắc -> payload.maMauSac = this.form.code)
      payload[this.currentConfig.codeField] = this.form.code;
      payload[this.currentConfig.nameField] = this.form.name;

      // Xử lý trạng thái về dạng 0/1 hoặc giữ nguyên tùy API
      const statusLabel =
        statusOverride !== null ? statusOverride : this.form.status;
      payload.trangThai = statusLabel === "Hoạt động" ? 1 : 0;

      return payload;
    },

    // --- VALIDATION ---
    validateForm() {
      this.isSubmitting = true;
      if (!this.form.code?.trim()) {
        // Hack nhỏ để hiện lỗi rồi tắt nhanh nếu muốn, hoặc giữ nguyên logic
        setTimeout(() => (this.isSubmitting = false), 200);
        return false;
      }
      if (!this.form.name?.trim()) {
        setTimeout(() => (this.isSubmitting = false), 200);
        return false;
      }
      return true;
    },

    // --- API ACTIONS ---

    async fetchData() {
      try {
        const res = await axios.get(this.currentApiUrl, AUTH_CONFIG);
        const rawData = res.data.data || res.data;
        this.items = Array.isArray(rawData) ? rawData : [];
        this.applyFilter();
      } catch (err) {
        console.error("Load data error:", err);
        this.showNotify("Lỗi tải dữ liệu", "error");
        this.items = [];
      }
    },

    async handleCreate() {
      if (!this.validateForm()) return;
      this.isSubmitting = true;
      try {
        const payload = this.buildPayload();
        await axios.post(this.currentApiUrl, payload, AUTH_CONFIG);
        this.showNotify(`Thêm ${this.currentConfig.label} thành công!`);
        this.resetForm();
        await this.fetchData();
      } catch (err) {
        this.handleError(err, "Thêm mới");
      } finally {
        this.isSubmitting = false;
      }
    },

    async handleUpdate() {
      if (!this.form.id)
        return this.showNotify("Vui lòng chọn mục để sửa", "error");
      if (!this.validateForm()) return;
      this.isSubmitting = true;
      try {
        const payload = this.buildPayload();
        await axios.put(
          `${this.currentApiUrl}/${this.form.id}`,
          payload,
          AUTH_CONFIG
        );
        this.showNotify(`Cập nhật ${this.currentConfig.label} thành công!`);
        this.resetForm();
        await this.fetchData();
      } catch (err) {
        this.handleError(err, "Cập nhật");
      } finally {
        this.isSubmitting = false;
      }
    },

    async handleToggleStatus(item) {
      const currentStatusLabel = this.getStatusLabel(item.trangThai);
      const newStatusLabel =
        currentStatusLabel === "Hoạt động" ? "Không hoạt động" : "Hoạt động";
      const action =
        newStatusLabel === "Hoạt động" ? "Kích hoạt" : "Hủy kích hoạt";
      const itemName = item[this.currentConfig.nameField];

      if (!confirm(`Bạn muốn ${action} mục: ${itemName}?`)) return;

      try {
        // Payload tạm thời chỉ để đổi trạng thái
        const tempPayload = {
          [this.currentConfig.codeField]: item[this.currentConfig.codeField],
          [this.currentConfig.nameField]: item[this.currentConfig.nameField],
          trangThai: newStatusLabel === "Hoạt động" ? 1 : 0,
        };

        await axios.put(
          `${this.currentApiUrl}/${item.id}`,
          tempPayload,
          AUTH_CONFIG
        );
        this.showNotify(`${action} thành công!`);
        this.resetForm(); // Reset để tránh lỗi form đang chọn
        await this.fetchData();
      } catch (err) {
        this.handleError(err, "Đổi trạng thái");
      }
    },

    // --- HELPER METHODS ---

    selectItem(item) {
      this.form = this.mapItemToForm(item);
      // Cuộn lên đầu trang form
      window.scrollTo({ top: 0, behavior: "smooth" });
    },

    resetForm() {
      this.form = {
        id: null,
        code: "",
        name: "",
        status: "Hoạt động",
        createdDate: null,
      };
      this.isSubmitting = false;
    },

    applyFilter() {
      const kw = this.searchKeyword.trim().toLowerCase();
      if (!kw) {
        this.filteredItems = this.items;
      } else {
        // Tìm kiếm generic dựa trên field config
        this.filteredItems = this.items.filter((item) => {
          const code = String(
            item[this.currentConfig.codeField] || ""
          ).toLowerCase();
          const name = String(
            item[this.currentConfig.nameField] || ""
          ).toLowerCase();
          return code.includes(kw) || name.includes(kw);
        });
      }
      this.currentPage = 1;
    },

    handleSearch() {
      this.applyFilter();
    },
    handleResetSearch() {
      this.searchKeyword = "";
      this.applyFilter();
    },
    prevPage() {
      if (this.currentPage > 1) this.currentPage--;
    },
    nextPage() {
      if (this.currentPage < this.totalPages) this.currentPage++;
    },
    formatDate(dateStr) {
      if (!dateStr) return "";
      try {
        const d = new Date(dateStr);
        return !isNaN(d)
          ? d.toLocaleDateString("vi-VN", {
              day: "2-digit",
              month: "2-digit",
              year: "numeric",
              hour: "2-digit",
              minute: "2-digit",
            })
          : "";
      } catch {
        return "";
      }
    },
    showNotify(msg, type = "success") {
      this.notification = { show: true, message: msg, type };
      setTimeout(() => (this.notification.show = false), 3000);
    },
    handleError(err, actionName) {
      console.error(err);
      const msg =
        err.response?.data?.message ||
        err.response?.data?.error ||
        "Lỗi Server";
      this.showNotify(`Lỗi ${actionName}: ${msg}`, "error");
    },
  },
};
</script>

<style scoped>
.cursor-pointer {
  cursor: pointer;
}
/* Tùy chỉnh style cho tabs */
.nav-pills .nav-link {
  color: #495057;
  background-color: #e9ecef;
  border: 1px solid #dee2e6;
  transition: all 0.2s;
}
.nav-pills .nav-link:hover {
  background-color: #dfe3e7;
}
.nav-pills .nav-link.active {
  color: #fff;
  background-color: #0d6efd;
  border-color: #0d6efd;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}
</style>
