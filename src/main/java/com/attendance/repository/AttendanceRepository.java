package com.attendance.repository;

import com.attendance.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByUserId(String userId);
    List<Attendance> findByKioskId(String kioskId);
    List<Attendance> findByKioskIdAndTimestampBetween(String kioskId, Instant from, Instant to);
}