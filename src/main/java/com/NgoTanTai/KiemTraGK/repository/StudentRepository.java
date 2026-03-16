package com.NgoTanTai.KiemTraGK.repository;

import com.NgoTanTai.KiemTraGK.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Student findByUsername(String username);
}