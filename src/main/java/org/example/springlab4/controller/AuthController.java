package org.example.springlab4.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.springlab4.model.dto.RegisterRequest;
import org.example.springlab4.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register")
    public String register(@RequestBody @Valid RegisterRequest request) {
        if (!authService.register(request)) {
            return "Пользователь с таким E-mail уже существует";
        }
        return "Пользователь успешно зарегистрирован";
    }
    @PostMapping("/register-admin")
    public String registerAdmin(@RequestBody @Valid RegisterRequest request) {
        if (!authService.registerAdmin(request)) {
            return "Пользователь с таким E-mail уже существует";
        }
        return "Пользователь успешно зарегистрирован";
    }
}
