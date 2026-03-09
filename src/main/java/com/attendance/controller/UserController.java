package com.attendance.controller;

import com.attendance.model.Attendance;
import com.attendance.repository.AttendanceRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    private final AttendanceRepository attendanceRepo;

    public UserController(AttendanceRepository attendanceRepo) {
        this.attendanceRepo = attendanceRepo;
    }

    @GetMapping("/{username}")
    public String userDashboard(@PathVariable String username, Model model) {
        List<Attendance> records = attendanceRepo.findByUserId(username);
        model.addAttribute("records", records);
        model.addAttribute("username", username);
        return "user"; // Thymeleaf template
    }
}