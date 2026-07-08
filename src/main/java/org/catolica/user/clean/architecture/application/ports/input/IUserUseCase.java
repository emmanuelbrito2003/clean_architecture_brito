package org.catolica.user.clean.architecture.application.ports.input;

import org.catolica.user.clean.architecture.domain.model.User;

import java.util.List;

public interface IUserUseCase {

    User create (User user);

    List<User> filterByLastName(String lastName);
}
