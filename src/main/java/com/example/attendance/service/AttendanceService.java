package com.example.attendance.service;

import com.example.attendance.entity.AttendanceRecord;
import com.example.attendance.repository.AttendanceRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRecordRepository attendanceRecordRepository;

    public List<AttendanceRecord> getByUserId(Long userId) {
        return attendanceRecordRepository.findByUserId(userId);
    }

    public List<AttendanceRecord> getByUserIdAndMonth(Long userId, int year, int month) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
        return attendanceRecordRepository.findByUserIdAndWorkDateBetween(userId, start, end);
    }

    public AttendanceRecord clockIn(Long userId) {
        AttendanceRecord record = new AttendanceRecord();
        record.setUser(new com.example.attendance.entity.User());
        record.getUser().setId(userId);
        record.setWorkDate(LocalDate.now());
        record.setClockIn(java.time.LocalTime.now());
        record.setStatus(AttendanceRecord.AttendanceStatus.PRESENT);
        return attendanceRecordRepository.save(record);
    }

    public AttendanceRecord clockOut(Long recordId) {
        AttendanceRecord record = attendanceRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Record not found: " + recordId));
        record.setClockOut(java.time.LocalTime.now());
        return attendanceRecordRepository.save(record);
    }
}