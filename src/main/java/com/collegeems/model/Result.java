package com.collegeems.model;

import java.time.LocalDateTime;

public class Result {
    private int resultId;
    private int eventId;
    private int studentId;
    private int position;
    private int points;
    private boolean certificateIssued;
    private LocalDateTime resultDate;
    private String remarks;

    public Result() {}

    public Result(int eventId, int studentId, int position, int points) {
        this.eventId = eventId;
        this.studentId = studentId;
        this.position = position;
        this.points = points;
        this.certificateIssued = false;
        this.resultDate = LocalDateTime.now();
    }

    // Getters and Setters
    public int getResultId() { return resultId; }
    public void setResultId(int resultId) { this.resultId = resultId; }

    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }

    public boolean isCertificateIssued() { return certificateIssued; }
    public void setCertificateIssued(boolean certificateIssued) { this.certificateIssued = certificateIssued; }

    public LocalDateTime getResultDate() { return resultDate; }
    public void setResultDate(LocalDateTime resultDate) { this.resultDate = resultDate; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
