package com.fiap.user_management.application.services;

import com.fiap.user_management.application.dtos.UserRequestDTO;
import com.fiap.user_management.application.dtos.UserResponseDTO;
import com.fiap.user_management.application.exceptions.EmailAlreadyExistsException;
import com.fiap.user_management.application.exceptions.UserNotFoundException;
import com.fiap.user_management.application.mappers.UserMapper;
import com.fiap.user_management.infrastructure.entities.UserEntity;
import com.fiap.user_management.infrastructure.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    public UserResponseDTO findUserById(Long id){
        return mapper.forResponseDTO(
                repository.findById(id)
                        .orElseThrow(() -> new UserNotFoundException(id))
        );
    }

    public UserResponseDTO findUserByEmail(String email){
        return mapper.forResponseDTO(
                repository.findByEmail(email)
                        .orElseThrow(() -> new UserNotFoundException(email))
        );
    }

    @Transactional
    public void deleteUserById(Long id){
        UserEntity user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        repository.delete(user);
    }
}
