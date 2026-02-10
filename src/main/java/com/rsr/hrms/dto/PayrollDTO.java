package com.rsr.hrms.dto;

import com.rsr.hrms.model.Payroll.PaymentStatus;
import java.math.BigDecimal;

public record PayrollDTO(
        Long id,
        Long employeeId,
        String month,
        int year,
        BigDecimal basicSalary,
        BigDecimal allowances,
        BigDecimal deductions,
        BigDecimal netSalary,
        PaymentStatus status) {
}
