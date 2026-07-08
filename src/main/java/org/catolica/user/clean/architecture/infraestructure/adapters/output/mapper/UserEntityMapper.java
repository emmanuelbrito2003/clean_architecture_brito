package org.catolica.user.clean.architecture.infraestructure.adapters.output.mapper;

import org.catolica.user.clean.architecture.domain.model.User;
import org.catolica.user.clean.architecture.infraestructure.adapters.output.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper()
public interface UserEntityMapper {

    UserEntityMapper INSTANCE = Mappers.getMapper(UserEntityMapper.class);
    UserEntity toUserEntity(User user);
    User toUser(UserEntity userEntity);
}
