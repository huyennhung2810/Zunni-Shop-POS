<template>
  <div class="container-fluid p-4" style="background-color: #f4f7fa">
    <div classs="row g-4">
      <div class="col-lg-8">
        <div class="card shadow-sm mb-4">
          <div class="card-header bg-white p-3">
            <h5 class="h6 mb-0 fw-semibold">Hóa Đơn Chờ</h5>
          </div>
          <div class="card-body p-3">
            <div class="mb-3">
              <button class="btn btn-outline-primary me-2">
                <i class="bi bi-qr-code-scan"></i> Quét mã QR
              </button>
              <button class="btn btn-primary" @click="taoHoaDonMoi">
                <i class="bi bi-plus-circle"></i> Tạo mới hóa đơn
              </button>
            </div>
            <div class="table-responsive" style="max-height: 200px">
              <table class="table table-hover table-sm align-middle">
                <thead class="table-light sticky-top">
                  <tr>
                    <th>Mã HĐ</th>
                    <th>Ngày Tạo</th>
                    <th>Nhân Viên</th>
                    <th>Tổng sản phẩm</th>
                    <th>Trạng Thái</th>
                    <th>Hành động</th>
                  </tr>
                </thead>
                <tbody>
                  <tr
                    v-for="hd in hoaDonCho"
                    :key="hd.id"
                    @click="chonHoaDon(hd)"
                    :class="{ 'table-primary': hd.id === selectedHoaDonId }"
                    style="cursor: pointer"
                  >
                    <td>{{ hd.maHoaDon }}</td>
                    <td>{{ formatDate(hd.ngayTao) }}</td>
                    <td>{{ hd.nhanVien }}</td>
                    <td>{{ hd.tongSanPham }}</td>
                    <td>
                      <span class="badge bg-warning text-dark">{{
                        hd.trangThai
                      }}</span>
                    </td>
                    <td>
                      <button
                        class="btn btn-danger btn-sm"
                        @click.stop="xoaHoaDon(hd.id)"
                      >
                        Xóa
                      </button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>

        <div class="card shadow-sm mb-4">
          <div
            class="card-header bg-white p-3 d-flex justify-content-between align-items-center"
          >
            <h5 class="h6 mb-0 fw-semibold">
              Giỏ Hàng (Hóa đơn: {{ selectedHoaDon?.maHoaDon }})
            </h5>
            <button
              class="btn btn-outline-danger btn-sm"
              :disabled="!selectedHoaDonId"
            >
              Xóa (Hủy)
            </button>
          </div>
          <div class="card-body p-0">
            <div class="table-responsive" style="max-height: 250px">
              <table class="table table-sm align-middle mb-0">
                <thead class="table-light sticky-top">
                  <tr>
                    <th>Mã</th>
                    <th>Tên</th>
                    <th>Số lượng</th>
                    <th>Đơn giá</th>
                    <th>Giảm giá</th>
                    <th>Thành tiền</th>
                    <th></th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-if="!gioHang.length">
                    <td colspan="7" class="text-center p-4 text-muted">
                      Vui lòng chọn sản phẩm
                    </td>
                  </tr>
                  <tr v-for="item in gioHang" :key="item.id">
                    <td>{{ item.maSanPham }}</td>
                    <td>{{ item.tenSanPham }}</td>
                    <td>
                      <input
                        type="number"
                        class="form-control form-control-sm"
                        style="width: 70px"
                        v-model.number="item.soLuong"
                        min="1"
                        @change="capNhatSoLuong(item)"
                      />
                    </td>
                    <td>{{ formatCurrency(item.donGia) }}</td>
                    <td>{{ formatCurrency(item.giamGia) }}</td>
                    <td>
                      {{
                        formatCurrency(
                          item.soLuong * (item.donGia - item.giamGia)
                        )
                      }}
                    </td>
                    <td>
                      <button
                        class="btn btn-link text-danger btn-sm p-0"
                        @click="xoaKhoiGioHang(item.id)"
                      >
                        <i class="bi bi-trash-fill"></i>
                      </button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>

        <div class="card shadow-sm">
          <div class="card-header bg-white p-3">
            <input
              type="text"
              class="form-control"
              placeholder="Tìm kiếm sản phẩm (Tên, Mã, Kích thước...)"
              v-model="searchProductKeyword"
            />
          </div>
          <div class="card-body p-0">
            <div class="table-responsive" style="max-height: 400px">
              <table class="table table-hover table-sm align-middle mb-0">
                <thead class="table-light sticky-top">
                  <tr>
                    <th>Mã</th>
                    <th>Tên</th>
                    <th>Kích thước</th>
                    <th>Màu sắc</th>
                    <th>Chất liệu</th>
                    <th>Số lượng</th>
                    <th>Đơn giá</th>
                  </tr>
                </thead>
                <tbody>
                  <tr vC-if="loading.sanPham">
                    <td colspan="7" class="text-center p-4">
                      <div class="spinner-border spinner-border-sm"></div>
                      Đang tải sản phẩm...
                    </td>
                  </tr>
                  <tr
                    v-for="sp in filteredSanPham"
                    :key="sp.id"
                    @click="themVaoGioHang(sp)"
                    style="cursor: pointer"
                    title="Thêm vào giỏ hàng"
                  >
                    <td>{{ sp.maSanPhamChiTiet }}</td>
                    <td>{{ sp.tenSanPham }}</td>
                    <td>{{ sp.kichThuoc }}</td>
                    <td>{{ sp.mauSac }}</td>
                    <td>{{ sp.chatLieu }}</td>
                    <td>{{ sp.soLuong }}</td>
                    <td>{{ formatCurrency(sp.donGia) }}</td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>

      <div class="col-lg-4">
        <div class="card shadow-sm sticky-top" style="top: 20px">
          <div class="card-header bg-primary text-white">
            <h5 class="h6 mb-0 fw-semibold">TẠI QUẦY</h5>
          </div>
          <div class="card-body p-4" style="max-height: 85vh; overflow-y: auto">
            <h6 class="fw-semibold">Thông tin khách hàng</h6>
            <div class="input-group mb-2">
              <input
                type="text"
                class="form-control"
                placeholder="Mã KH hoặc SĐT"
                v-model="searchCustomerKeyword"
              />
              <button class="btn btn-primary" @click="timKhachHang">
                Chọn
              </button>
            </div>
            <div class="mb-3">
              <label class="form-label">Họ tên KH:</label>
              <input
                type="text"
                class="form-control bg-light"
                :value="selectedKhachHang?.tenKhachHang || 'Khách bán lẻ'"
                readonly
              />
            </div>

            <h6 class="fw-semibold">Thông tin hóa đơn</h6>
            <div class="row g-3 mb-3">
              <div class="col-6">
                <label class="form-label">Mã hóa đơn:</label>
                <input
                  type="text"
                  class="form-control bg-light"
                  :value="selectedHoaDon?.maHoaDon || '...'"
                  readonly
                />
              </div>
              <div class="col-6">
                <label class="form-label">Ngày Tạo:</label>
                <input
                  type="text"
                  class="form-control bg-light"
                  :value="
                    selectedHoaDon ? formatDate(selectedHoaDon.ngayTao) : '...'
                  "
                  readonly
                />
              </div>
              <div class="col-12">
                <label class="form-label">Nhân viên:</label>
                <input
                  type="text"
                  class="form-control bg-light"
                  :value="selectedHoaDon?.nhanVien || 'Nguyễn Anh Tuấn'"
                  readonly
                />
              </div>
            </div>

            <h6 class="fw-semibold">Thanh toán</h6>
            <div class="row g-3 mb-3">
              <div class="col-12">
                <label class="form-label">Tổng tiền hàng:</label>
                <h4 class="fw-bold text-dark">
                  {{ formatCurrency(tongTienGioHang) }}
                </h4>
              </div>

              <div class="col-12">
                <label class="form-label">Hình thức thanh toán:</label>
                <select
                  class="form-select"
                  v-model="paymentForm.idHinhThucThanhToan"
                >
                  <option :value="null" disabled>-- Chọn hình thức --</option>
                  <option
                    v-for="httt in hinhThucThanhToanList"
                    :key="httt.id"
                    :value="httt.id"
                  >
                    {{ httt.tenHinhThucThanhToan }}
                  </option>
                </select>
              </div>

              <div class="col-12">
                <label class="form-label">Phiếu giảm giá:</label>
                <div class="input-group">
                  <input
                    type="text"
                    class="form-control"
                    placeholder="Mã phiếu"
                    v-model="paymentForm.maPhieuGiamGia"
                  />
                  <button
                    class="btn btn-outline-primary"
                    @click="apDungPhieuGiamGia"
                  >
                    Áp dụng
                  </button>
                </div>
                <small class="text-danger d-block mt-1">
                  {{
                    giamGiaTuPhieu > 0
                      ? `Đã giảm: ${formatCurrency(giamGiaTuPhieu)}`
                      : ""
                  }}
                </small>
              </div>

              <div class="col-12">
                <label class="form-label">Tiền khách trả:</label>
                <input
                  type="number"
                  class="form-control"
                  v-model.number="paymentForm.tienKhachTra"
                  min="0"
                />
              </div>

              <div class="col-12">
                <label class="form-label">Tiền thừa:</label>
                <h5 class="fw-bold text-success">
                  {{ formatCurrency(tienThua) }}
                </h5>
              </div>

              <div class="col-12">
                <label class="form-label">Ghi chú:</label>
                <textarea
                  class="form-control"
                  rows="2"
                  v-model="paymentForm.ghiChu"
                ></textarea>
              </div>
            </div>

            <hr />

            <div class="d-flex justify-content-between align-items-center mb-3">
              <span class="h5 fw-bold mb-0">Tổng cộng:</span>
              <span class="h4 fw-bold text-danger mb-0">{{
                formatCurrency(tongThanhToan)
              }}</span>
            </div>

            <button
              class="btn btn-success btn-lg w-100"
              @click="thanhToan"
              :disabled="!selectedHoaDonId || loading.thanhToan"
            >
              <span
                v-if="loading.thanhToan"
                class="spinner-border spinner-border-sm"
              ></span>
              <span v-else>Thanh Toán (F9)</span>
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "BanHangTaiQuay",
  data() {
    return {
      // 1. Dữ liệu từ API (Mock)
      hoaDonCho: [
        {
          id: "hd001",
          maHoaDon: "MHD001",
          ngayTao: 1676307600000,
          nhanVien: "Nguyễn Anh Tuấn",
          tongSanPham: 3,
          trangThai: "Chưa thanh toán",
        },
        {
          id: "hd002",
          maHoaDon: "MHD002",
          ngayTao: 1676394000000,
          nhanVien: "Nguyễn Anh Tuấn",
          tongSanPham: 1,
          trangThai: "Chưa thanh toán",
        },
      ],
      sanPhamList: [
        // Đây là DTO SanPhamChiTietResponse đã được "flatten"
        {
          id: "spct001",
          maSanPhamChiTiet: "SPCT012",
          tenSanPham: "Quần Short Kaki Mềm Thun QS202 29",
          kichThuoc: "29",
          mauSac: "Đỏ",
          chatLieu: "Cotton",
          soLuong: 12,
          donGia: 620000.0,
        },
        {
          id: "spct002",
          maSanPhamChiTiet: "SPCT007",
          tenSanPham: "Áo VestSang Trọng VST410",
          kichThuoc: "XXL",
          mauSac: "Đen",
          chatLieu: "Oxfod",
          soLuong: 10,
          donGia: 1500000.0,
        },
        {
          id: "spct003",
          maSanPhamChiTiet: "SPCT014",
          tenSanPham: "Quần Short Kaki Mềm Thun QS202 29",
          kichThuoc: "29",
          mauSac: "Xanh Dương",
          chatLieu: "Cotton",
          soLuong: 10,
          donGia: 620000.0,
        },
        {
          id: "spct004",
          maSanPhamChiTiet: "SPCT008",
          tenSanPham: "Áo VestSang Trọng VST410",
          kichThuoc: "L",
          mauSac: "Đen",
          chatLieu: "Oxfod",
          soLuong: 10,
          donGia: 1500000.0,
        },
      ],
      hinhThucThanhToanList: [
        { id: "httt01", tenHinhThucThanhToan: "Tiền mặt" },
        { id: "httt02", tenHinhThucThanhToan: "Chuyển khoản" },
        { id: "httt03", tenHinhThucThanhToan: "Quét thẻ" },
      ],

      // 2. Trạng thái (State) của trang
      selectedHoaDonId: null,
      selectedHoaDon: null,
      selectedKhachHang: null, // { id: "kh001", maKhachHang: "KH001", tenKhachHang: "Khách bán lẻ" }
      gioHang: [], // Sẽ được tải khi chọn hóa đơn
      searchProductKeyword: "",
      searchCustomerKeyword: "",

      paymentForm: {
        tienKhachTra: 0,
        maPhieuGiamGia: "",
        idHinhThucThanhToan: "httt01", // Mặc định tiền mặt
        ghiChu: "",
      },

      loading: {
        sanPham: false,
        thanhToan: false,
      },
    };
  },

  computed: {
    // Lọc sản phẩm dựa trên từ khóa tìm kiếm
    filteredSanPham() {
      if (!this.searchProductKeyword) {
        return this.sanPhamList;
      }
      const keyword = this.searchProductKeyword.toLowerCase();
      return this.sanPhamList.filter(
        (sp) =>
          sp.tenSanPham.toLowerCase().includes(keyword) ||
          sp.maSanPhamChiTiet.toLowerCase().includes(keyword) ||
          sp.mauSac.toLowerCase().includes(keyword) ||
          sp.kichThuoc.toLowerCase().includes(keyword)
      );
    },

    // Tính toán các giá trị cho form thanh toán
    tongTienGioHang() {
      return this.gioHang.reduce((total, item) => {
        return total + item.soLuong * (item.donGia - item.giamGia);
      }, 0);
    },
    giamGiaTuPhieu() {
      // TODO: Logic gọi API validate phiếu giảm giá
      // Tạm thời hardcode
      return this.paymentForm.maPhieuGiamGia === "GIAMGIA10"
        ? this.tongTienGioHang * 0.1
        : 0;
    },
    tongThanhToan() {
      return this.tongTienGioHang - this.giamGiaTuPhieu;
    },
    tienThua() {
      const thua = this.paymentForm.tienKhachTra - this.tongThanhToan;
      return thua > 0 ? thua : 0;
    },
  },

  mounted() {
    // Khi component tải, bạn sẽ gọi các API để lấy dữ liệu
    // this.fetchHoaDonCho();
    // this.fetchSanPhamList();
    // this.fetchHinhThucThanhToan();

    // Chọn sẵn hóa đơn đầu tiên (để demo)
    if (this.hoaDonCho.length > 0) {
      this.chonHoaDon(this.hoaDonCho[0]);
    }
  },

  methods: {
    // --- Các hàm gọi API (đã tạo sườn) ---
    fetchHoaDonCho() {
      console.log("Đang gọi API lấy danh sách hóa đơn chờ...");
      // TODO: axios.get('/api/v1/hoaDon?trangThai=cho')
      // .then(res => { this.hoaDonCho = res.data.data; })
    },
    fetchSanPhamList() {
      console.log("Đang gọi API lấy danh sách sản phẩm...");
      this.loading.sanPham = true;
      // TODO: axios.get('/api/v1/sanPhamChiTiet/choBan')
      // .then(res => { this.sanPhamList = res.data.data; })
      // .finally(() => { this.loading.sanPham = false; })
    },
    fetchHinhThucThanhToan() {
      console.log("Đang gọi API lấy hình thức thanh toán...");
      // TODO: axios.get('/api/v1/hinhThucThanhToan')
      // .then(res => { this.hinhThucThanhToanList = res.data.data; })
    },

    // --- Các hàm xử lý nghiệp vụ ---
    taoHoaDonMoi() {
      console.log("Tạo hóa đơn mới...");
      // TODO: axios.post('/api/v1/hoaDon')
      // .then(res => {
      //   const newHoaDon = res.data.data;
      //   this.hoaDonCho.unshift(newHoaDon); // Thêm vào đầu danh sách
      //   this.chonHoaDon(newHoaDon); // Tự động chọn
      // })
      alert("Đã tạo hóa đơn mới (demo)");
      const newId = `hd${Date.now()}`;
      const newHoaDon = {
        id: newId,
        maHoaDon: `MHD${this.hoaDonCho.length + 1}`,
        ngayTao: Date.now(),
        nhanVien: "Nguyễn Anh Tuấn",
        tongSanPham: 0,
        trangThai: "Chưa thanh toán",
      };
      this.hoaDonCho.unshift(newHoaDon);
      this.chonHoaDon(newHoaDon);
    },

    chonHoaDon(hoaDon) {
      console.log("Đã chọn hóa đơn:", hoaDon.maHoaDon);
      this.selectedHoaDonId = hoaDon.id;
      this.selectedHoaDon = hoaDon;

      // TODO: Gọi API lấy chi tiết hóa đơn (giỏ hàng và khách hàng)
      // axios.get(`/api/v1/hoaDon/${hoaDon.id}`)
      // .then(res => {
      //   this.selectedHoaDon = res.data.data;
      //   this.gioHang = res.data.data.hoaDonChiTietList;
      //   this.selectedKhachHang = res.data.data.khachHang;
      // })

      // (Demo)
      if (hoaDon.maHoaDon === "MHD001") {
        this.gioHang = [
          {
            id: "hdct01",
            maSanPham: "SPCT012",
            tenSanPham: "Quần Short Kaki",
            soLuong: 2,
            donGia: 620000.0,
            giamGia: 0,
          },
          {
            id: "hdct02",
            maSanPham: "SPCT007",
            tenSanPham: "Áo VestSang Trọng",
            soLuong: 1,
            donGia: 1500000.0,
            giamGia: 50000.0,
          },
        ];
      } else {
        this.gioHang = [];
      }
      this.selectedKhachHang = {
        id: "kh001",
        maKhachHang: "KH001",
        tenKhachHang: "Khách bán lẻ",
      };
    },

    xoaHoaDon(id) {
      if (!confirm("Bạn có chắc muốn xóa hóa đơn này?")) return;
      console.log("Xóa hóa đơn:", id);
      // TODO: axios.delete(`/api/v1/hoaDon/${id}`)
      // .then(() => {
      //    this.hoaDonCho = this.hoaDonCho.filter(hd => hd.id !== id);
      //    if (this.selectedHoaDonId === id) {
      //      this.selectedHoaDonId = null;
      //      this.selectedHoaDon = null;
      //      this.gioHang = [];
      //    }
      // })
    },

    themVaoGioHang(sanPham) {
      if (!this.selectedHoaDonId) {
        alert("Vui lòng tạo hoặc chọn hóa đơn trước.");
        return;
      }
      console.log("Thêm vào giỏ:", sanPham.maSanPhamChiTiet);
      // TODO: axios.post(`/api/v1/hoaDon/${this.selectedHoaDonId}/themSanPham`, {
      //    sanPhamChiTietId: sanPham.id,
      //    soLuong: 1
      // })
      // .then(res => {
      //   this.gioHang = res.data.data.hoaDonChiTietList; // Tải lại giỏ hàng
      // })

      // (Demo)
      const existingItem = this.gioHang.find(
        (item) => item.maSanPham === sanPham.maSanPhamChiTiet
      );
      if (existingItem) {
        existingItem.soLuong++;
      } else {
        this.gioHang.push({
          id: `new${Date.now()}`,
          maSanPham: sanPham.maSanPhamChiTiet,
          tenSanPham: sanPham.tenSanPham,
          soLuong: 1,
          donGia: sanPham.donGia,
          giamGia: 0, // Backend cần tính toán
        });
      }
    },

    xoaKhoiGioHang(itemId) {
      console.log("Xóa item:", itemId);
      // TODO: axios.delete(`/api/v1/hoaDonChiTiet/${itemId}`)
      // .then(res => {
      //   this.gioHang = res.data.data.hoaDonChiTietList;
      // })

      // (Demo)
      this.gioHang = this.gioHang.filter((item) => item.id !== itemId);
    },

    capNhatSoLuong(item) {
      if (item.soLuong <= 0) {
        this.xoaKhoiGioHang(item.id);
        return;
      }
      console.log("Cập nhật số lượng:", item.id, item.soLuong);
      // TODO: axios.put(`/api/v1/hoaDonChiTiet/${item.id}`, { soLuong: item.soLuong })
      // .then(res => {
      //   this.gioHang = res.data.data.hoaDonChiTietList;
      // })
    },

    timKhachHang() {
      console.log("Tìm khách hàng:", this.searchCustomerKeyword);
      // TODO: axios.get(`/api/v1/khachHang/search?keyword=${this.searchCustomerKeyword}`)
      // .then(res => {
      //   // Hiển thị modal chọn khách
      //   // ... sau khi chọn:
      //   const kh = res.data.data[0]; // Giả sử chọn cái đầu tiên
      //   this.chonKhachHang(kh);
      // })
    },

    chonKhachHang(khachHang) {
      this.selectedKhachHang = khachHang;
      // TODO: axios.put(`/api/v1/hoaDon/${this.selectedHoaDonId}/setKhachHang`, { khachHangId: khachHang.id })
    },

    apDungPhieuGiamGia() {
      console.log("Áp dụng phiếu:", this.paymentForm.maPhieuGiamGia);
      // TODO: axios.get(`/api/v1/phieuGiamGia/validate?code=${this.paymentForm.maPhieuGiamGia}&tongTien=${this.tongTienGioHang}`)
      // .then(res => {
      //   this.giamGiaTuPhieu = res.data.data.giaTriGiam;
      // })
      // .catch(err => {
      //   alert(err.response.data.message);
      // })
    },

    thanhToan() {
      if (!this.selectedHoaDonId) {
        alert("Chưa có hóa đơn để thanh toán.");
        return;
      }
      if (this.tongThanhToan > this.paymentForm.tienKhachTra) {
        alert("Tiền khách trả chưa đủ.");
        return;
      }
      if (!this.paymentForm.idHinhThucThanhToan) {
        alert("Vui lòng chọn hình thức thanh toán.");
        return;
      }

      this.loading.thanhToan = true;
      console.log("Thanh toán hóa đơn:", this.selectedHoaDonId);

      const payload = {
        idHoaDon: this.selectedHoaDonId,
        idKhachHang: this.selectedKhachHang?.id,
        idPhieuGiamGia:
          this.giamGiaTuPhieu > 0 ? "ID_PHIEU_GIA_GIA_DA_AP_DUNG" : null,
        idHinhThucThanhToan: this.paymentForm.idHinhThucThanhToan,
        tienKhachTra: this.paymentForm.tienKhachTra,
        tienThua: this.tienThua,
        tongTien: this.tongTienGioHang,
        tongThanhToan: this.tongThanhToan,
        ghiChu: this.paymentForm.ghiChu,
      };

      console.log("Payload thanh toán:", payload);

      // TODO: axios.post(`/api/v1/hoaDon/thanhToan`, payload)
      // .then(res => {
      //   alert("Thanh toán thành công!");
      //   // Xóa hóa đơn khỏi danh sách chờ
      //   this.hoaDonCho = this.hoaDonCho.filter(hd => hd.id !== this.selectedHoaDonId);
      //   // Reset state
      //   this.selectedHoaDonId = null;
      //   this.selectedHoaDon = null;
      //   this.gioHang = [];
      //   this.selectedKhachHang = null;
      // })
      // .catch(err => { alert("Thanh toán thất bại: " + err.response.data.message); })
      // .finally(() => { this.loading.thanhToan = false; })

      // (Demo)
      setTimeout(() => {
        alert("Thanh toán thành công!");
        this.hoaDonCho = this.hoaDonCho.filter(
          (hd) => hd.id !== this.selectedHoaDonId
        );
        this.selectedHoaDonId = null;
        this.selectedHoaDon = null;
        this.gioHang = [];
        this.selectedKhachHang = null;
        this.loading.thanhToan = false;
      }, 1000);
    },

    // --- Helpers ---
    formatCurrency(value) {
      if (!value) return "0 ₫";
      return new Intl.NumberFormat("vi-VN", {
        style: "currency",
        currency: "VND",
      }).format(value);
    },
    formatDate(timestamp) {
      if (!timestamp) return "";
      const date = new Date(timestamp);
      return date.toLocaleDateString("vi-VN", {
        day: "2-digit",
        month: "2-digit",
        year: "numeric",
      });
    },
  },
};
</script>

<style scoped>
/* Thêm style để các bảng cuộn mượt mà */
.table-responsive {
  overflow-y: auto;
}
.table thead th {
  white-space: nowrap;
}
.table tbody td {
  white-space: nowrap;
  vertical-align: middle;
}
</style>
