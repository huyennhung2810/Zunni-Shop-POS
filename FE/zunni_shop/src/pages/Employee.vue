<template>
  <div class="w-100">
    <div class="bg-white p-4 w-100 border-bottom">
      <h3 class="h5 fw-semibold mb-3 text-dark">Thông tin nhân viên</h3>

      <div class="row g-3 mb-4">
        <div class="col-md-6">
          <label class="form-label">Họ và tên</label>
          <input
            v-model="form.tenNhanVien"
            placeholder="Tên Nhân viên"
            class="form-control"
          />
        </div>

        <div class="col-md-6">
          <label class="form-label">Mã Nhân viên</label>
          <input
            v-model="form.maNhanVien"
            placeholder="Tự động"
            class="form-control"
            disabled
          />
        </div>

        <div class="col-md-6">
          <label class="form-label d-block mb-2">Giới tính:</label>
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

        <div class="col-md-6">
          <label class="form-label">Chức vụ</label>
          <select v-model="form.idChucVu" class="form-select">
            <option disabled value="">-- Chọn chức vụ --</option>
            <option v-for="cv in chucVuList" :key="cv.id" :value="cv.id">
              {{ cv.ten }}
            </option>
          </select>
        </div>

        <div class="col-md-6">
          <label class="form-label">Ngày sinh</label>
          <input v-model="form.ngaySinh" type="date" class="form-control" />
        </div>

        <div class="col-md-6">
          <label class="form-label">Email</label>
          <input
            v-model="form.email"
            placeholder="Email"
            class="form-control"
          />
        </div>

        <div class="col-md-6">
          <label class="form-label">Địa chỉ</label>
          <input
            v-model="form.diaChi"
            placeholder="Địa chỉ"
            class="form-control"
          />
        </div>

        <div class="col-md-6">
          <label class="form-label">Số điện thoại</label>
          <input
            v-model="form.soDienThoai"
            placeholder="Số điện thoại"
            class="form-control"
          />
        </div>

        <div class="col-md-6">
          <label class="form-label">Tên đăng nhập</label>
          <input
            v-model="form.tenDangNhap"
            placeholder="Tên đăng nhập"
            class="form-control"
          />
        </div>

        <div class="col-md-6">
          <label class="form-label">Mật khẩu</label>
          <input
            v-model="form.matKhau"
            type="password"
            placeholder="Nhập mật khẩu (bắt buộc khi thêm mới)"
            class="form-control"
          />
        </div>

        <div class="col-md-6">
          <label class="form-label d-block mb-2">Trạng thái:</label>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Hoạt động"
              v-model="form.trangThai"
              id="radioHD_NV"
            />
            <label class="form-check-label" for="radioHD_NV">Hoạt động</label>
          </div>
          <div class="form-check form-check-inline">
            <input
              class="form-check-input"
              type="radio"
              value="Không hoạt động"
              v-model="form.trangThai"
              id="radioKHD_NV"
            />
            <label class="form-check-label" for="radioKHD_NV"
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

    <div class="bg-white p-4 w-100">
      <h4 class="h5 fw-semibold mb-4 text-dark">Danh sách nhân viên</h4>

      <div class="d-flex flex-wrap gap-3 mb-4">
        <input
          v-model="filter.timKiem"
          placeholder="Tìm Kiếm..."
          class="form-control flex-grow-1"
        />
        <select
          v-model="filter.gioiTinh"
          class="form-select"
          style="width: 150px"
        >
          <option value="">Giới Tính</option>
          <option value="Nam">Nam</option>
          <option value="Nữ">Nữ</option>
        </select>
        <select
          v-model="filter.trangThai"
          class="form-select"
          style="width: 150px"
        >
          <option value="">Trạng thái</option>
          <option value="Hoạt động">Hoạt động</option>
          <option value="Không hoạt động">Không hoạt động</option>
        </select>
        <button @click="handleFilter" class="btn btn-primary">Lọc</button>
        <button @click="handleResetFilter" class="btn btn-secondary">
          Làm mới
        </button>
      </div>

      <div class="table-responsive">
        <table class="table table-hover align-middle">
          <thead class="table-light">
            <tr>
              <th class="p-2 border-bottom">Mã nhân viên</th>
              <th class="p-2 border-bottom">Tên nhân viên</th>
              <th class="p-2 border-bottom">Ngày Sinh</th>
              <th class="p-2 border-bottom">Giới tính</th>
              <th class="p-2 border-bottom">Địa chỉ</th>
              <th class="p-2 border-bottom">Email</th>
              <th class="p-2 border-bottom">SĐT</th>
              <th class="p-2 border-bottom">Chức vụ</th>
              <th class="p-2 border-bottom">Trạng thái</th>
            </tr>
          </thead>
          <tbody>
            <tr
              v-for="nv in paginatedEmployees"
              :key="nv.id"
              @click="selectEmployee(nv)"
              :class="{
                'table-primary': nv.id === form.id,
                'cursor-pointer': true,
              }"
            >
              <td class="p-2 border-bottom">{{ nv.maNhanVien }}</td>
              <td class="p-2 border-bottom">{{ nv.tenNhanVien }}</td>
              <td class="p-2 border-bottom">{{ formatDate(nv.ngaySinh) }}</td>
              <td class="p-2 border-bottom">{{ nv.gioiTinh }}</td>
              <td class="p-2 border-bottom">{{ nv.diaChi }}</td>
              <td class="p-2 border-bottom">{{ nv.email }}</td>
              <td class="p-2 border-bottom">{{ nv.soDienThoai }}</td>
              <td class="p-2 border-bottom">{{ nv.chucVu }}</td>
              <td class="p-2 border-bottom">
                <span
                  :class="
                    nv.trangThai === 'Hoạt động'
                      ? 'badge bg-success'
                      : 'badge bg-danger'
                  "
                >
                  {{ nv.trangThai }}
                </span>
              </td>
            </tr>
            <tr v-if="!paginatedEmployees.length">
              <td colspan="9" class="p-3 text-center text-muted">
                Không tìm thấy nhân viên.
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <div class="d-flex justify-content-end mt-3 gap-2 small">
        <button
          @click="prevEmployeePage"
          :disabled="employeesCurrentPage === 1"
          class="btn btn-secondary btn-sm"
        >
          Trước
        </button>
        <span class="d-flex align-items-center px-2 text-dark"
          >Trang {{ employeesCurrentPage }} / {{ totalEmployeesPages }}</span
        >
        <button
          @click="nextEmployeePage"
          :disabled="employeesCurrentPage === totalEmployeesPages"
          class="btn btn-secondary btn-sm"
        >
          Sau
        </button>
      </div>
    </div>
  </div>
</template>
<script>
import axios from "axios";

// THAY ĐỔI API ENDPOINT
const API_BASE_URL = "http://localhost:8080/api/v1/admin/nhanVien";
const USERNAME = "user";
const PASSWORD = "281003";
const AUTH_CONFIG = {
  headers: {
    Authorization: "Basic " + btoa(`${USERNAME}:${PASSWORD}`),
    "Content-Type": "application/json",
  },
};

export default {
  name: "NhanVienManagement",
  data() {
    return {
      employees: [],
      filter: {
        timKiem: "",
        gioiTinh: "",
        trangThai: "",
      },
      employeesCurrentPage: 1,
      employeesPageSize: 5, // --- QUAN TRỌNG: MOCK DATA --- // Dữ liệu 'id' ('CV01', 'CV02') ở đây BẮT BUỘC PHẢI TỒN TẠI // trong bảng 'ChucVu' của Database, nếu không sẽ gây LỖI 500

      chucVuList: [
        { id: "6B907789-D147-4E7A-8458-7FB0FDAD23CC", ten: "ADIM" },
        { id: "EBEF0A04-CFD4-4A98-BF0F-AC0F90E616FC", ten: "STAFF" },
      ],

      form: {
        id: null,
        maNhanVien: "Tự động",
        tenNhanVien: "",
        gioiTinh: "Nam",
        ngaySinh: "",
        diaChi: "",
        tenDangNhap: "",
        matKhau: "",
        idChucVu: "", // Phải là ID, ví dụ 'CV01'
        email: "",
        soDienThoai: "",
        trangThai: "Hoạt động",
      },
    };
  },
  computed: {
    totalEmployeesPages() {
      return Math.ceil(this.employees.length / this.employeesPageSize) || 1;
    }, // Sửa lại logic: Cắt mảng (slice) dữ liệu thô, SAU ĐÓ format (map)

    paginatedEmployees() {
      const start = (this.employeesCurrentPage - 1) * this.employeesPageSize;
      const rawSlice = this.employees.slice(
        start,
        start + this.employeesPageSize
      ); // Map dữ liệu thô sang dữ liệu đã format để hiển thị
      return rawSlice.map(this.formatApiDataToForm);
    },
  },
  mounted() {
    this.fetchEmployees();
  },

  methods: {
    formatDate(dateString) {
      if (!dateString) return "";
      const date = new Date(dateString);
      if (!isNaN(date)) {
        return date.toLocaleDateString("vi-VN");
      }
      return dateString;
    },

    formatDateForInput(dateString) {
      if (!dateString) return "";
      const date = new Date(dateString);
      if (!isNaN(date)) {
        const year = date.getFullYear();
        const month = (date.getMonth() + 1).toString().padStart(2, "0");
        const day = date.getDate().toString().padStart(2, "0");
        return `${year}-${month}-${day}`;
      }
      return "";
    },

    formatApiDataToForm(nv) {
      // 'nv' là 1 object thô từ API (trong mảng this.employees)
      const chucVuObj = this.chucVuList.find((cv) => cv.id === nv.idChucVu);
      return {
        id: nv.id || null,
        maNhanVien: nv.maNhanVien || "Tự động",
        tenNhanVien: nv.tenNhanVien || "",
        gioiTinh: nv.gioiTinh === true || nv.gioiTinh === "Nam" ? "Nam" : "Nữ",
        ngaySinh: this.formatDateForInput(nv.ngaySinh),
        diaChi: nv.diaChi || "",
        tenDangNhap: nv.tenDangNhap || "", // Cần có 'tenDangNhap' từ API
        matKhau: "", // Luôn để trống
        idChucVu: nv.idChucVu || "", // Cần có 'idChucVu' từ API
        // Thêm trường 'chucVu' (tên chức vụ) để hiển thị trong bảng
        chucVu: chucVuObj ? chucVuObj.ten : nv.idChucVu || "N/A",
        email: nv.email || "",
        soDienThoai: nv.soDienThoai || "",
        trangThai:
          nv.trangThai === 1 || nv.trangThai === "Hoạt động"
            ? "Hoạt động"
            : "Không hoạt động",
      };
    },

    buildPayloadForApi(isCreate = false) {
      const payload = {
        maNhanVien:
          this.form.maNhanVien && this.form.maNhanVien !== "Tự động"
            ? this.form.maNhanVien
            : undefined,
        tenNhanVien: this.form.tenNhanVien,
        soDienThoai: this.form.soDienThoai,
        email: this.form.email || null,
        gioiTinh: this.form.gioiTinh === "Nam",
        ngaySinh: this.form.ngaySinh || null,
        diaChi: this.form.diaChi || null,
        tenDangNhap: this.form.tenDangNhap,
        idChucVu: this.form.idChucVu,
        trangThai: this.form.trangThai === "Hoạt động" ? 1 : 0,
      };

      if (isCreate && this.form.matKhau) {
        payload.matKhau = this.form.matKhau;
      }

      return payload;
    },

    resetForm() {
      this.form = {
        id: null,
        maNhanVien: "Tự động",
        tenNhanVien: "",
        gioiTinh: "Nam",
        ngaySinh: "",
        diaChi: "",
        tenDangNhap: "",
        matKhau: "",
        idChucVu: "",
        email: "",
        soDienThoai: "",
        trangThai: "Hoạt động",
      };
      this.employeesCurrentPage = 1;
    },

    selectEmployee(nv) {
      // 'nv' ở đây là dữ liệu ĐÃ ĐƯỢC FORMAT từ 'paginatedEmployees'
      this.form = { ...nv };

      // DEBUG LOG: Kiểm tra console (F12) sau khi bấm vào 1 dòng
      console.log("Đã chọn nhân viên (dữ liệu trong form):", this.form);
      // Bạn PHẢI thấy 'idChucVu' và 'tenDangNhap' có dữ liệu ở đây
    },

    async fetchEmployees() {
      try {
        const config = { ...AUTH_CONFIG };
        const params = { _t: Date.now() };
        if (this.filter.timKiem) params.keyword = this.filter.timKiem.trim();

        if (this.filter.gioiTinh) {
          params.gioiTinh = this.filter.gioiTinh === "Nam";
        }
        if (this.filter.trangThai) {
          params.trangThai = this.filter.trangThai === "Hoạt động" ? 1 : 0;
        }

        config.params = params;

        const res = await axios.get(API_BASE_URL, config);

        if (res.data && Array.isArray(res.data.data)) {
          // Lưu dữ liệu thô từ API
          this.employees = res.data.data;
        } else {
          this.employees = [];
        }
      } catch (err) {
        console.error("Lỗi khi tải nhân viên:", err.response || err);
        alert("Không thể tải danh sách nhân viên.");
        this.employees = [];
      }
    }, // --- HÀM `paginatedEmployees` BỊ TRÙNG ĐÃ ĐƯỢC XÓA KHỎI ĐÂY ---

    handleFilter() {
      this.employeesCurrentPage = 1;
      this.fetchEmployees();
    },

    handleResetFilter() {
      this.filter = { timKiem: "", gioiTinh: "", trangThai: "" };
      this.employeesCurrentPage = 1;
      this.fetchEmployees();
    },

    validateBeforeSend(isCreate = false) {
      if (!this.form.tenNhanVien || !this.form.tenNhanVien.trim()) {
        alert("Tên nhân viên không được để trống");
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
      if (!this.form.idChucVu) {
        alert("Vui lòng chọn chức vụ");
        return false;
      }
      if (!this.form.tenDangNhap || !this.form.tenDangNhap.trim()) {
        alert("Tên đăng nhập không được để trống");
        return false;
      }
      if (isCreate && (!this.form.matKhau || !this.form.matKhau.trim())) {
        alert("Mật khẩu không được để trống khi thêm mới");
        return false;
      }
      return true;
    },

    async handleCreate() {
      if (!this.validateBeforeSend(true)) return;
      try {
        const payload = this.buildPayloadForApi(true);

        const res = await axios.post(API_BASE_URL, payload, AUTH_CONFIG);

        alert("Thêm thành công!");
        await this.fetchEmployees();
        this.resetForm();
      } catch (err) {
        console.error(
          "Lỗi khi thêm:",
          err.response?.data || err.response || err
        );
        const msg =
          err.response?.data?.message ||
          err.response?.data?.errors?.[0]?.defaultMessage ||
          `Lỗi 500: Server gặp sự cố. Kiểm tra log Spring Boot.`;
        alert(`Lỗi khi thêm nhân viên: ${msg}`);
      }
    },

    async handleUpdate() {
      if (!this.form.id) return alert("Chọn nhân viên để sửa.");
      if (!this.validateBeforeSend(false)) return;
      try {
        const payload = this.buildPayloadForApi(false);

        await axios.put(
          `${API_BASE_URL}/${this.form.id}`,
          payload,
          AUTH_CONFIG
        );
        alert("Cập nhật thành công!");

        const oldPage = this.employeesCurrentPage;
        await this.fetchEmployees(); // Giữ nguyên trang và chọn lại
        this.employeesCurrentPage = oldPage;
        const found = this.employees.find((c) => c.id === this.form.id);
        if (found) {
          // Phải format lại dữ liệu thô 'found' trước khi gán vào form
          this.selectEmployee(this.formatApiDataToForm(found));
        }
      } catch (err) {
        console.error(
          "Lỗi khi cập nhật:",
          err.response?.data || err.response || err
        );
        const msg =
          err.response?.data?.message ||
          err.response?.data?.errors?.[0]?.defaultMessage ||
          "Lỗi server";
        alert(`Lỗi khi cập nhật: ${msg}`);
      }
    },

    async handleDelete() {
      if (!this.form.id) return alert("Chọn nhân viên để thay đổi trạng thái.");

      const currentStatus = this.form.trangThai === "Hoạt động" ? 1 : 0;
      const newStatus = 1 - currentStatus;
      const action = newStatus === 0 ? "vô hiệu hóa" : "kích hoạt";

      if (
        !confirm(
          `Bạn có chắc chắn muốn ${action} nhân viên ${this.form.tenNhanVien}?`
        )
      )
        return;

      try {
        // Cần build payload đầy đủ để vượt qua validation
        const payload = this.buildPayloadForApi(false);
        payload.trangThai = newStatus; // Ghi đè trạng thái mới

        await axios.put(
          `${API_BASE_URL}/${this.form.id}`,
          payload,
          AUTH_CONFIG
        );

        alert(`Chuyển trạng thái thành công: ${action}!`);
        await this.fetchEmployees();
        this.resetForm();
      } catch (err) {
        console.error(
          "Lỗi khi chuyển đổi trạng thái:",
          err.response?.data || err.response || err
        );
        const msg =
          err.response?.data?.message ||
          err.response?.data?.errors?.[0]?.defaultMessage ||
          "Lỗi server";
        alert(`Lỗi khi ${action} nhân viên: ${msg}`);
      }
    },

    exportExcel() {
      if (!this.employees.length) {
        return alert("Không có dữ liệu để xuất.");
      }

      const formattedData = this.employees.map(this.formatApiDataToForm);

      const headers = [
        "Mã NV",
        "Tên NV",
        "Giới tính",
        "Ngày Sinh",
        "Địa chỉ",
        "Email",
        "SĐT",
        "Chức vụ",
        "Trạng thái",
      ].join(",");

      const dataRows = formattedData
        .map((c) => {
          // 'c.chucVu' đã có tên chức vụ do formatApiDataToForm xử lý
          return [
            `"${c.maNhanVien}"`,
            `"${c.tenNhanVien}"`,
            `"${c.gioiTinh}"`,
            `"${this.formatDate(c.ngaySinh)}"`,
            `"${c.diaChi}"`,
            `"${c.email}"`,
            `"${c.soDienThoai}"`,
            `"${c.chucVu}"`,
            `"${c.trangThai}"`,
          ].join(",");
        })
        .join("\n");

      const csv = "\uFEFF" + headers + "\n" + dataRows;
      const blob = new Blob([csv], {
        type: "text/csv;charset=utf-8;",
      });
      const link = document.createElement("a");
      link.href = URL.createObjectURL(blob);
      link.setAttribute(
        "download",
        `DanhSachNhanVien_${new Date().getTime()}.csv`
      );
      link.click();
      URL.revokeObjectURL(link.href);
    },

    prevEmployeePage() {
      if (this.employeesCurrentPage > 1) this.employeesCurrentPage--;
    },
    nextEmployeePage() {
      if (this.employeesCurrentPage < this.totalEmployeesPages)
        this.employeesCurrentPage++;
    },
  },
};
</script>
