package com.rsr.hrms.dto;

import com.rsr.hrms.model.LeaveRequest.LeaveStatus;
import com.rsr.hrms.model.LeaveType;
import java.time.LocalDate;

public record LeaveRequestDTO(
                Long id,
                Long employeeId,
                LocalDate startDate,
                LocalDate endDate,
                LeaveType leaveType,
                String reason,
                LeaveStatus status,
                Long approverId) {
}
