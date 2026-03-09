package com.attendance.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "attendance_logs")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;
    private String kioskId;
    private Instant timestamp;

    public Attendance() {}

    public Attendance(String userId, String kioskId, Instant timestamp) {
        this.userId = userId;
        this.kioskId = kioskId;
        this.timestamp = timestamp;
    }

    // getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getKioskId() {
        return kioskId;
    }

    public void setKioskId(String kioskId) {
        this.kioskId = kioskId;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}