package org.catolica.user.clean.architecture.infraestructure.adapters.input.mapper;

import org.catolica.user.clean.architecture.domain.model.User;
import org.catolica.user.clean.architecture.infraestructure.adapters.input.dto.UserResponse;
import org.mapstruct.factory.Mappers;

public interface UserRequestMapper {

    UserRequestMapper INSTANCE = Mappers.getMapper(UserRequestMapper.class);

    UserResponse toUserResponse(User user);
}
