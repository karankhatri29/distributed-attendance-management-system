package com.attendance.controller;

import com.attendance.model.User;
import com.attendance.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;

@Controller
public class RootController {

    private final UserRepository userRepository;

    public RootController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    @Transactional
    public void initUsers() {
        System.out.println("Initializing users...");
        if (userRepository.findById("admin").isEmpty()) {
            userRepository.save(new User("admin", "admin123", "ADMIN"));
            System.out.println("Saved admin");
        }
        if (userRepository.findById("user").isEmpty()) {
            userRepository.save(new User("user", "user123", "USER"));
            System.out.println("Saved user");
        }
        if (userRepository.findById("kiosk").isEmpty()) {
            userRepository.save(new User("kiosk", "kiosk123", "KIOSK"));
            System.out.println("Saved kiosk");
        }
    }

    // ➤ Show login page
    @GetMapping("/")
    public String loginPage() {
        return "login"; // Thymeleaf template: login.html
    }

    // ➤ Process login
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {
        User user = userRepository.findById(username).orElse(null);
        System.out.println("Login attempt: " + username + ", found user: " + user);
        if (user != null && user.getPassword().equals(password)) {
            if ("ADMIN".equals(user.getRole())) {
                return "redirect:/admin";
            } else if ("USER".equals(user.getRole())) {
                return "redirect:/user/" + username;
            } else if ("KIOSK".equals(user.getRole())) {
                return "redirect:/kiosk";
            }
        }
        model.addAttribute("error", "Invalid credentials!");
        return "login";
    }

    // ➤ Placeholder empty route
    @GetMapping("/empty")
    public String empty() {
        return "empty"; // Thymeleaf template: empty.html
    }
}