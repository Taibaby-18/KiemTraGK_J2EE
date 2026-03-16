package com.NgoTanTai.KiemTraGK.controller;

import com.NgoTanTai.KiemTraGK.entity.Course;
import com.NgoTanTai.KiemTraGK.entity.Student;
import com.NgoTanTai.KiemTraGK.repository.StudentRepository;
import com.NgoTanTai.KiemTraGK.service.CourseService;
import com.NgoTanTai.KiemTraGK.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;
    @Autowired
    private CourseService courseService;
    @Autowired
    private StudentRepository studentRepository;

    // Câu 6: Xử lý đăng ký môn học
    @GetMapping("/enroll/{id}")
    public String enrollCourse(@PathVariable("id") Long courseId, Authentication auth) {
        String username = auth.getName(); // Lấy username người đang đăng nhập
        Student student = studentRepository.findByUsername(username);
        Course course = courseService.findById(courseId);

        enrollmentService.enroll(student, course);
        return "redirect:/my-courses"; // Đăng ký xong chuyển sang trang cá nhân
    }

    // Câu 7: Trang hiển thị học phần đã đăng ký
    @GetMapping("/my-courses")
    public String viewMyCourses(Model model, Authentication auth) {
        String username = auth.getName();
        Student student = studentRepository.findByUsername(username);
        model.addAttribute("enrollments", enrollmentService.getEnrollmentsByStudent(student));
        return "my-courses";
    }
}