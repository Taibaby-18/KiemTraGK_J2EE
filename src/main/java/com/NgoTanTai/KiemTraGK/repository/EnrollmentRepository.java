package com.NgoTanTai.KiemTraGK.repository;

import com.NgoTanTai.KiemTraGK.entity.Enrollment;
import com.NgoTanTai.KiemTraGK.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudent(Student student);
}