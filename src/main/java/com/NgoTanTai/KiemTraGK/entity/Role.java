package com.NgoTanTai.KiemTraGK.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "Role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long role_id;

    @Column(nullable = false, unique = true)
    private String name; // ADMIN hoặc STUDENT
}