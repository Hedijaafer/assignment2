package com.utm.studentmgmt.controller;

import com.utm.studentmgmt.model.Student;
import com.utm.studentmgmt.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * MVC controller — serves Thymeleaf HTML pages.
 * Functionalities 1-5: List, Add, Edit, Delete, Search.
 */
@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // 1. LIST ALL
    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", service.findAll());
        return "list";
    }

    // 2. ADD - show form
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add";
    }

    // 2. ADD - submit
    @PostMapping
    public String create(@Valid @ModelAttribute("student") Student student,
                         BindingResult result,
                         RedirectAttributes ra) {
        if (result.hasErrors()) return "add";
        service.save(student);
        ra.addFlashAttribute("message", "Student added successfully.");
        return "redirect:/students";
    }

    // 3. EDIT - show form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student s = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student id: " + id));
        model.addAttribute("student", s);
        return "edit";
    }

    // 3. EDIT - submit
    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("student") Student student,
                         BindingResult result,
                         RedirectAttributes ra) {
        if (result.hasErrors()) {
            student.setId(id);
            return "edit";
        }
        student.setId(id);
        service.save(student);
        ra.addFlashAttribute("message", "Student updated successfully.");
        return "redirect:/students";
    }

    // 4. DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.deleteById(id);
        ra.addFlashAttribute("message", "Student deleted.");
        return "redirect:/students";
    }

    // 5. SEARCH
    @GetMapping("/search")
    public String search(@RequestParam(value = "keyword", required = false) String keyword,
                         Model model) {
        model.addAttribute("students", service.search(keyword));
        model.addAttribute("keyword", keyword);
        return "list";
    }
}
