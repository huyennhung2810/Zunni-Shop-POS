package com.example.product1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Nationalized;

import java.io.Serializable;

@Getter
@Setter
@Entity
@Table(name = "hoaDon")
public class HoaDon {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "ID", nullable = false, length = 36)
    private String id;

    @Size(max = 10)
    @Column(name = "ma_hoa_don", length = 10)
    private String maHoaDon;

    @ManyToOne
    @JoinColumn(name = "id_nhan_vien")
    private com.example.product1.entity.NhanVien idNhanVien;

    @ManyToOne
    @JoinColumn(name = "id_khach_hang")
    private com.example.product1.entity.KhachHang idKhachHang;

    @ManyToOne
    @JoinColumn(name = "id_phieu_giam_gia_khach_hang")
    private PhieuGiamGiaKhachHang idPhieuGiamGiaKhachHang;

    @ManyToOne
    @JoinColumn(name = "id_hinh_thuc_thanh_toan")
    private HinhThucThanhToan idHinhThucThanhToan;

    @Column(name = "tinh_trang")
    private Boolean tinhTrang;

    @ColumnDefault("0")
    @Column(name = "trang_thai", columnDefinition = "tinyint")
    private Short trangThai;

    @Column(name = "created_date")
    private Long createdDate;

    @Size(max = 300)
    @Nationalized
    @Column(name = "mo_ta", length = 300)
    private String moTa;

    @Column(name = "ngay_thanh_toan")
    private Long ngayThanhToan;

}