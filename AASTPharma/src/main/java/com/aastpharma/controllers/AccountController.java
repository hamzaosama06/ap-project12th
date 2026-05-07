package com.aastpharma.controllers;

import com.aastpharma.models.User;
import com.aastpharma.repositories.UserRepository;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AccountController {

    private final UserRepository userRepository;

    public AccountController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/account/edit")
    public String editPage(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        User user = userRepository.findById(userId).orElse(null);
        model.addAttribute("user", user);
        return "edit-account";
    }

    @PostMapping("/account/edit")
    public String edit(@RequestParam String fullName,
                       @RequestParam String studentId,
                       @RequestParam String phone,
                       HttpSession session,
                       Model model) {
        Long userId = (Long) session.getAttribute("userId");
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return "redirect:/login";
        }

        user.setFullName(fullName);
        user.setStudentId(studentId);
        user.setPhone(phone);
        userRepository.save(user);

        model.addAttribute("user", user);
        model.addAttribute("success", "Account updated successfully.");
        return "edit-account";
    }
}
