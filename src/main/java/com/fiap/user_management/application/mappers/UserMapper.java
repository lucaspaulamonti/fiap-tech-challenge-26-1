package com.fiap.user_management.application.mappers;

import com.fiap.user_management.application.dtos.UserRequestDTO;
import com.fiap.user_management.application.dtos.UserResponseDTO;
import com.fiap.user_management.application.exceptions.InvalidUserTypeException;
import com.fiap.user_management.domain.UserType;
import com.fiap.user_management.infrastructure.entities.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Arrays;
import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    UserEntity forUserEntity(UserRequestDTO dto);

    UserResponseDTO forResponseDTO(UserEntity entity);
    List<UserResponseDTO> forListUserResponseDTO(List<UserEntity> list);

    default UserType toUserType(String value) {
        return Arrays.stream(UserType.values())
                .filter(type -> type.name().equals(value))
                .findFirst()
                .orElseThrow(() -> new InvalidUserTypeException(value));
    }
}
