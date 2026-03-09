package com.attendance.controller;

import com.attendance.model.Attendance;
import com.attendance.service.AttendanceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AttendanceService attendanceService;

    public AdminController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping
    public String adminDashboard() {
        return "admin"; 
    }

    @GetMapping("/api/logs")
    @ResponseBody
    public ResponseEntity<List<Attendance>> fetchAttendance(
            @RequestParam String kioskId,
            @RequestParam String from,
            @RequestParam String to) {
        
        try {
            // JavaScript sends "YYYY-MM-DDTHH:mm"
            // We parse it using the system default zone (matching your DB's +05:30)
            ZoneId zoneId = ZoneId.systemDefault(); 
            
            Instant fromTs = LocalDateTime.parse(from).atZone(zoneId).toInstant();
            Instant toTs = LocalDateTime.parse(to).atZone(zoneId).toInstant();

            List<Attendance> records = attendanceService.getByKioskAndTimeRange(kioskId, fromTs, toTs);
            return ResponseEntity.ok(records);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}