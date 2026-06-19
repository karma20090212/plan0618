package com.example.attendance.controller;

import com.example.attendance.entity.LeaveRequest;
import com.example.attendance.service.LeaveRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leave-requests")
@RequiredArgsConstructor
@CrossOrigin
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;

    @GetMapping("/user/{userId}")
    public List<LeaveRequest> getByUserId(@PathVariable Long userId) {
        return leaveRequestService.getByUserId(userId);
    }

    @GetMapping("/pending")
    public List<LeaveRequest> getPending() {
        return leaveRequestService.getPending();
    }

    @PostMapping
    public ResponseEntity<LeaveRequest> create(@RequestBody LeaveRequest request) {
        return ResponseEntity.ok(leaveRequestService.create(request));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<LeaveRequest> approve(@PathVariable Long id) {
        return ResponseEntity.ok(leaveRequestService.approve(id));
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<LeaveRequest> reject(@PathVariable Long id) {
        return ResponseEntity.ok(leaveRequestService.reject(id));
    }
}