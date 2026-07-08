package org.catolica.user.clean.architecture.infraestructure.adapters.input;

import org.catolica.user.clean.architecture.application.ports.input.IUserUseCase;
import org.catolica.user.clean.architecture.infraestructure.adapters.input.dto.UserRequest;
import org.catolica.user.clean.architecture.infraestructure.adapters.input.dto.UserResponse;
import org.catolica.user.clean.architecture.domain.model.User;
import org.catolica.user.clean.architecture.infraestructure.adapters.input.mapper.UserRequestMapper;
import org.catolica.user.clean.architecture.infraestructure.adapters.input.mapper.UserResponseMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/v1/users")
public class UserController {

    private final IUserUseCase userUseCase;

    public UserController(IUserUseCase userUseCase) {
        this.userUseCase = userUseCase;
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody UserRequest request){
        User user = userUseCase.create(UserRequestMapper.INSTANCE.toUser(request));
        return new ResponseEntity<>(UserResponseMapper.INSTANCE.toUserResponse(user), HttpStatus.CREATED);

    }

}
