package com.nek.desafio.controller;


import com.nek.desafio.dto.request.LoginRequest;

import com.nek.desafio.service.AuthService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/login")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
@PostMapping
public String login(@Valid @RequestBody LoginRequest request) {
    return authService.autenticar(request);
}
}