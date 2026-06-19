package com.example.attendance.service;

import com.example.attendance.entity.LeaveRequest;
import com.example.attendance.repository.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;

    public List<LeaveRequest> getByUserId(Long userId) {
        return leaveRequestRepository.findByUserId(userId);
    }

    public List<LeaveRequest> getPending() {
        return leaveRequestRepository.findByStatus(LeaveRequest.ApprovalStatus.PENDING);
    }

    public LeaveRequest create(LeaveRequest request) {
        return leaveRequestRepository.save(request);
    }

    public LeaveRequest approve(Long id) {
        LeaveRequest request = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found: " + id));
        request.setStatus(LeaveRequest.ApprovalStatus.APPROVED);
        return leaveRequestRepository.save(request);
    }

    public LeaveRequest reject(Long id) {
        LeaveRequest request = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found: " + id));
        request.setStatus(LeaveRequest.ApprovalStatus.REJECTED);
        return leaveRequestRepository.save(request);
    }
}