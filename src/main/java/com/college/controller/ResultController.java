package com.college.controller;

import com.college.entity.Result;
import com.college.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/results")
public class ResultController {

    private final ResultService resultService;
    private final StudentService studentService;
    private final CourseService courseService;

    public ResultController(ResultService r, StudentService s, CourseService c) {
        this.resultService = r;
        this.studentService = s;
        this.courseService = c;
    }

    @GetMapping
    public String listResults(Model model) {
        model.addAttribute("results", resultService.getAllResults());
        return "results/list";
    }

    @GetMapping("/add")
    public String addResultForm(Model model) {
        model.addAttribute("result", new Result());
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("courses", courseService.getAllCourses());
        return "results/add";
    }

    @PostMapping("/save")
    public String saveResult(@ModelAttribute Result result, RedirectAttributes ra) {
        resultService.saveResult(result);
        ra.addFlashAttribute("success", "Result saved successfully!");
        return "redirect:/results";
    }

    @GetMapping("/delete/{id}")
    public String deleteResult(@PathVariable Long id, RedirectAttributes ra) {
        resultService.deleteResult(id);
        ra.addFlashAttribute("success", "Result deleted!");
        return "redirect:/results";
    }
}
