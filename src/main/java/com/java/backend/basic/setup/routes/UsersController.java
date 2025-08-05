package com.java.backend.basic.setup.routes;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.backend.basic.setup.dtos.UserDto;
import com.java.backend.basic.setup.models.User;
import com.java.backend.basic.setup.services.UsersService;

@Slf4j
@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UsersController {
    private final UsersService usersService;

    @GetMapping
    @Operation(summary = "Get all Users info")
    public ResponseEntity<List<User>> getAllUsersInfo() {
        List<User> users = usersService.getAllUsersInfo();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a User by ID")
    public ResponseEntity<Optional<User>> getUsersById(
        @PathVariable UUID id
    ) {
        var usersById = usersService.getUsersById(id);
        return new ResponseEntity<>(usersById, HttpStatus.OK);
    }

    @PostMapping("")
    @Operation(summary = "Create a new User")
    public ResponseEntity<User> createUser(
        @RequestBody UserDto usersDto
    ) {
        var createdUser = usersService.createUser(usersDto);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing User")
    public ResponseEntity<User> updateUsers(
        @RequestBody UserDto usersDto,
        @PathVariable UUID id
    ) {
        var updatedUser = usersService.updateUser(usersDto, id);
        return new ResponseEntity<>(updatedUser, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a User by ID")
    public ResponseEntity<Optional<User>> deleteUserById(
        @PathVariable UUID id
    ) {
        usersService.deleteUserById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
