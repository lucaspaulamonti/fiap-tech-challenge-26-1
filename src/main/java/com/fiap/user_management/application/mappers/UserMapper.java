package com.fiap.user_management.application.mappers;

import com.fiap.user_management.application.dtos.UserRequestDTO;
import com.fiap.user_management.application.dtos.UserResponseDTO;
import com.fiap.user_management.infrastructure.entities.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    UserEntity forUserEntity(UserRequestDTO dto);

    UserResponseDTO forResponseDTO(UserEntity entity);
    List<UserResponseDTO> forListUserResponseDTO(List<UserEntity> list);
}
