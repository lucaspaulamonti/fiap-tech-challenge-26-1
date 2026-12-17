package com.fiap.user_management.business.services;

import com.fiap.user_management.business.dtos.UserRequestDTO;
import com.fiap.user_management.business.dtos.UserResponseDTO;
import com.fiap.user_management.business.exceptions.EmailAlreadyExistsException;
import com.fiap.user_management.business.exceptions.UserNotFoundException;
import com.fiap.user_management.business.mappers.UserMapper;
import com.fiap.user_management.infrastructure.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;

    public UserResponseDTO saveUser(UserRequestDTO dto){
        try {
            return mapper.forResponseDTO(
                    repository.save(
                            mapper.forUserEntity(dto)
                    )
            );
        } catch (DataIntegrityViolationException e) {
            if (repository.existsByEmail(dto.getEmail())) {
                throw new EmailAlreadyExistsException(dto.getEmail());
            }
            throw e;
        }
    }

    public List<UserResponseDTO> findAllUsers(){
        return mapper.forListUserResponseDTO(
                repository.findAll()
        );
    }

    public UserResponseDTO findUserByEmail(String email){
        return mapper.forResponseDTO(
                repository.findByEmail(email)
                        .orElseThrow(() -> new UserNotFoundException(email))
        );
    }

    public void deleteUserByEmail(String email){
        if (repository.deleteByEmail(email) == 0) {
            throw new UserNotFoundException(email);
        }
    }
}
