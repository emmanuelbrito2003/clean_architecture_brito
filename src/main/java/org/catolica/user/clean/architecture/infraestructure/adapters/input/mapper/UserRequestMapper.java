package org.catolica.user.clean.architecture.infraestructure.adapters.input.mapper;

import org.catolica.user.clean.architecture.domain.model.User;
import org.catolica.user.clean.architecture.infraestructure.adapters.input.dto.UserRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserRequestMapper {

    UserRequestMapper INSTANCE = Mappers.getMapper(UserRequestMapper.class);

    User toUser(UserRequest request);
}
