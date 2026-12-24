package com.fiap.usermanagement.mapper;

import com.fiap.usermanagement.dto.UserRequestDTO;
import com.fiap.usermanagement.dto.UserResponseDTO;
import com.fiap.usermanagement.exception.InvalidUserTypeException;
import com.fiap.usermanagement.entity.UserType;
import com.fiap.usermanagement.entity.UserEntity;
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
