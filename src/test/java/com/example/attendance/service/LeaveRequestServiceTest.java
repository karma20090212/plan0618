package com.example.attendance.service;

import com.example.attendance.entity.LeaveRequest;
import com.example.attendance.repository.LeaveRequestRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LeaveRequestServiceTest {

    @Mock
    private LeaveRequestRepository leaveRequestRepository;

    @InjectMocks
    private LeaveRequestService leaveRequestService;

    @Test
    void getPending_shouldReturnOnlyPendingRequests() {
        LeaveRequest r1 = new LeaveRequest();
        r1.setStatus(LeaveRequest.ApprovalStatus.PENDING);

        when(leaveRequestRepository.findByStatus(LeaveRequest.ApprovalStatus.PENDING))
                .thenReturn(Arrays.asList(r1));

        List<LeaveRequest> result = leaveRequestService.getPending();

        assertEquals(1, result.size());
        assertEquals(LeaveRequest.ApprovalStatus.PENDING, result.get(0).getStatus());
    }

    @Test
    void approve_shouldChangeStatusToApproved() {
        LeaveRequest request = new LeaveRequest();
        request.setId(1L);
        request.setStatus(LeaveRequest.ApprovalStatus.PENDING);

        when(leaveRequestRepository.findById(1L)).thenReturn(Optional.of(request));
        when(leaveRequestRepository.save(request)).thenReturn(request);

        LeaveRequest result = leaveRequestService.approve(1L);

        assertEquals(LeaveRequest.ApprovalStatus.APPROVED, result.getStatus());
    }

    @Test
    void reject_shouldChangeStatusToRejected() {
        LeaveRequest request = new LeaveRequest();
        request.setId(1L);
        request.setStatus(LeaveRequest.ApprovalStatus.PENDING);

        when(leaveRequestRepository.findById(1L)).thenReturn(Optional.of(request));
        when(leaveRequestRepository.save(request)).thenReturn(request);

        LeaveRequest result = leaveRequestService.reject(1L);

        assertEquals(LeaveRequest.ApprovalStatus.REJECTED, result.getStatus());
    }

    @Test
    void approve_shouldThrowException_whenNotFound() {
        when(leaveRequestRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> leaveRequestService.approve(99L));
    }
}