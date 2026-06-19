package com.example.attendance.repository;

import com.example.attendance.entity.OvertimeRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OvertimeRequestRepository extends JpaRepository<OvertimeRequest, Long> {
    List<OvertimeRequest> findByUserId(Long userId);
    List<OvertimeRequest> findByStatus(OvertimeRequest.ApprovalStatus status);
}