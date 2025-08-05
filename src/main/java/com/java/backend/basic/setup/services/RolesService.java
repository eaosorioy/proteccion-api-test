package com.java.backend.basic.setup.services;

import com.java.backend.basic.setup.dtos.RoleDto;
import com.java.backend.basic.setup.models.Role;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RolesService {

    List<Role> getAllRolesInfo();

    Optional<Role> getRolesById(UUID id);

    Role createRole(RoleDto rolesDto);

    Role updateRole(RoleDto rolesDto, UUID id);

    void deleteRoleById(UUID id);

}
