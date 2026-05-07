package com.aastpharma.controllers;

import com.aastpharma.models.User;
import com.aastpharma.repositories.UserRepository;
import com.aastpharma.services.AuthService;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = authService.authenticate(email, password);
        if (user == null) {
            model.addAttribute("error", "Invalid email or password.");
            return "login";
        }
        session.setAttribute("userId", user.getId());
        return "redirect:/home";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String fullName,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String studentId,
                           @RequestParam String phone,
                           Model model) {
        User user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setStudentId(studentId);
        user.setPhone(phone);

        String error = authService.register(user, password);
        if (error != null) {
            model.addAttribute("error", error);
            return "register";
        }

        model.addAttribute("success", "Account created successfully. Please login.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
