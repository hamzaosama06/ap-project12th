package com.aastpharma.controllers;

import com.aastpharma.models.Appointment;
import com.aastpharma.models.User;
import com.aastpharma.repositories.AppointmentRepository;
import com.aastpharma.repositories.UserRepository;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    public AppointmentController(AppointmentRepository appointmentRepository, UserRepository userRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/appointments/new")
    public String appointmentPage() {
        return "appointment";
    }

    @PostMapping("/appointments/new")
    public String createAppointment(@RequestParam String appointmentDate,
                                    @RequestParam String appointmentTime,
                                    @RequestParam String reason,
                                    HttpSession session,
                                    Model model) {
        Long userId = (Long) session.getAttribute("userId");
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return "redirect:/login";
        }

        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setAppointmentDate(java.time.LocalDate.parse(appointmentDate));
        appointment.setAppointmentTime(java.time.LocalTime.parse(appointmentTime));
        appointment.setReason(reason);
        appointmentRepository.save(appointment);

        model.addAttribute("appointment", appointment);
        return "appointment-success";
    }
}
