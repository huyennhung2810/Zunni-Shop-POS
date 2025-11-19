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
@Table(name = "kieuDang")
public class KieuDang {
    @Id
    @GeneratedValue(generator = "uuid2") // Khuyến nghị sử dụng uuid2
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "ID", nullable = false, updatable = false, length = 36)
    private String id;

    @Size(max = 10)
    @Column(name = "ma_kieu_dang", length = 10)
    private String maKieuDang;

    @Size(max = 50)
    @Nationalized
    @Column(name = "ten_kieu_dang", length = 50)
    private String tenKieuDang;

    @ColumnDefault("0")
    @Column(name = "trang_thai", columnDefinition = "tinyint")
    private Short trangThai;

    @Column(name = "created_date")
    private Long createdDate;

}