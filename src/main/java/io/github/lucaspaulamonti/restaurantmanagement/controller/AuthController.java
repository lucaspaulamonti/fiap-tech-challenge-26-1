package io.github.lucaspaulamonti.restaurantmanagement.controller;

import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginResponseDTO;
import io.github.lucaspaulamonti.restaurantmanagement.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService service;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto){
        return ResponseEntity.ok(service.login(dto));
    }
}
