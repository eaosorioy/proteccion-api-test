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

import com.java.backend.basic.setup.dtos.RoleDto;
import com.java.backend.basic.setup.models.Role;
import com.java.backend.basic.setup.services.RolesService;

@Slf4j
@RestController
@RequestMapping("/v1/roles")
@RequiredArgsConstructor
public class RolesController {
    private final RolesService rolesService;

    @GetMapping
    @Operation(summary = "Get all Roles info")
    public ResponseEntity<List<Role>> getAllRolesInfo() {
        List<Role> roles = rolesService.getAllRolesInfo();
        return new ResponseEntity<>(roles, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a Role by ID")
    public ResponseEntity<Optional<Role>> getRolesById(
        @PathVariable UUID id
    ) {
        var rolesById = rolesService.getRolesById(id);
        return new ResponseEntity<>(rolesById, HttpStatus.OK);
    }

    @PostMapping("")
    @Operation(summary = "Create a new Role")
    public ResponseEntity<Role> createRole(
        @RequestBody RoleDto rolesDto
    ) {
        var createdRole = rolesService.createRole(rolesDto);
        return new ResponseEntity<>(createdRole, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing Role")
    public ResponseEntity<Role> updateRoles(
        @RequestBody RoleDto rolesDto,
        @PathVariable UUID id
    ) {
        var updatedRole = rolesService.updateRole(rolesDto, id);
        return new ResponseEntity<>(updatedRole, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a Role by ID")
    public ResponseEntity<Optional<Role>> deleteRoleById(
        @PathVariable UUID id
    ) {
        rolesService.deleteRoleById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
