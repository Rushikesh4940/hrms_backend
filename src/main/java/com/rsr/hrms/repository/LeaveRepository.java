package com.rsr.hrms.repository;

import com.rsr.hrms.model.LeaveRequest;
import com.rsr.hrms.model.LeaveRequest.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByEmployeeId(Long employeeId);

    List<LeaveRequest> findByStatus(LeaveStatus status);

    List<LeaveRequest> findByApproverIdAndStatus(Long approverId, LeaveStatus status);
}
