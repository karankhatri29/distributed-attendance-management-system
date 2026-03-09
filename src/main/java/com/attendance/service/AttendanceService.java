package com.attendance.service;

import com.attendance.model.Attendance;
import com.attendance.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepo;

    public AttendanceService(AttendanceRepository attendanceRepo) {
        this.attendanceRepo = attendanceRepo;
    }

    // Save attendance record
    public Attendance recordAttendance(String userId, String kioskId) {
        Attendance a = new Attendance(userId, kioskId, Instant.now());
        return attendanceRepo.save(a);
    }

    // Get all records
    public List<Attendance> getAllRecords() {
        return attendanceRepo.findAll();
    }

    // Get by kiosk ID
    public List<Attendance> getByKiosk(String kioskId) {
        return attendanceRepo.findByKioskId(kioskId);
    }

    // Get by kiosk ID and time range
    public List<Attendance> getByKioskAndTimeRange(String kioskId, Instant from, Instant to) {
        return attendanceRepo.findByKioskIdAndTimestampBetween(kioskId, from, to);
    }
}