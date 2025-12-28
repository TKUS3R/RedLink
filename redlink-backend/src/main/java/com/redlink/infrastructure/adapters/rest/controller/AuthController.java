package com.redlink.infrastructure.adapters.rest.controller;

import com.redlink.application.ports.in.AuthUseCase;
import com.redlink.infrastructure.adapters.rest.dto.RegisterRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthUseCase auth;

    public AuthController(AuthUseCase auth) {
        this.auth = auth;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        UUID id = auth.register(req.email(), req.username(), req.password());
        return ResponseEntity.ok(Map.of("userId", id.toString()));
    }
}
