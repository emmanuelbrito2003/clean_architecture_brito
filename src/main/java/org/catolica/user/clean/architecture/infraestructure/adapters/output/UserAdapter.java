package org.catolica.user.clean.architecture.infraestructure.adapters.output;

import org.catolica.user.clean.architecture.application.ports.output.UserPort;
import org.catolica.user.clean.architecture.domain.model.User;
import org.catolica.user.clean.architecture.infraestructure.adapters.output.mapper.UserEntityMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserAdapter implements UserPort {


    private final UserEntityRepository repository;

    //aqui se crea un constructor
    public UserAdapter(UserEntityRepository repository) {
        this.repository = repository;
    }

    @Override
    public User create(User user) {

        UserEntity userEntity = repository.save(
                UserEntityMapper.INSTANCE.toUserEntity(user));
        return UserEntityMapper.INSTANCE.toUser(userEntity);
    }

    @Override
    public List<User> findAll() {
        List<UserEntity> userEntities = repository.findAll();
        return userEntities.stream().map(UserEntityMapper.INSTANCE::toUser).toList();

    }
}
