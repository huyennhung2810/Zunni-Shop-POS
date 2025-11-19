package com.example.product1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
@Entity
@Table(name = "dotGiamGia")
public class DotGiamGia {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "ID", nullable = false, length = 36)
    private String id;

    @Size(max = 10)
    @Column(name = "ma_dot_giam_gia", length = 10)
    private String maDotGiamGia;

    @Size(max = 100)
    @Nationalized
    @Column(name = "ten_dot_giam_gia", length = 100)
    private String tenDotGiamGia;

    @ColumnDefault("0")
    @Column(name = "trang_thai", columnDefinition = "tinyint")
    private Short trangThai;

    @Column(name = "created_date")
    private Long createdDate;

    @Column(name = "ngay_bat_dau")
    private Long ngayBatDau;

    @Column(name = "ngay_ket_Thuc")
    private Long ngayKetThuc;

}