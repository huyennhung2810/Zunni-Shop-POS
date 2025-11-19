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
@Table(name = "hinhThucThanhToan")
public class HinhThucThanhToan  {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "ID", nullable = false, length = 36)
    private String id;

    @Size(max = 10)
    @Column(name = "ma_hinh_thuc_thanh_toan", length = 10)
    private String maHinhThucThanhToan;

    @Size(max = 50)
    @Nationalized
    @Column(name = "ten_hinh_thuc_thanh_toan", length = 50)
    private String tenHinhThucThanhToan;

    @ColumnDefault("0")
    @Column(name = "trang_thai", columnDefinition = "tinyint")
    private Short trangThai;

}