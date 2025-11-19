package com.example.product1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.GenericGenerator;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "hoaDonChiTiet")
public class HoaDonChiTiet {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Size(max = 36)
    @Column(name = "ID", nullable = false, length = 36)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_hoa_don")
    private HoaDon idHoaDon;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_san_pham_chi_tiet")
    private com.example.product1.entity.SanPhamChiTiet idSanPhamChiTiet;

    @Column(name = "so_luong")
    private Integer soLuong;

    @Column(name = "don_gia")
    private BigDecimal donGia;

    @ColumnDefault("0")
    @Column(name = "trang_thai", columnDefinition = "tinyint")
    private Short trangThai;

    @Column(name = "created_date")
    private Long createdDate;

    @Size(max = 10)
    @Column(name = "ma_hoa_don_chi_tiet", length = 10)
    private String maHoaDonChiTiet;

}