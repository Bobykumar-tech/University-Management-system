package com.college.controller;

import com.college.entity.Attendance;
import com.college.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StudentService studentService;
    private final CourseService courseService;

    public AttendanceController(AttendanceService a, StudentService s, CourseService c) {
        this.attendanceService = a;
        this.studentService = s;
        this.courseService = c;
    }

    @GetMapping
    public String listAttendance(Model model) {
        model.addAttribute("attendanceList", attendanceService.getAllAttendance());
        return "attendance/list";
    }

    @GetMapping("/mark")
    public String markForm(Model model) {
        model.addAttribute("attendance", new Attendance());
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("courses", courseService.getAllCourses());
        return "attendance/mark";
    }

    @PostMapping("/save")
    public String saveAttendance(@ModelAttribute Attendance attendance, RedirectAttributes ra) {
        attendanceService.saveAttendance(attendance);
        ra.addFlashAttribute("success", "Attendance marked successfully!");
        return "redirect:/attendance";
    }

    @GetMapping("/delete/{id}")
    public String deleteAttendance(@PathVariable Long id, RedirectAttributes ra) {
        attendanceService.deleteAttendance(id);
        ra.addFlashAttribute("success", "Record deleted!");
        return "redirect:/attendance";
    }
}
