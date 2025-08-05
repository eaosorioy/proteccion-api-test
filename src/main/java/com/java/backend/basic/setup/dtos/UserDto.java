package com.java.backend.basic.setup.dtos;

import java.util.HashSet;
import java.util.Set;

import com.java.backend.basic.setup.models.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

    private String username;

    private String password;

    @Builder.Default
    private boolean deleted = false;

    @Builder.Default
    private Set<Role> roles = new HashSet<>();
}
