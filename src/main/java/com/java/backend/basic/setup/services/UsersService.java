package com.java.backend.basic.setup.services;

import com.java.backend.basic.setup.dtos.UserDto;
import com.java.backend.basic.setup.models.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsersService {

    List<User> getAllUsersInfo();

    Optional<User> getUsersById(UUID id);

    User createUser(UserDto usersDto);

    User updateUser(UserDto usersDto, UUID id);

    void deleteUserById(UUID id);

}
