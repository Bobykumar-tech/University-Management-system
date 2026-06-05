package com.college.controller;

import com.college.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    private final StudentService studentService;
    private final TeacherService teacherService;
    private final CourseService courseService;

    public AuthController(StudentService s, TeacherService t, CourseService c) {
        this.studentService = s;
        this.teacherService = t;
        this.courseService = c;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalStudents", studentService.countStudents());
        model.addAttribute("totalTeachers", teacherService.countTeachers());
        model.addAttribute("totalCourses", courseService.countCourses());
        return "dashboard";
    }
}
