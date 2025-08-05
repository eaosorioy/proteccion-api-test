package com.java.backend.basic.setup.services.impl;

import com.java.backend.basic.setup.dtos.RoleDto;
import com.java.backend.basic.setup.models.Role;
import com.java.backend.basic.setup.repositories.RoleRepository;
import com.java.backend.basic.setup.services.RolesService;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RolesServiceImpl implements RolesService {
    private final RoleRepository roleRepository;

    @Override
    public List<Role> getAllRolesInfo() {
        return roleRepository.findAll();
    }

    @Override
    public Optional<Role> getRolesById(UUID id) {
        return roleRepository.findById(id);
    }

    @Override
    public Role createRole(RoleDto rolesDto) {
        return roleRepository.save(
            new Role()
                .builder()
                .name(rolesDto.getName())
                .build()
        );
    }

    @Override
    public Role updateRole(RoleDto rolesDto, UUID id) {
        return roleRepository.save(
            new Role()
                .builder()
                .id(id)
                .name(rolesDto.getName())
                .build()
        );
    }

    @Override
    public void deleteRoleById(UUID id) {
        roleRepository.deleteById(id);
    }
}
