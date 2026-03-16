package com.NgoTanTai.KiemTraGK.repository;

import com.NgoTanTai.KiemTraGK.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // Tìm kiếm theo tên có chứa từ khóa (không phân biệt hoa thường)
    Page<Course> findByNameContainingIgnoreCase(String name, Pageable pageable);
}