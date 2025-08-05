package com.java.backend.basic.setup.services.impl;

import com.java.backend.basic.setup.dtos.UserDto;
import com.java.backend.basic.setup.models.User;
import com.java.backend.basic.setup.repositories.UserRepository;
import com.java.backend.basic.setup.services.UsersService;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService {
    private final UserRepository userRepository;

    @Override
    public List<User> getAllUsersInfo() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUsersById(UUID id) {
        return userRepository.findById(id);
    }

    @Override
    public User createUser(UserDto usersDto) {
        return userRepository.save(
            new User()
                .builder()
                .username(usersDto.getUsername())
                .password(usersDto.getPassword())
                .deleted(usersDto.isDeleted())
                .roles(usersDto.getRoles())
                .build()
        );
    }

    @Override
    public User updateUser(UserDto usersDto, UUID id) {
        return userRepository.save(
            new User()
                .builder()
                .id(id)
                .username(usersDto.getUsername())
                .password(usersDto.getPassword())
                .deleted(usersDto.isDeleted())
                .roles(usersDto.getRoles())
                .build()
        );
    }

    @Override
    public void deleteUserById(UUID id) {
        userRepository.deleteById(id);
    }
}
