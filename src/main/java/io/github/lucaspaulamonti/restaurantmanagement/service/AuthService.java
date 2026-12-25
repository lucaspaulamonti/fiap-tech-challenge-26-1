package io.github.lucaspaulamonti.restaurantmanagement.service;

import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginResponseDTO;
import io.github.lucaspaulamonti.restaurantmanagement.entity.UserEntity;
import io.github.lucaspaulamonti.restaurantmanagement.exception.InvalidCredentialsException;
import io.github.lucaspaulamonti.restaurantmanagement.mapper.UserMapper;
import io.github.lucaspaulamonti.restaurantmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository repository;
    private final UserMapper mapper;
    private final PasswordEncoder encoder;

    public LoginResponseDTO login(LoginRequestDTO dto){
        if (dto.getUsername() == null || dto.getPassword() == null) {
            throw new InvalidCredentialsException();
        }

        UserEntity user = repository.findByUsername(dto.getUsername())
                .filter(found -> encoder.matches(dto.getPassword(), found.getPassword()))
                .orElseThrow(InvalidCredentialsException::new);

        return LoginResponseDTO.builder()
                .user(mapper.forResponseDTO(user))
                .build();
    }
}
