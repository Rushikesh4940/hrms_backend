package com.rsr.hrms.controller;

import com.rsr.hrms.dto.PayrollDTO;
import com.rsr.hrms.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PayrollController {

    private final PayrollService payrollService;

    @PostMapping("/generate")
    public ResponseEntity<PayrollDTO> generatePayroll(@RequestBody PayrollDTO dto) {
        return ResponseEntity.ok(payrollService.generatePayroll(dto));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<PayrollDTO>> getEmployeePayroll(@PathVariable Long employeeId) {
        return ResponseEntity.ok(payrollService.getEmployeePayrollHistory(employeeId));
    }
}
