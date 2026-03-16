package com.NgoTanTai.KiemTraGK.controller;

import com.NgoTanTai.KiemTraGK.entity.Student;
import com.NgoTanTai.KiemTraGK.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(@ModelAttribute("student") Student student) {
        studentService.registerStudent(student);
        return "redirect:/login?success";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Thêm Mapping cho trang thông báo lỗi quyền truy cập
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}