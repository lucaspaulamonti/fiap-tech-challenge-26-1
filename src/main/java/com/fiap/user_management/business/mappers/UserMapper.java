package com.fiap.user_management.business.mappers;

import com.fiap.user_management.business.dtos.UserRequestDTO;
import com.fiap.user_management.business.dtos.UserResponseDTO;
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
