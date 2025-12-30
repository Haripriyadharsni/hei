package com.collegeems.model;

import java.time.LocalDateTime;

public class Registration {
    private int registrationId;
    private int eventId;
    private int studentId;
    private LocalDateTime registrationDate;
    private String status;
    private String paymentStatus;
    private boolean isAttended;

    public Registration() {}

    public Registration(int eventId, int studentId) {
        this.eventId = eventId;
        this.studentId = studentId;
        this.registrationDate = LocalDateTime.now();
        this.status = "registered";
        this.paymentStatus = "pending";
        this.isAttended = false;
    }

    // Getters and Setters
    public int getRegistrationId() { return registrationId; }
    public void setRegistrationId(int registrationId) { this.registrationId = registrationId; }

    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public boolean isAttended() { return isAttended; }
    public void setAttended(boolean attended) { isAttended = attended; }
}
