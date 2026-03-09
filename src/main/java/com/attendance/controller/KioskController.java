package com.attendance.controller;

import com.attendance.model.Attendance;
import com.attendance.service.AttendanceService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@Controller
@RequestMapping("/kiosk")
public class KioskController {

    private final AttendanceService attendanceService;

    public KioskController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    // Serve kiosk.html
    @GetMapping
    public String kioskPage() {
        return "kiosk";
    }

    // Submit attendance from kiosk
    @PostMapping("/submit")
    @ResponseBody
    public String submitAttendance(@RequestParam String userId,
                                   @RequestParam String kioskId) {
        if (userId == null || userId.isBlank() || kioskId == null || kioskId.isBlank()) {
            return "FAILED: userId and kioskId are required";
        }
        try {
            attendanceService.recordAttendance(userId, kioskId);
            return "SUCCESS";
        } catch (Exception e) {
            return "FAILED: " + e.getMessage();
        }
    }

    // Fetch records by kiosk
    @GetMapping("/records/{kioskId}")
    @ResponseBody
    public List<Attendance> getKioskRecords(@PathVariable String kioskId) {
        return attendanceService.getByKiosk(kioskId);
    }

    // Fetch by kiosk and time range
    @GetMapping("/records/{kioskId}/range")
    @ResponseBody
    public List<Attendance> getRecordsByRange(@PathVariable String kioskId,
                                              @RequestParam Instant from,
                                              @RequestParam Instant to) {
        return attendanceService.getByKioskAndTimeRange(kioskId, from, to);
    }
}