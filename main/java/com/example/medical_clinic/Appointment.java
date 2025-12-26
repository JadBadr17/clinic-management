package com.example.medical_clinic;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private int appointmentId; // Optional if needed for database reference
    private int patientId;
    private int drId;
    private LocalDate date;
    private LocalTime time;

    // Constructor
    public Appointment(int appointmentId, int patientId, LocalDate date, LocalTime time, int drId) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.date = date;
        this.time = time;
        this.drId = drId;
    }

    // Overloaded Constructor (without appointmentId)
    public Appointment(int patientId, LocalDate date, LocalTime time,  int drId) {
        this.patientId = patientId;
        this.date = date;
        this.time = time;
        this.drId = drId;
    }

    // Getters and Setters

    public int getdrId() {
        return drId;
    }

    public void setdrId(int drId) {
        this.drId = drId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getPatientId() {
        return patientId;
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
        return "Appointment{" +
                "appointmentId=" + appointmentId +
                ", patientId=" + patientId +
                ", date=" + date +
                ", time=" + time +
                ", doctorId"+drId+
                '}';
    }
}
