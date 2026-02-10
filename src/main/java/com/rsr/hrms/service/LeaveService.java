package com.rsr.hrms.service;

import com.rsr.hrms.dto.LeaveRequestDTO;
import com.rsr.hrms.model.LeaveRequest;
import com.rsr.hrms.model.LeaveRequest.LeaveStatus;
import com.rsr.hrms.repository.LeaveRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaveService {

    private final LeaveRepository leaveRepository;

    @Transactional
    public LeaveRequestDTO applyLeave(LeaveRequestDTO dto) {
        LeaveRequest request = new LeaveRequest();
        request.setEmployeeId(dto.employeeId());
        request.setStartDate(dto.startDate());
        request.setEndDate(dto.endDate());
        request.setLeaveType(dto.leaveType());
        request.setReason(dto.reason());
        request.setStatus(LeaveStatus.PENDING);
        // Approver logic can be enhanced to fetch manager automatically
        request.setApproverId(dto.approverId());

        return mapToDTO(leaveRepository.save(request));
    }

    @Transactional
    public LeaveRequestDTO approveLeave(Long id, Long approverId) {
        LeaveRequest request = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));

        // Add check if approverId matches request.approverId if needed
        request.setStatus(LeaveStatus.APPROVED);
        return mapToDTO(leaveRepository.save(request));
    }

    @Transactional
    public LeaveRequestDTO rejectLeave(Long id, Long approverId) {
        LeaveRequest request = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));

        request.setStatus(LeaveStatus.REJECTED);
        return mapToDTO(leaveRepository.save(request));
    }

    @Transactional(readOnly = true)
    public List<LeaveRequestDTO> getEmployeeLeaves(Long employeeId) {
        return leaveRepository.findByEmployeeId(employeeId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<LeaveRequestDTO> getPendingLeavesForSignoff(Long approverId) {
        return leaveRepository.findByApproverIdAndStatus(approverId, LeaveStatus.PENDING).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private LeaveRequestDTO mapToDTO(LeaveRequest request) {
        return new LeaveRequestDTO(
                request.getId(),
                request.getEmployeeId(),
                request.getStartDate(),
                request.getEndDate(),
                request.getLeaveType(),
                request.getReason(),
                request.getStatus(),
                request.getApproverId());
    }
}
