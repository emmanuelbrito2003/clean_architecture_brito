package org.catolica.user.clean.architecture.domain.service;
import org.catolica.user.clean.architecture.domain.model.User;
import java.util.List;

public class UserService {
    public static List<User> filterByLastName(List<User> users, String lastName){
        return users.stream().
                filter(user -> user.getLastName().equalsIgnoreCase(lastName))
                .toList();
    }
}
