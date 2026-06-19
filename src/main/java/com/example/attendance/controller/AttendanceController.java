package com.example.attendance.controller;

import com.example.attendance.entity.AttendanceRecord;
import com.example.attendance.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
@CrossOrigin
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/user/{userId}")
    public List<AttendanceRecord> getByUserId(@PathVariable Long userId) {
        return attendanceService.getByUserId(userId);
    }

    @GetMapping("/user/{userId}/month")
    public List<AttendanceRecord> getByMonth(
            @PathVariable Long userId,
            @RequestParam int year,
            @RequestParam int month) {
        return attendanceService.getByUserIdAndMonth(userId, year, month);
    }

    @PostMapping("/clock-in/{userId}")
    public ResponseEntity<AttendanceRecord> clockIn(@PathVariable Long userId) {
        return ResponseEntity.ok(attendanceService.clockIn(userId));
    }

    @PutMapping("/clock-out/{recordId}")
    public ResponseEntity<AttendanceRecord> clockOut(@PathVariable Long recordId) {
        return ResponseEntity.ok(attendanceService.clockOut(recordId));
    }
}