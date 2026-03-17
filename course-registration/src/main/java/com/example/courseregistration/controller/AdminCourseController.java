package com.example.courseregistration.controller;

import com.example.courseregistration.entity.Course;
import com.example.courseregistration.service.CourseService;
import com.example.courseregistration.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin/courses")
@RequiredArgsConstructor
public class AdminCourseController {

    private final CourseService courseService;
    private final CategoryRepository categoryRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "admin/course-list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/course-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Course course,
                       @RequestParam("imageFile") MultipartFile imageFile,
                       @RequestParam(value = "category.id", required = false) Long categoryId) {
        if (categoryId != null) {
            categoryRepository.findById(categoryId).ifPresent(course::setCategory);
        }
        courseService.saveCourse(course, imageFile);
        return "redirect:/admin/courses";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/course-form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute Course course,
                         @RequestParam("imageFile") MultipartFile imageFile,
                         @RequestParam(value = "category.id", required = false) Long categoryId) {
        if (categoryId != null) {
            categoryRepository.findById(categoryId).ifPresent(course::setCategory);
        }
        courseService.updateCourse(id, course, imageFile);
        return "redirect:/admin/courses";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/courses";
    }
}
