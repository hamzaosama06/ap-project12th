package com.aastpharma.services;

import com.aastpharma.models.User;
import com.aastpharma.repositories.UserRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String register(User user, String rawPassword) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email is already registered.";
        }
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        userRepository.save(user);
        return null;
    }

    public User authenticate(String email, String rawPassword) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if (optionalUser.isPresent() && passwordEncoder.matches(rawPassword, optionalUser.get().getPasswordHash())) {
            return optionalUser.get();
        }
        return null;
    }
}
