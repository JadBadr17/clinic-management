package com.example.medical_clinic;

import java.time.LocalDate;

public class Patient {
    private int id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String phoneNumber;
    private String email;
    private String address;
    private String bloodType;        // New attribute for blood type
    private String gender;           // New attribute for gender
    private String allergies;        // New attribute for allergies
    private String medications;      // New attribute for medications
    private String conditions;       // New attribute for conditions
    private String immunizations;    // New attribute for immunization history
    private String emergencyContact; // New attribute for emergency contact
    private String visitReason;      // New attribute for reason for visit

    // Constructor to initialize the patient object with all attributes
    public Patient(int id, String firstName, String lastName, LocalDate dateOfBirth,
                   String phoneNumber, String email, String address, String bloodType,
                   String gender, String allergies, String medications, String conditions,
                   String immunizations, String emergencyContact, String visitReason) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.bloodType = bloodType;
        this.gender = gender;
        this.allergies = allergies;
        this.medications = medications;
        this.conditions = conditions;
        this.immunizations = immunizations;
        this.emergencyContact = emergencyContact;
        this.visitReason = visitReason;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getMedications() {
        return medications;
    }

    public void setMedications(String medications) {
        this.medications = medications;
    }

    public String getConditions() {
        return conditions;
    }

    public void setConditions(String conditions) {
        this.conditions = conditions;
    }

    public String getImmunizations() {
        return immunizations;
    }

    public void setImmunizations(String immunizations) {
        this.immunizations = immunizations;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public String getVisitReason() {
        return visitReason;
    }

    public void setVisitReason(String visitReason) {
        this.visitReason = visitReason;
    }

    // A method to display patient details (optional)
    @Override
    public String toString() {
        return "Patient ID: " + id + "\n" +
                "Name: " + firstName + " " + lastName + "\n" +
                "Date of Birth: " + dateOfBirth + "\n" +
                "Phone: " + phoneNumber + "\n" +
                "Email: " + email + "\n" +
                "Address: " + address + "\n" +
                "Blood Type: " + bloodType + "\n" +
                "Gender: " + gender + "\n" +
                "Allergies: " + allergies + "\n" +
                "Medications: " + medications + "\n" +
                "Conditions: " + conditions + "\n" +
                "Immunizations: " + immunizations + "\n" +
                "Emergency Contact: " + emergencyContact + "\n" +
                "Visit Reason: " + visitReason;
    }
}
