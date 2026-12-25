package io.github.lucaspaulamonti.restaurantmanagement.service;

import io.github.lucaspaulamonti.restaurantmanagement.dto.AddressRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.ChangePasswordRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserResponseDTO;
import io.github.lucaspaulamonti.restaurantmanagement.exception.AddressFieldRequiredException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.AddressRequiredException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.EmailAlreadyExistsException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.InvalidCurrentPasswordException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.PasswordRequiredException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.PasswordTooLongException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.UserNotFoundException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.UsernameAlreadyExistsException;
import io.github.lucaspaulamonti.restaurantmanagement.mapper.UserMapper;
import io.github.lucaspaulamonti.restaurantmanagement.entity.UserEntity;
import io.github.lucaspaulamonti.restaurantmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;
    private final PasswordEncoder encoder;

    public UserResponseDTO saveUser(UserRequestDTO dto){
        validateNewPassword(dto.getPassword());
        validateAddress(dto.getAddress());

        UserEntity user = mapper.forUserEntity(dto);
        user.setPassword(encoder.encode(dto.getPassword()));
        user.getAddress().setUser(user);

        try {
            return mapper.forResponseDTO(repository.save(user));
        } catch (DataIntegrityViolationException e) {
            if (repository.existsByEmail(dto.getEmail())) {
                throw new EmailAlreadyExistsException(dto.getEmail());
            }
            if (repository.existsByUsername(dto.getUsername())) {
                throw new UsernameAlreadyExistsException(dto.getUsername());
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

    private void validateCurrentPassword(String currentPassword, String encodedPassword){
        if (currentPassword == null || !encoder.matches(currentPassword, encodedPassword)) {
            throw new InvalidCurrentPasswordException();
        }
    }

    private void validateNewPassword(String newPassword){
        final int bcryptMaxBytes = 72;

        if (newPassword == null || newPassword.isBlank()) {
            throw new PasswordRequiredException();
        }
        if (newPassword.getBytes(StandardCharsets.UTF_8).length > bcryptMaxBytes) {
            throw new PasswordTooLongException(bcryptMaxBytes);
        }
    }

    private void validateAddress(AddressRequestDTO address){
        if (address == null) {
            throw new AddressRequiredException();
        }
        validateAddressField("street", address.getStreet());
        validateAddressField("number", address.getNumber());
        validateAddressField("country", address.getCountry());
    }

    private void validateAddressField(String field, String value){
        if (value == null || value.isBlank()) {
            throw new AddressFieldRequiredException(field);
        }
    }

    @Transactional
    public void changePassword(Long id, ChangePasswordRequestDTO dto){
        UserEntity user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        validateCurrentPassword(dto.getCurrentPassword(), user.getPassword());
        validateNewPassword(dto.getNewPassword());

        user.setPassword(encoder.encode(dto.getNewPassword()));
    }
}
