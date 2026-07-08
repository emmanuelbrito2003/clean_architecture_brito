package org.catolica.user.clean.architecture.application.ports.output;

import org.catolica.user.clean.architecture.domain.model.User;

public interface UserPort {
    //aqui no se pone userEntity, y rompemos la logica de la arquitectura limpia


    User create(User user);
}
