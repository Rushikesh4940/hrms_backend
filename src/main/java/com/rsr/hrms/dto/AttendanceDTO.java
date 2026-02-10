package com.rsr.hrms.dto;

import com.rsr.hrms.model.Attendance.AttendanceStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record AttendanceDTO(
        Long id,
        Long employeeId,
        LocalDate date,
        LocalDateTime clockInTime,
        LocalDateTime clockOutTime,
        AttendanceStatus status) {
}
