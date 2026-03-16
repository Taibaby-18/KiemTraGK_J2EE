package com.NgoTanTai.KiemTraGK.service;

import com.NgoTanTai.KiemTraGK.entity.Course;
import com.NgoTanTai.KiemTraGK.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Phân trang (Câu 1)
    public Page<Course> findPaginated(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo - 1, pageSize);
        return this.courseRepository.findAll(pageable);
    }

    // --- Bổ sung cho Câu 2 (CRUD) ---
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public void save(Course course) {
        courseRepository.save(course);
    }

    public Course findById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        courseRepository.deleteById(id);
    }

    public Page<Course> searchCourses(String keyword, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo - 1, pageSize);
        return courseRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }
}