package com.rsr.hrms.service;

import com.rsr.hrms.dto.PayrollDTO;
import com.rsr.hrms.model.Payroll;
import com.rsr.hrms.model.Payroll.PaymentStatus;
import com.rsr.hrms.repository.PayrollRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PayrollService {

    private final PayrollRepository payrollRepository;

    @Transactional
    public PayrollDTO generatePayroll(PayrollDTO dto) {
        if (payrollRepository.findByEmployeeIdAndMonthAndYear(dto.employeeId(), dto.month(), dto.year()).isPresent()) {
            throw new RuntimeException("Payroll already generated for this month");
        }

        Payroll payroll = new Payroll();
        payroll.setEmployeeId(dto.employeeId());
        payroll.setMonth(dto.month());
        payroll.setYear(dto.year());
        payroll.setBasicSalary(dto.basicSalary());
        payroll.setAllowances(dto.allowances());
        payroll.setDeductions(dto.deductions());

        // Calculate Net Salary
        BigDecimal net = dto.basicSalary().add(dto.allowances()).subtract(dto.deductions());
        payroll.setNetSalary(net);

        payroll.setStatus(PaymentStatus.PENDING);

        return mapToDTO(payrollRepository.save(payroll));
    }

    @Transactional(readOnly = true)
    public List<PayrollDTO> getEmployeePayrollHistory(Long employeeId) {
        return payrollRepository.findByEmployeeId(employeeId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private PayrollDTO mapToDTO(Payroll payroll) {
        return new PayrollDTO(
                payroll.getId(),
                payroll.getEmployeeId(),
                payroll.getMonth(),
                payroll.getYear(),
                payroll.getBasicSalary(),
                payroll.getAllowances(),
                payroll.getDeductions(),
                payroll.getNetSalary(),
                payroll.getStatus());
    }
}
