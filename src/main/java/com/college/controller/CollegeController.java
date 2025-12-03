package com.college.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.college.entity.Student;
import com.college.service.CollegeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CollegeController {

    private final CollegeService collegeService;

    public CollegeController(CollegeService collegeService) {
        this.collegeService = collegeService;
    }
    @GetMapping("/")
    public String welcome() {
        return "welcome";
    }
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }
    @PostMapping("/register")
    public String registerStudent(@ModelAttribute Student student, Model model) {
        collegeService.saveStudent(student);
        model.addAttribute("message", "Registration successful! Please login.");
        return "login";
    }
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("student", new Student());
        return "login";
    }
    @PostMapping("/login")
    public String loginStudent(@ModelAttribute Student student, HttpSession session, Model model) {
        // Simple login: check if student email exists in DB
        List<Student> students = collegeService.getAllStudents();
        for (Student s : students) {
            if (s.getEmail().equalsIgnoreCase(student.getEmail())) {
                session.setAttribute("student", s);
                return "redirect:/dashboard";
            }
        }
        model.addAttribute("error", "Invalid login. Email not found.");
        return "login";
    }
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        Student loggedInStudent = (Student) session.getAttribute("student");
        if (loggedInStudent == null) {
            return "redirect:/login";
        }
        List<Student> students = collegeService.getAllStudents();
        model.addAttribute("students", students);
        model.addAttribute("studentName", loggedInStudent.getName());
        return "dashboard";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
