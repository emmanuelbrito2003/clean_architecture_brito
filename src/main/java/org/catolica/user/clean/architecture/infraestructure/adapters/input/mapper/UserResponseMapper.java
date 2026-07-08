package org.catolica.user.clean.architecture.infraestructure.adapters.input.mapper;

import org.catolica.user.clean.architecture.domain.model.User;
import org.catolica.user.clean.architecture.infraestructure.adapters.input.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserResponseMapper {
    UserResponseMapper INSTANCE = Mappers.getMapper(UserResponseMapper.class);
    UserResponse toUserResponse(User user);
}
