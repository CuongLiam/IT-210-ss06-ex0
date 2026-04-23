package com.edupath.controller;

import com.edupath.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService service;

    @GetMapping
    public String root() {
        return "redirect:/course/list";
    }

    // LIST + FILTER
    @GetMapping("/list")
    public String list(
            @RequestParam(name = "level", defaultValue = "ALL") String level,
            @RequestParam(name = "maxPrice", defaultValue = "99999999") double maxPrice,
            Model model) {

        var courses = service.filter(level, maxPrice);

        model.addAttribute("courses", courses);

        if (courses.isEmpty()) {
            model.addAttribute("message",
                    "Hiện chưa có lớp học phù hợp với trình độ này");
        }

        return "course/course-list";
    }

    // DETAIL
    @GetMapping("/detail/{code}")
    public String detail(@PathVariable("code") String code, Model model) {

        var c = service.findByCode(code);

        if (c == null) return "redirect:/course/list";

        model.addAttribute("course", c);
        return "course/course-detail";
    }

    // EDIT FORM
    @GetMapping("/edit/{code}")
    public String edit(@PathVariable("code") String code, Model model) {

        var c = service.findByCode(code);
        if (c == null) return "redirect:/course/list";

        model.addAttribute("course", c);
        return "course/course-edit";
    }

    // UPDATE (PRG)
    @PostMapping("/update")
    public String update(@ModelAttribute("course") com.edupath.model.Course course) {
        service.update(course);
        return "redirect:/course/list";
    }

    // DELETE LOGIC
    @PostMapping("/delete/{code}")
    public String delete(@PathVariable("code") String code, Model model) {

        boolean ok = service.delete(code);

        if (!ok) {
            model.addAttribute("error",
                    "Không thể hủy khóa học đã có học viên đăng ký");
        }

        return "redirect:/course/list";
    }


}