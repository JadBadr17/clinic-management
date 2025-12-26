package com.example.medical_clinic;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentForm {

    public GridPane displayForm(User user) {
        // Create the GridPane
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(20));
        gridPane.setVgap(10);
        gridPane.setHgap(10);

        // Labels and inputs
        Label lblPatientId = new Label("Patient ID:");
        ComboBox<String> comboPatientId = new ComboBox<>(); // ComboBox for patient IDs

        Label lblDoctorId = new Label("Doctor ID:");
        ComboBox<String> comboDoctorId = new ComboBox<>(); // ComboBox for doctor IDs

        Label lblDate = new Label("Appointment Date:");
        DatePicker datePicker = new DatePicker();

        Label lblTime = new Label("Appointment Time:");
        ComboBox<String> cbTime = new ComboBox<>();
        populateTimeOptions(cbTime); // Populate time options

        // Button to submit
        Button btnSubmit = new Button("Add Appointment");

        // Add components to GridPane
        gridPane.add(lblPatientId, 0, 0);
        gridPane.add(comboPatientId, 1, 0);

        gridPane.add(lblDoctorId, 0, 1);
        gridPane.add(comboDoctorId, 1, 1);

        gridPane.add(lblDate, 0, 2);
        gridPane.add(datePicker, 1, 2);

        gridPane.add(lblTime, 0, 3);
        gridPane.add(cbTime, 1, 3);

        gridPane.add(btnSubmit, 1, 4);


        if (user.getIsDoctor()) {
            populatePatientsForDoctor(comboPatientId, user);
            comboDoctorId.setDisable(true);
        } else {
            populatePatientsForDoctor(comboPatientId, user);
            populateDoctorComboBox(comboDoctorId);
        }


        // Handle button click
        btnSubmit.setOnAction(event -> {
            try {
                int patientId = Integer.parseInt(comboPatientId.getValue()); // Get selected patient ID
                LocalDate date = datePicker.getValue();
                LocalTime time = LocalTime.parse(cbTime.getValue());
                int doctorId;

                if (user.getIsDoctor()) {
                    doctorId = user.getId(); // Use current doctor's ID
                } else {
                    doctorId = Integer.parseInt(comboDoctorId.getValue()); // Use selected doctor ID
                }

                if (isTimeReserved(date, time)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "This time slot is already reserved!");
                    alert.showAndWait();
                } else {
                    insertAppointment(patientId, date, time, doctorId);
                    Alert alert = new Alert(Alert.AlertType.INFORMATION, "Appointment added successfully!");
                    alert.showAndWait();
                }
            } catch (NumberFormatException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid Patient ID format!");
                alert.showAndWait();
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage());
                alert.showAndWait();
            }
        });

        return gridPane;
    }

    private void populateTimeOptions(ComboBox<String> cbTime) {
        LocalTime startTime = LocalTime.of(10, 0); // Start at 10:00
        LocalTime endTime = LocalTime.of(19, 0);  // End at 19:00

        while (!startTime.isAfter(endTime)) {
            cbTime.getItems().add(startTime.toString()); // Add time option
            startTime = startTime.plusMinutes(30); // Increment by 30 minutes
        }

        cbTime.getSelectionModel().selectFirst(); // Select the first option by default
    }

    private boolean isTimeReserved(LocalDate date, LocalTime time) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Appointment WHERE appointment_date = ? AND appointment_time = ?";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(date));
            stmt.setTime(2, java.sql.Time.valueOf(time));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0; // If count > 0, time is reserved
                }
            }
        }
        return false;
    }

    private void populatePatientsForDoctor(ComboBox<String> comboPatientId, User user) {
        try (Connection connection = DBConnect.getConnection()) {
            String sql;
            if (user.getIsDoctor()) {
                // Query for doctors to fetch only their patients
                sql = "SELECT id FROM patients WHERE doctor_id = ?";
            } else {
                // Query for non-doctors to fetch all patients
                sql = "SELECT id FROM patients";
            }

            PreparedStatement statement = connection.prepareStatement(sql);
            if (user.getIsDoctor()) {
                statement.setInt(1, user.getId());
            }

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                comboPatientId.getItems().add(resultSet.getString("id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private void populateDoctorComboBox(ComboBox<String> comboDoctorId) {
        try (Connection connection = DBConnect.getConnection()) {
            String sql = "SELECT id FROM users WHERE isDoctor = 1";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                comboDoctorId.getItems().add(resultSet.getString("id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void insertAppointment(int patientId, LocalDate date, LocalTime time, int doctorId) throws SQLException {
        String sql = "INSERT INTO Appointment (patient_id, appointment_date, appointment_time, doctor_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, patientId);
            stmt.setDate(2, java.sql.Date.valueOf(date));
            stmt.setTime(3, java.sql.Time.valueOf(time));
            stmt.setInt(4, doctorId);

            stmt.executeUpdate();
        }
    }
}
