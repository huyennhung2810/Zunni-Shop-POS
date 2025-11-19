package com.example.product1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class PhieuGiamGia {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "ID", nullable = false, length = 36)
    private String id;

    @Size(max = 20)
    @Column(name = "ma_phieu_giam_gia", length = 20)
    private String maPhieuGiamGia;

    @Size(max = 100)
    @Nationalized
    @Column(name = "ten_phieu_giam_gia", length = 100)
    private String tenPhieuGiamGia;

    @Column(name = "phan_tram_giam")
    private Integer phanTramGiam;

    @Column(name = "dieu_kien_nhan_phieu")
    private BigDecimal dieuKienNhanPhieu;

    @Column(name = "dieu_kien_kich_hoat")
    private BigDecimal dieuKienKichHoat;

    @ColumnDefault("0")
    @Column(name = "trang_thai", columnDefinition = "tinyint")
    private Short trangThai;

    @Column(name = "created_date")
    private Long createdDate;

    @Column(name = "ngay_ket_thuc")
    private Long ngayKetThuc;

    @Column(name = "ngay_bat_dau")
    private Long ngayBatDau;

}