package com.donation.service;

import com.donation.entity.Consumer;
import com.donation.entity.Donor;
import com.donation.repository.ConsumerRepository;
import com.donation.repository.DonorRepository;
import com.donation.util.JwtUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {

    private final DonorRepository donorRepository;
    private final ConsumerRepository consumerRepository;
    private final JwtUtil jwtUtil;

    public AuthService(DonorRepository donorRepository,
                       ConsumerRepository consumerRepository,
                       JwtUtil jwtUtil) {
        this.donorRepository = donorRepository;
        this.consumerRepository = consumerRepository;
        this.jwtUtil = jwtUtil;
    }

    public Map<String, Object> signIn(String email, String password,
                                      String role, HttpServletResponse response) {

        String normalizedRole = role.toLowerCase();
        String token;
        Map<String, Object> result = new HashMap<>();

        if (normalizedRole.equals("donor")) {
            Donor donor = donorRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Invalid email or password"));

            if (!donor.getPassword().equals(password)) {
                throw new RuntimeException("Invalid email or password");
            }

            token = jwtUtil.generateToken(email, "DONOR", donor.getId());

            result.put("userId", donor.getId());
            result.put("name", donor.getName());
            result.put("email", donor.getEmail());
            result.put("role", "DONOR");

        } else if (normalizedRole.equals("consumer")) {
            Consumer consumer = consumerRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Invalid email or password"));

            if (!consumer.getPassword().equals(password)) {
                throw new RuntimeException("Invalid email or password");
            }

            token = jwtUtil.generateToken(email, "CONSUMER", consumer.getId());

            result.put("userId", consumer.getId());
            result.put("name", consumer.getName());
            result.put("email", consumer.getEmail());
            result.put("role", "CONSUMER");

        } else {
            throw new RuntimeException("Invalid role");
        }

        // Set JWT in HttpOnly cookie
        Cookie cookie = new Cookie("jwt", token);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(86400); // 1 day in seconds
        // cookie.setSecure(true); // Uncomment in production (HTTPS)
        response.addCookie(cookie);

        result.put("token", token);
        return result;
    }
}