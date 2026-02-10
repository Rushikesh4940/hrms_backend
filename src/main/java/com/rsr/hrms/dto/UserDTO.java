package com.rsr.hrms.dto;

import com.rsr.hrms.model.Role;

public record UserDTO(
        Long id,
        String username,
        Role role,
        Long employeeId) {
}
