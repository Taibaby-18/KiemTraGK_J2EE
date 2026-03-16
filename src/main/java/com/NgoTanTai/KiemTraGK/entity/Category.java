package com.NgoTanTai.KiemTraGK.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "Category")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
}