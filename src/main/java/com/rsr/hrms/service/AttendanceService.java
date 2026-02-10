package com.rsr.hrms.service;

import com.rsr.hrms.dto.AttendanceDTO;
import com.rsr.hrms.model.Attendance;
import com.rsr.hrms.model.Attendance.AttendanceStatus;
import com.rsr.hrms.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    @Transactional
    public AttendanceDTO clockIn(Long employeeId) {
        LocalDate today = LocalDate.now();
        if (attendanceRepository.findByEmployeeIdAndDate(employeeId, today).isPresent()) {
            throw new RuntimeException("Already clocked in for today");
        }

        Attendance attendance = new Attendance();
        attendance.setEmployeeId(employeeId);
        attendance.setDate(today);
        attendance.setClockInTime(LocalDateTime.now());
        attendance.setStatus(AttendanceStatus.PRESENT);

        return mapToDTO(attendanceRepository.save(attendance));
    }

    @Transactional
    public AttendanceDTO clockOut(Long employeeId) {
        LocalDate today = LocalDate.now();
        Attendance attendance = attendanceRepository.findByEmployeeIdAndDate(employeeId, today)
                .orElseThrow(() -> new RuntimeException("No attendance record found for today"));

        attendance.setClockOutTime(LocalDateTime.now());
        return mapToDTO(attendanceRepository.save(attendance));
    }

    @Transactional(readOnly = true)
    public List<AttendanceDTO> getEmployeeAttendance(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private AttendanceDTO mapToDTO(Attendance attendance) {
        return new AttendanceDTO(
                attendance.getId(),
                attendance.getEmployeeId(),
                attendance.getDate(),
                attendance.getClockInTime(),
                attendance.getClockOutTime(),
                attendance.getStatus());
    }
}
