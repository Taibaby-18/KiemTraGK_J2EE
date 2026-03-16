package com.NgoTanTai.KiemTraGK.controller;

import com.NgoTanTai.KiemTraGK.entity.Course;
import com.NgoTanTai.KiemTraGK.service.CategoryService;
import com.NgoTanTai.KiemTraGK.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/courses") // Áp dụng đường dẫn chuẩn bị cho phân quyền
public class AdminCourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private CategoryService categoryService;

    // 1. READ: Hiển thị danh sách khóa học cho Admin
    @GetMapping
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "admin/course-list";
    }

    // 2. CREATE: Hiển thị form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("categories", categoryService.findAll()); // Lấy danh sách category cho dropdown
        return "admin/course-form";
    }

    // 3. CREATE & UPDATE: Xử lý lưu vào Database
    @PostMapping("/save")
    public String saveCourse(@ModelAttribute("course") Course course) {
        courseService.save(course);
        return "redirect:/admin/courses"; // Lưu xong quay về trang danh sách
    }

    // 4. UPDATE: Hiển thị form chỉnh sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Course course = courseService.findById(id);
        model.addAttribute("course", course);
        model.addAttribute("categories", categoryService.findAll());
        return "admin/course-form"; // Dùng chung form với Create
    }

    // 5. DELETE: Xóa khóa học
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") Long id) {
        courseService.deleteById(id);
        return "redirect:/admin/courses";
    }
}