package com.NgoTanTai.KiemTraGK.controller;

import com.NgoTanTai.KiemTraGK.entity.Course;
import com.NgoTanTai.KiemTraGK.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private CourseService courseService;

    // Chỉ giữ lại DUY NHẤT một phương thức GetMapping cho / và /home
    @GetMapping({"/", "/home"})
    public String viewHomePage(Model model,
                               @RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
                               @RequestParam(value = "keyword", required = false) String keyword) {
        int pageSize = 5;
        Page<Course> page;

        // Nếu có từ khóa thì tìm kiếm, không thì lấy tất cả theo phân trang
        if (keyword != null && !keyword.isEmpty()) {
            page = courseService.searchCourses(keyword, pageNo, pageSize);
            model.addAttribute("keyword", keyword);
        } else {
            page = courseService.findPaginated(pageNo, pageSize);
        }

        List<Course> listCourses = page.getContent();

        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());
        model.addAttribute("listCourses", listCourses);

        return "home";
    }
}