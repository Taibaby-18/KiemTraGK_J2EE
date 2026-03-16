package com.NgoTanTai.KiemTraGK.service;

import com.NgoTanTai.KiemTraGK.entity.Course;
import com.NgoTanTai.KiemTraGK.entity.Enrollment;
import com.NgoTanTai.KiemTraGK.entity.Student;
import com.NgoTanTai.KiemTraGK.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public void enroll(Student student, Course course) {
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollDate(LocalDate.now()); // Lưu ngày đăng ký [cite: 10]
        enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getEnrollmentsByStudent(Student student) {
        return enrollmentRepository.findByStudent(student);
    }
}