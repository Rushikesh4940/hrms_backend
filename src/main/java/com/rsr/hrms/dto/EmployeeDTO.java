package com.rsr.hrms.dto;

import java.time.LocalDate;

public record EmployeeDTO(
        Long id,
        String employeeCode,
        String firstName,
        String lastName,
        String email,
        String phone,
        String department,
        String designation,
        LocalDate joiningDate,
        Long managerId,
        Long userId) {
}
