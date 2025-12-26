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

public class VisitForm {

    public GridPane displayForm(User user) {
        // Create the GridPane
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(20));
        gridPane.setVgap(10);
        gridPane.setHgap(10);

        // Labels and inputs
        Label lblPatientId = new Label("Patient ID:");
        ComboBox<String> comboPatientId = new ComboBox<>();

        Label lblDoctorId = new Label("Doctor ID:");
        ComboBox<String> comboDoctorId = new ComboBox<>();

        Label lblAppointmentId = new Label("Appointment ID:");
        ComboBox<String> comboAppointmentId = new ComboBox<>();
        populateAppointmentIdComboBox(comboAppointmentId, user); // Populate the ComboBox with appointment IDs

        Button btnSubmit = new Button("Add Visit");

        // Add components to GridPane
        gridPane.add(lblPatientId, 0, 0);
        gridPane.add(comboPatientId, 1, 0);

        gridPane.add(lblDoctorId, 0, 1);
        gridPane.add(comboDoctorId, 1, 1);

        gridPane.add(lblAppointmentId, 0, 2);
        gridPane.add(comboAppointmentId, 1, 2);

        gridPane.add(btnSubmit, 1, 3);

        // Populate patients or doctors based on user role
        if (user.getIsDoctor()) {
            populatePatientsForDoctor(comboPatientId, user);
            comboDoctorId.setDisable(true); // Disable doctor ComboBox for doctors
        } else {
            populatePatientsForDoctor(comboPatientId, user);
            populateDoctorComboBox(comboDoctorId);
        }

        // Handle button click
        btnSubmit.setOnAction(event -> {
            try {
                int patientId = Integer.parseInt(comboPatientId.getValue());
                int doctorId;

                if (user.getIsDoctor()) {
                    doctorId = user.getId();
                } else {
                    doctorId = Integer.parseInt(comboDoctorId.getValue());
                }

                LocalDate visitDate = LocalDate.now();
                LocalTime visitTime = LocalTime.now();

                // Get the selected appointment ID or set to null if not selected
                String selectedAppointmentId = comboAppointmentId.getValue();
                Integer appointmentId = (selectedAppointmentId == null || selectedAppointmentId.trim().isEmpty())
                        ? null
                        : Integer.parseInt(selectedAppointmentId);

                insertVisit(patientId, visitDate, visitTime, doctorId, appointmentId);

                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Visit added successfully!");
                alert.showAndWait();

                // Clear form fields
                comboPatientId.setValue(null);
                if (!user.getIsDoctor()) {
                    comboDoctorId.setValue(null);
                }
                comboAppointmentId.setValue(null);

            } catch (NumberFormatException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid input format!");
                alert.showAndWait();
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage());
                alert.showAndWait();
            }
        });

        return gridPane;
    }

    private void populateAppointmentIdComboBox(ComboBox<String> comboAppointmentId, User user) {
        try (Connection connection = DBConnect.getConnection()) {
            // Define the base query
            String sql = "SELECT appointment_id FROM appointment WHERE appointment_date >= CURDATE()";

            // Append conditionally to filter by doctor_id only if the user is a doctor
            if (user.getIsDoctor()) {
                sql += " AND doctor_id = ?";
            }

            PreparedStatement statement = connection.prepareStatement(sql);

            if (user.getIsDoctor()) {
                // Set doctor_id parameter if the user is a doctor
                statement.setInt(1, user.getId());
            }

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                comboAppointmentId.getItems().add(resultSet.getString("appointment_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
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

    private void insertVisit(int patientId, LocalDate date, LocalTime time, int doctorId, Integer appointmentId) throws SQLException {
        String sql = "INSERT INTO visit (patient_id, visit_date, visit_time, doctor_id, appointment_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, patientId);
            stmt.setDate(2, java.sql.Date.valueOf(date));
            stmt.setTime(3, java.sql.Time.valueOf(time));
            stmt.setInt(4, doctorId);

            if (appointmentId == null) {
                stmt.setNull(5, java.sql.Types.INTEGER);
            } else {
                stmt.setInt(5, appointmentId);
            }

            stmt.executeUpdate();
        }
    }
}
