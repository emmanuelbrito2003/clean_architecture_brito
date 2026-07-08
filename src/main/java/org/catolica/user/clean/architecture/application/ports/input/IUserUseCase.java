package org.catolica.user.clean.architecture.application.ports.input;

import org.catolica.user.clean.architecture.domain.model.User;

public interface IUserUseCase {

    User create (User user);
}
