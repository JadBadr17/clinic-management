package com.example.medical_clinic;

import java.time.LocalDate;
import java.time.LocalTime;

public class Visits {
    private int visitId;
    private int patientId;
    private int drId;
    private LocalDate date;
    private LocalTime time;

    // Constructor
    public Visits(int visitId, int patientId, LocalDate date, LocalTime time, int drId) {
        this.visitId = visitId;
        this.patientId = patientId;
        this.date = date;
        this.time = time;
        this.drId=drId;
    }

    // Getters and Setters
    public int getVisitId() {
        return visitId;
    }

    public void setVisitId(int visitId) {
        this.visitId = visitId;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getdrId() {
        return drId;
    }

    public void setdrId(int drId) {
        this.drId = drId;
    }


    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "Visit{" +
                "visitId=" + visitId +
                ", patientId=" + patientId +
                ", date=" + date +
                ", time=" + time +
                ", doctorId"+drId+
                '}';
    }
}
