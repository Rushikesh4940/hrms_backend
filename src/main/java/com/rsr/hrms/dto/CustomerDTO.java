package com.rsr.hrms.dto;

public record CustomerDTO(
        Long id,
        String name,
        String title,
        String company,
        String email,
        String phone,
        String address) {
}
