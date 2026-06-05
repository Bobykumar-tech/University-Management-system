package com.college.controller;

import com.college.entity.*;
import com.college.service.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final StudentService studentService;
    private final TeacherService teacherService;
    private final CourseService courseService;

    public AdminController(StudentService s, TeacherService t, CourseService c) {
        this.studentService = s;
        this.teacherService = t;
        this.courseService = c;
    }

    // ==================== STUDENTS ====================

    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students/list";
    }

    @GetMapping("/students/add")
    public String addStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/add";
    }

    @PostMapping("/students/save")
    public String saveStudent(@Valid @ModelAttribute Student student,
                              BindingResult result,
                              RedirectAttributes ra) {
        if (result.hasErrors()) return "students/add";
        studentService.saveStudent(student);
        ra.addFlashAttribute("success", "Student saved successfully!");
        return "redirect:/admin/students";
    }

    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        return "students/edit";
    }

    @PostMapping("/students/update")
    public String updateStudent(@Valid @ModelAttribute Student student,
                                BindingResult result,
                                RedirectAttributes ra) {
        if (result.hasErrors()) return "students/edit";
        studentService.saveStudent(student);
        ra.addFlashAttribute("success", "Student updated successfully!");
        return "redirect:/admin/students";
    }

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes ra) {
        studentService.deleteStudent(id);
        ra.addFlashAttribute("success", "Student deleted!");
        return "redirect:/admin/students";
    }

    // ==================== TEACHERS ====================

    @GetMapping("/teachers")
    public String listTeachers(Model model) {
        model.addAttribute("teachers", teacherService.getAllTeachers());
        return "teachers/list";
    }

    @GetMapping("/teachers/add")
    public String addTeacherForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        return "teachers/add";
    }

    @PostMapping("/teachers/save")
    public String saveTeacher(@Valid @ModelAttribute Teacher teacher,
                              BindingResult result,
                              RedirectAttributes ra) {
        if (result.hasErrors()) return "teachers/add";
        teacherService.saveTeacher(teacher);
        ra.addFlashAttribute("success", "Teacher saved successfully!");
        return "redirect:/admin/teachers";
    }

    @GetMapping("/teachers/edit/{id}")
    public String editTeacherForm(@PathVariable Long id, Model model) {
        model.addAttribute("teacher", teacherService.getTeacherById(id));
        return "teachers/edit";
    }

    @PostMapping("/teachers/update")
    public String updateTeacher(@Valid @ModelAttribute Teacher teacher,
                                BindingResult result,
                                RedirectAttributes ra) {
        if (result.hasErrors()) return "teachers/edit";
        teacherService.saveTeacher(teacher);
        ra.addFlashAttribute("success", "Teacher updated!");
        return "redirect:/admin/teachers";
    }

    @GetMapping("/teachers/delete/{id}")
    public String deleteTeacher(@PathVariable Long id, RedirectAttributes ra) {
        teacherService.deleteTeacher(id);
        ra.addFlashAttribute("success", "Teacher deleted!");
        return "redirect:/admin/teachers";
    }

    // ==================== COURSES ====================

    @GetMapping("/courses")
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "courses/list";
    }

    @GetMapping("/courses/add")
    public String addCourseForm(Model model) {
        model.addAttribute("course", new Course());
        return "courses/add";
    }

    @PostMapping("/courses/save")
    public String saveCourse(@Valid @ModelAttribute Course course,
                             BindingResult result,
                             RedirectAttributes ra) {
        if (result.hasErrors()) return "courses/add";
        courseService.saveCourse(course);
        ra.addFlashAttribute("success", "Course saved successfully!");
        return "redirect:/admin/courses";
    }

    @GetMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes ra) {
        courseService.deleteCourse(id);
        ra.addFlashAttribute("success", "Course deleted!");
        return "redirect:/admin/courses";
    }
}
