<template>
  <div class="w-100">
    <div class="bg-white p-4 w-100 border-bottom">
      <h3 class="h5 mb-4 fw-semibold text-dark">Thông tin khách hàng</h3>
      <div class="row g-4 mb-4">
        <div class="col-lg-4 col-md-6">
          <label class="form-label">Mã Khách hàng</label>
          <input
            v-model="form.maKhachHang"
            placeholder="Tự động"
            class="form-control"
            disabled
          />
        </div>
        <div class="col-lg-4 col-md-6">
          <label class="form-label">Tên Khách hàng</label>
          <input
            v-model="form.tenKhachHang"
            placeholder="Tên Khách hàng"
            class="form-control"
          />
        </div>
        <div class="col-lg-4 col-md-6">
          <label class="form-label">Email</label>
          <input
            v-model="form.email"
            placeholder="Email"
            class="form-control"
          />
        </div>
        <div class="col-lg-4 col-md-6">
          <label class="form-label">Số điện thoại</label>
          <input
            v-model="form.soDienThoai"
            placeholder="Số điện thoại"
            class="form-control"
          />
        </div>
      </div>
      <div class="d-flex flex-wrap gap-4 mb-4">
        <div>
          <span class="fw-medium text-dark d-block mb-2">Giới tính:</span>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Nam"
              v-model="form.gioiTinh"
              id="radioNam"
            />
            <label class="form-check-label" for="radioNam">Nam</label>
          </div>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Nữ"
              v-model="form.gioiTinh"
              id="radioNu"
            />
            <label class="form-check-label" for="radioNu">Nữ</label>
          </div>
        </div>
        <div>
          <span class="fw-medium text-dark d-block mb-2">Trạng thái:</span>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Hoạt động"
              v-model="form.trangThai"
              id="radioHD"
            />
            <label class="form-check-label" for="radioHD">Hoạt động</label>
          </div>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Không hoạt động"
              v-model="form.trangThai"
              id="radioKHD"
            />
            <label class="form-check-label" for="radioKHD"
              >Không hoạt động</label
            >
          </div>
        </div>
      </div>
      <div class="d-flex flex-wrap gap-2">
        <button v-if="!form.id" @click="handleCreate" class="btn btn-primary">
          Thêm
        </button>
        <button v-else @click="handleUpdate" class="btn btn-primary">
          Sửa
        </button>
        <button
          @click="handleDelete"
          :disabled="!form.id"
          class="btn btn-danger"
        >
          Xóa
        </button>
        <button @click="resetForm" class="btn btn-secondary">Làm mới</button>
        <button @click="exportExcel" class="btn btn-success">Xuất Excel</button>
      </div>
    </div>

    <div class="bg-white p-4 w-100 border-bottom">
      <div class="d-flex gap-3">
        <input
          v-model="searchKeyword"
          @keyup.enter="handleSearch"
          placeholder="Tìm kiếm khách hàng theo tên, SĐT, Mã KH..."
          class="form-control flex-grow-1"
        />
        <button @click="handleSearch" class="btn btn-primary">Tìm kiếm</button>
        <button @click="handleResetSearch" class="btn btn-secondary">
          Hiện tất cả
        </button>
      </div>
    </div>

    <div class="bg-white p-3 border-bottom">
      <h4 class="h5 mb-3 fw-semibold text-dark">Danh sách khách hàng</h4>
      <div class="table-responsive">
        <table class="table table-hover align-middle">
          <thead class="table-light">
            <tr>
              <th class="p-3 border-bottom">Mã KH</th>
              <th class="p-3 border-bottom">Tên KH</th>
              <th class="p-3 border-bottom">Giới tính</th>
              <th class="p-3 border-bottom">Email</th>
              <th class="p-3 border-bottom">SĐT</th>
              <th class="p-3 border-bottom">Trạng thái</th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="kh in paginatedCustomers"
              :key="kh.id"
              @click="selectCustomer(kh)"
              :class="{
                'table-primary': kh.id === form.id,
                'cursor-pointer': true,
              }"
            >
              <td class="p-3 border-bottom">{{ kh.maKhachHang }}</td>
              <td class="p-3 border-bottom">{{ kh.tenKhachHang }}</td>
              <td class="p-3 border-bottom">{{ kh.gioiTinh }}</td>
              <td class="p-3 border-bottom">{{ kh.email }}</td>
              <td class="p-3 border-bottom">{{ kh.soDienThoai }}</td>
              <td class="p-3 border-bottom">
                <span
                  :class="
                    kh.trangThai === 'Hoạt động'
                      ? 'badge bg-success'
                      : 'badge bg-danger'
                  "
                >
                  {{ kh.trangThai }}
                </span>
              </td>
            </tr>
            <tr v-if="!paginatedCustomers.length">
              <td colspan="6" class="p-3 text-center text-muted">
                Không tìm thấy khách hàng.
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <div class="d-flex justify-content-end mt-3 gap-2 small">
        <button
          @click="prevCustomerPage"
          :disabled="customersCurrentPage === 1"
          class="btn btn-sm btn-secondary"
        >
          Trước
        </button>
        <span class="d-flex align-items-center px-2 text-dark"
          >Trang {{ customersCurrentPage }} / {{ totalCustomersPages }}</span
        >
        <button
          @click="nextCustomerPage"
          :disabled="customersCurrentPage === totalCustomersPages"
          class="btn btn-sm btn-secondary"
        >
          Sau
        </button>
      </div>
    </div>

    <div class="bg-white p-3">
      <h4 class="h5 mb-3 fw-semibold text-dark">Lịch sử giao dịch</h4>

      <p v-if="!selectedCustomerId" class="text-muted">
        Chọn khách hàng để xem lịch sử.
      </p>

      <div v-else>
        <div class="table-responsive">
          <table class="table table-hover align-middle">
            <thead class="table-light">
              <tr>
                <th class="p-3 border-bottom">Mã HD</th>
                <th class="p-3 border-bottom">Ngày</th>
                <th class="p-3 border-bottom">Tổng tiền</th>
                <th class="p-3 border-bottom">Nhân viên</th>
              </tr>
            </thead>
            <tbody>
              <tr
                v-for="h in paginatedHistory"
                :key="h.id"
                class="cursor-pointer"
              >
                <td class="p-3 border-bottom">{{ h.maHoaDon }}</td>
                <td class="p-3 border-bottom">{{ formatDate(h.ngayTao) }}</td>
                <td class="p-3 border-bottom">
                  {{ formatCurrency(h.tongThanhToan) }}
                </td>
                <td class="p-3 border-bottom">{{ h.tenNhanVien }}</td>
              </tr>
              <tr v-if="!filteredHistory.length">
                <td class="p-3 text-muted" colspan="4">
                  Không có lịch sử giao dịch.
                </td>
              </tr>
            </tbody>
          </table>
        </div>

        <div class="d-flex justify-content-end mt-3 gap-2 small">
          <button
            @click="prevPage"
            :disabled="currentPage === 1"
            class="btn btn-sm btn-secondary"
          >
            Prev
          </button>
          <span class="d-flex align-items-center px-2 text-dark"
            >Trang {{ currentPage }} / {{ totalPages }}</span
          >
          <button
            @click="nextPage"
            :disabled="currentPage === totalPages"
            class="btn btn-sm btn-secondary"
          >
            Next
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import axios from "axios";

const API_BASE_URL = "http://localhost:8080/api/v1/admin/khachHang";
const USERNAME = "user";
const PASSWORD = "281003";
const AUTH_CONFIG = {
  headers: {
    Authorization: "Basic " + btoa(`${USERNAME}:${PASSWORD}`),
    "Content-Type": "application/json",
  },
};

export default {
  name: "KhachHangManagement",
  data() {
    return {
      customers: [],
      searchKeyword: "",
      customersCurrentPage: 1,
      customersPageSize: 5,

      form: {
        id: null,
        maKhachHang: "Tự động",
        tenKhachHang: "",
        gioiTinh: "Nam",
        email: "",
        soDienThoai: "",
        trangThai: "Hoạt động",
      },
      selectedCustomerId: null,
      historyList: [],
      filteredHistory: [],
      currentPage: 1,
      pageSize: 5,
      filter: { fromDate: "", toDate: "", minAmount: null, maxAmount: null },
    };
  },
  computed: {
    totalPages() {
      return Math.ceil(this.filteredHistory.length / this.pageSize) || 1;
    },
    paginatedHistory() {
      const start = (this.currentPage - 1) * this.pageSize;
      return this.filteredHistory.slice(start, start + this.pageSize);
    },
    totalCustomersPages() {
      return Math.ceil(this.customers.length / this.customersPageSize) || 1;
    },
    paginatedCustomers() {
      const start = (this.customersCurrentPage - 1) * this.customersPageSize;
      return this.customers.slice(start, start + this.customersPageSize);
    },
  },
  mounted() {
    this.fetchCustomers();
  },

  methods: {
    formatApiDataToForm(kh) {
      return {
        id: kh.id || null,
        maKhachHang: kh.maKhachHang || "Tự động",
        tenKhachHang: kh.tenKhachHang || "",
        gioiTinh: kh.gioiTinh === true || kh.gioiTinh === "Nam" ? "Nam" : "Nữ",
        email: kh.email || "",
        soDienThoai: kh.soDienThoai || "",
        trangThai:
          kh.trangThai === 1 || kh.trangThai === "Hoạt động"
            ? "Hoạt động"
            : "Không hoạt động",
      };
    },
    buildPayloadForApi() {
      return {
        maKhachHang:
          this.form.maKhachHang && this.form.maKhachHang !== "Tự động"
            ? this.form.maKhachHang
            : undefined,
        tenKhachHang: this.form.tenKhachHang,
        soDienThoai: this.form.soDienThoai,
        email: this.form.email || null,
        gioiTinh: this.form.gioiTinh === "Nam",
        trangThai: this.form.trangThai === "Hoạt động" ? 1 : 0,
      };
    },
    resetForm() {
      this.form = {
        id: null,
        maKhachHang: "Tự động",
        tenKhachHang: "",
        gioiTinh: "Nam",
        email: "",
        soDienThoai: "",
        trangThai: "Hoạt động",
      };
      this.selectedCustomerId = null;
      this.historyList = [];
      this.filteredHistory = [];
      this.currentPage = 1;
      this.customersCurrentPage = 1;
      this.resetFilter();
    },
    selectCustomer(kh) {
      this.form = this.formatApiDataToForm(kh);
      this.selectedCustomerId = kh.id;
      this.fetchHistory(kh.id);
    },
    async fetchCustomers() {
      try {
        const config = { ...AUTH_CONFIG };
        let url = API_BASE_URL;

        // Khởi tạo params và thêm chống cache
        config.params = { _t: Date.now() };

        // 1. Kiểm tra nếu có từ khóa tìm kiếm
        if (this.searchKeyword.trim()) {
          // Giả định Backend có endpoint /search hoặc xử lý keyword trên endpoint gốc
          url = `${API_BASE_URL}/search`;
          config.params.keyword = this.searchKeyword.trim();
        }

        // Gọi API
        const res = await axios.get(url, config);

        if (res.data && Array.isArray(res.data.data)) {
          this.customers = res.data.data.map(this.formatApiDataToForm);
        } else {
          this.customers = [];
        }
      } catch (err) {
        // ... (Xử lý lỗi) ...
      }
    },
    handleSearch() {
      this.customersCurrentPage = 1;
      this.fetchCustomers();
    },
    handleResetSearch() {
      this.searchKeyword = ""; // Xóa keyword
      this.customersCurrentPage = 1; // Reset trang
      this.fetchCustomers(); // Tải lại toàn bộ
    },
    validateBeforeSend() {
      if (!this.form.tenKhachHang || !this.form.tenKhachHang.trim()) {
        alert("Tên khách hàng không được để trống");
        return false;
      }
      if (!this.form.soDienThoai || !this.form.soDienThoai.trim()) {
        alert("Số điện thoại không được để trống");
        return false;
      }
      if (
        this.form.email &&
        !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(this.form.email)
      ) {
        alert("Email không hợp lệ");
        return false;
      }
      return true;
    },
    async handleCreate() {
      if (!this.validateBeforeSend()) return;
      try {
        const payload = this.buildPayloadForApi();
        if (payload.maKhachHang === undefined) delete payload.maKhachHang;
        const res = await axios.post(API_BASE_URL, payload, AUTH_CONFIG);
        const newObj = res.data?.data || res.data;
        alert("Thêm thành công!");
        await this.fetchCustomers();
        if (newObj && newObj.id) {
          const found = this.customers.find(
            (c) => c.id === newObj.id || c.maKhachHang === newObj.maKhachHang
          );
          if (found) this.selectCustomer(found);
          else this.resetForm();
        } else {
          this.resetForm();
        }
      } catch (err) {
        console.error("Lỗi khi thêm:", err.response || err);
        const msg =
          err.response?.data?.message || err.response?.data || "Lỗi server";
        alert(`Lỗi khi thêm khách hàng: ${msg}`);
      }
    },
    async handleUpdate() {
      if (!this.form.id) return alert("Chọn khách hàng để sửa.");
      if (!this.validateBeforeSend()) return;
      try {
        const payload = this.buildPayloadForApi();
        if (payload.maKhachHang === undefined) delete payload.maKhachHang;
        await axios.put(
          `${API_BASE_URL}/${this.form.id}`,
          payload,
          AUTH_CONFIG
        );
        alert("Cập nhật thành công!");
        await this.fetchCustomers();
        const found = this.customers.find((c) => c.id === this.form.id);
        if (found) this.selectCustomer(found);
      } catch (err) {
        console.error("Lỗi khi cập nhật:", err.response || err);
        const msg = err.response?.data?.message || "Lỗi server";
        alert(`Lỗi khi cập nhật: ${msg}`);
      }
    },
    async handleDelete() {
      if (!this.form.id) return alert("Chọn khách hàng để xóa.");

      // Xác định trạng thái hiện tại dưới dạng số (0 hoặc 1)
      const currentStatus = this.form.trangThai === "Hoạt động" ? 1 : 0;
      const newStatus = 1 - currentStatus; // 1 -> 0, hoặc 0 -> 1
      const action = newStatus === 0 ? "xóa (Tắt)" : "kích hoạt";

      if (
        !confirm(
          `Bạn có chắc chắn muốn ${action} khách hàng ${this.form.tenKhachHang}?`
        )
      )
        return;

      try {
        // Payload chỉ cần chứa các trường cần thiết, bao gồm trạng thái mới
        const payload = this.buildPayloadForApi();

        // Ghi đè trạng thái trong payload bằng trạng thái mới (dạng số)
        payload.trangThai = newStatus;

        // Yêu cầu PUT (Cập nhật) để chuyển đổi trạng thái
        await axios.put(
          `${API_BASE_URL}/${this.form.id}`,
          payload,
          AUTH_CONFIG
        );

        alert(`Chuyển trạng thái thành công: ${action}!`);
        await this.fetchCustomers(); // Tải lại dữ liệu
        this.resetForm();
      } catch (err) {
        console.error("Lỗi khi chuyển đổi trạng thái:", err.response || err);
        const msg = err.response?.data?.message || "Lỗi server";
        alert(`Lỗi khi ${action} khách hàng: ${msg}`);
      }
    },
    exportExcel() {
      if (!this.customers.length) {
        return alert("Không có dữ liệu để xuất.");
      }
      const headers = [
        "Mã KH",
        "Tên KH",
        "Giới tính",
        "Email",
        "SĐT",
        "Trạng thái",
      ].join(",");
      const dataRows = this.customers
        .map((c) =>
          [
            `"${c.maKhachHang}"`,
            `"${c.tenKhachHang}"`,
            `"${c.gioiTinh}"`,
            `"${c.email}"`,
            `"${c.soDienThoai}"`,
            `"${c.trangThai}"`,
          ].join(",")
        )
        .join("\n");
      const csv = headers + "\n" + dataRows;
      const blob = new Blob([csv], {
        type: "text/csv;charset=utf-8;",
      });
      const link = document.createElement("a");
      link.href = URL.createObjectURL(blob);
      link.setAttribute(
        "download",
        `DanhSachKhachHang_${new Date().getTime()}.csv`
      );
      link.click();
      URL.revokeObjectURL(link.href);
    },
    prevCustomerPage() {
      if (this.customersCurrentPage > 1) this.customersCurrentPage--;
    },
    nextCustomerPage() {
      if (this.customersCurrentPage < this.totalCustomersPages)
        this.customersCurrentPage++;
    },
    async fetchHistory(customerId) {
      this.resetFilter();
      try {
        const res = await axios.get(
          `${API_BASE_URL}/${customerId}/history`,
          AUTH_CONFIG
        );
        const lich = res.data?.data?.lichSuGiaoDich || [];
        this.historyList = lich;
        this.filteredHistory = [...this.historyList];
        this.currentPage = 1;
      } catch (err) {
        console.error("Lỗi tải lịch sử:", err.response || err);
        this.historyList = [];
        this.filteredHistory = [];
      }
    },
    applyFilter() {
      this.filteredHistory = this.historyList.filter((h) => {
        let ok = true;
        const ngay = new Date(h.ngayTao);
        if (this.filter.fromDate) {
          const f = new Date(this.filter.fromDate);
          f.setHours(0, 0, 0, 0);
          ok = ok && ngay >= f;
        }
        if (this.filter.toDate) {
          const t = new Date(this.filter.toDate);
          t.setHours(23, 59, 59, 999);
          ok = ok && ngay <= t;
        }
        if (
          this.filter.minAmount !== null &&
          this.filter.minAmount !== 0 &&
          this.filter.minAmount !== ""
        )
          ok = ok && h.tongThanhToan >= this.filter.minAmount;
        if (
          this.filter.maxAmount !== null &&
          this.filter.maxAmount !== 0 &&
          this.filter.maxAmount !== ""
        )
          ok = ok && h.tongThanhToan <= this.filter.maxAmount;
        return ok;
      });
      this.currentPage = 1;
    },
    resetFilter() {
      this.filter = {
        fromDate: "",
        toDate: "",
        minAmount: null,
        maxAmount: null,
      };
      this.filteredHistory = [...this.historyList];
      this.currentPage = 1;
    },
    formatDate(ts) {
      if (!ts) return "";
      return new Date(ts).toLocaleDateString("vi-VN");
    },
    formatCurrency(v) {
      if (v === null || v === undefined) return "0 VNĐ";
      return new Intl.NumberFormat("vi-VN", {
        style: "currency",
        currency: "VND",
      }).format(v);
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
