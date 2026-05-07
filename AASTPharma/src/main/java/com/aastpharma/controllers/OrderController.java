package com.aastpharma.controllers;

import com.aastpharma.models.Medicine;
import com.aastpharma.models.MedicineOrder;
import com.aastpharma.models.User;
import com.aastpharma.repositories.MedicineOrderRepository;
import com.aastpharma.repositories.MedicineRepository;
import com.aastpharma.repositories.UserRepository;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
public class OrderController {

    private final MedicineRepository medicineRepository;
    private final MedicineOrderRepository medicineOrderRepository;
    private final UserRepository userRepository;

    public OrderController(MedicineRepository medicineRepository,
                           MedicineOrderRepository medicineOrderRepository,
                           UserRepository userRepository) {
        this.medicineRepository = medicineRepository;
        this.medicineOrderRepository = medicineOrderRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/orders/new")
    public String orderPage(Model model) {
        model.addAttribute("medicines", medicineRepository.findAll());
        return "order-medicine";
    }

    @PostMapping("/orders/new")
    public String createOrder(@RequestParam Long medicineId,
                              @RequestParam Integer quantity,
                              @RequestParam String lectureRoom,
                              HttpSession session,
                              Model model) {
        Long userId = (Long) session.getAttribute("userId");
        User user = userRepository.findById(userId).orElse(null);
        Medicine medicine = medicineRepository.findById(medicineId).orElse(null);

        if (user == null || medicine == null) {
            return "redirect:/home";
        }

        MedicineOrder order = new MedicineOrder();
        order.setUser(user);
        order.setMedicine(medicine);
        order.setQuantity(quantity);
        order.setLectureRoom(lectureRoom);
        order.setOrderedAt(LocalDateTime.now());
        medicineOrderRepository.save(order);

        model.addAttribute("order", order);
        return "order-success";
    }
}
