package com.example.medical_clinic;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class PatientForm {


    private int pId;
    private PatientList patientList;

    public PatientForm(PatientList patientList) {
        this.patientList = patientList;
    }

    public ScrollPane showPatientForm(User user) {

        GridPane gridPane = new GridPane();
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));

        Label firstNameLabel = new Label("First Name:");
        TextField firstNameField = new TextField();

        Label lastNameLabel = new Label("Last Name:");
        TextField lastNameField = new TextField();

        Label dobLabel = new Label("Date of Birth:");
        DatePicker dobPicker = new DatePicker();

        Label phoneLabel = new Label("Phone Number:");
        TextField phoneField = new TextField();

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();

        Label addressLabel = new Label("Address:");
        TextField addressField = new TextField();

// Medical related fields with checkboxes
        Label allergiesLabel = new Label("Allergies:");
        TextField allergiesField = new TextField();
        CheckBox allergiesCheckBox = new CheckBox();
        allergiesCheckBox.setSelected(false);
        allergiesField.setDisable(true);

        Label medicationsLabel = new Label("Current Medications:");
        TextField medicationsField = new TextField();
        CheckBox medicationsCheckBox = new CheckBox();
        medicationsCheckBox.setSelected(false);
        medicationsField.setDisable(true);

        Label conditionsLabel = new Label("Pre-existing Conditions:");
        TextArea conditionsArea = new TextArea();
        conditionsArea.setPrefHeight(60);
        CheckBox conditionsCheckBox = new CheckBox();
        conditionsCheckBox.setSelected(false);
        conditionsArea.setDisable(true);

        Label immunizationLabel = new Label("Immunization History:");
        TextField immunizationField = new TextField();
        CheckBox immunizationCheckBox = new CheckBox();
        immunizationCheckBox.setSelected(false);
        immunizationField.setDisable(true);

        Label emergencyContactLabel = new Label("Emergency Contact:");
        TextField emergencyContactField = new TextField();
        CheckBox emergencyContactCheckBox = new CheckBox();
        emergencyContactCheckBox.setSelected(false);
        emergencyContactField.setDisable(true);

        Label visitReasonLabel = new Label("Reason for Visit:");
        TextField visitReasonField = new TextField();
        CheckBox visitReasonCheckBox = new CheckBox();
        visitReasonCheckBox.setSelected(false);
        visitReasonField.setDisable(true);

        Label bloodTypeLabel = new Label("Blood Type:");
        ComboBox<String> bloodTypeComboBox = new ComboBox<>();
        bloodTypeComboBox.getItems().addAll(
                "A+", "A-",
                "B+", "B-",
                "AB+", "AB-",
                "O+", "O-"
        );

        Label genderLabel = new Label("Gender:");
        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton femaleRadioButton = new RadioButton("Female");
        femaleRadioButton.setToggleGroup(genderGroup);
        RadioButton maleRadioButton = new RadioButton("Male");
        maleRadioButton.setToggleGroup(genderGroup);

        Label doctorIdLabel = new Label("Doctor ID:");
        ComboBox<String> doctorIdComboBox = new ComboBox<>();

        HBox genderHBox = new HBox(10);
        genderHBox.getChildren().addAll(femaleRadioButton, maleRadioButton);

        gridPane.add(firstNameLabel, 0, 0);
        gridPane.add(firstNameField, 1, 0);

        gridPane.add(lastNameLabel, 0, 1);
        gridPane.add(lastNameField, 1, 1);

        gridPane.add(dobLabel, 0, 2);
        gridPane.add(dobPicker, 1, 2);

        gridPane.add(phoneLabel, 0, 3);
        gridPane.add(phoneField, 1, 3);

        gridPane.add(emailLabel, 0, 4);
        gridPane.add(emailField, 1, 4);

        gridPane.add(addressLabel, 0, 5);
        gridPane.add(addressField, 1, 5);

        gridPane.add(allergiesLabel, 0, 6);
        gridPane.add(allergiesField, 1, 6);
        gridPane.add(allergiesCheckBox, 2, 6);

        gridPane.add(medicationsLabel, 0, 7);
        gridPane.add(medicationsField, 1, 7);
        gridPane.add(medicationsCheckBox, 2, 7);

        gridPane.add(conditionsLabel, 0, 8);
        gridPane.add(conditionsArea, 1, 8);
        gridPane.add(conditionsCheckBox, 2, 8);

        gridPane.add(immunizationLabel, 0, 9);
        gridPane.add(immunizationField, 1, 9);
        gridPane.add(immunizationCheckBox, 2, 9);

        gridPane.add(emergencyContactLabel, 0, 10);
        gridPane.add(emergencyContactField, 1, 10);
        gridPane.add(emergencyContactCheckBox, 2, 10);

        gridPane.add(visitReasonLabel, 0, 11);
        gridPane.add(visitReasonField, 1, 11);
        gridPane.add(visitReasonCheckBox, 2, 11);

        gridPane.add(bloodTypeLabel, 0, 12);
        gridPane.add(bloodTypeComboBox, 1, 12);

        gridPane.add(genderLabel, 0, 13);
        gridPane.add(genderHBox, 1, 13);

        gridPane.add(doctorIdLabel, 0, 15);
        gridPane.add(doctorIdComboBox, 1, 15);

        Button submitButton = new Button("Submit");
        gridPane.add(submitButton, 1, 16);
        if (!user.getIsDoctor()) {
            populateDoctorComboBox(doctorIdComboBox);
        } else {
            doctorIdComboBox.setDisable(true);
        }

        allergiesCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            allergiesField.setDisable(!newValue);
            if (!newValue) allergiesField.clear();
        });
        medicationsCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            medicationsField.setDisable(!newValue);
            if (!newValue) medicationsField.clear();
        });
        conditionsCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            conditionsArea.setDisable(!newValue);
            if (!newValue) conditionsArea.clear();
        });
        immunizationCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            immunizationField.setDisable(!newValue);
            if (!newValue) immunizationField.clear();
        });
        emergencyContactCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            emergencyContactField.setDisable(!newValue);
            if (!newValue) emergencyContactField.clear();
        });
        visitReasonCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            visitReasonField.setDisable(!newValue);
            if (!newValue) visitReasonField.clear();
        });

        submitButton.setOnAction(e -> {
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            LocalDate dob = dobPicker.getValue();
            String phone = phoneField.getText();
            String email = emailField.getText();
            String address = addressField.getText();
            String bloodType = bloodTypeComboBox.getValue();
            String gender = genderGroup.getSelectedToggle() != null ?
                    ((RadioButton) genderGroup.getSelectedToggle()).getText() : null;

            String allergies = allergiesCheckBox.isSelected() ? allergiesField.getText() : null;
            String medications = medicationsCheckBox.isSelected() ? medicationsField.getText() : null;
            String conditions = conditionsCheckBox.isSelected() ? conditionsArea.getText() : null;
            String immunizations = immunizationCheckBox.isSelected() ? immunizationField.getText() : null;
            String emergencyContact = emergencyContactCheckBox.isSelected() ? emergencyContactField.getText() : null;
            String visitReason = visitReasonCheckBox.isSelected() ? visitReasonField.getText() : null;

            int doctorId = user.getIsDoctor() ? user.getId() :
                    (doctorIdComboBox.getValue() != null ? Integer.parseInt(doctorIdComboBox.getValue()) : 0);

            LocalDate visitDate = LocalDate.now(); // Replace with a dedicated DatePicker if needed
            LocalTime visitTime = LocalTime.now(); // Replace with a TimePicker or custom input if needed

            try (Connection connection = DBConnect.getConnection()) {
                String insertQuery = "INSERT INTO patients (first_name, last_name, dob, phone, email, address, blood_type, gender, allergies, medications, conditions, immunizations, emergency_contact, visit_reason, doctor_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement preparedStatement = connection.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS);
                preparedStatement.setString(1, firstName);
                preparedStatement.setString(2, lastName);
                preparedStatement.setDate(3, java.sql.Date.valueOf(dob));
                preparedStatement.setString(4, phone);
                preparedStatement.setString(5, email);
                preparedStatement.setString(6, address);
                preparedStatement.setString(7, bloodType);
                preparedStatement.setString(8, gender);
                preparedStatement.setString(9, allergies);
                preparedStatement.setString(10, medications);
                preparedStatement.setString(11, conditions);
                preparedStatement.setString(12, immunizations);
                preparedStatement.setString(13, emergencyContact);
                preparedStatement.setString(14, visitReason);
                preparedStatement.setInt(15, doctorId);

                int rowsInserted = preparedStatement.executeUpdate();
                if (rowsInserted > 0) {
                    ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                    if (generatedKeys.next()) {
                        int lastInsertedId = generatedKeys.getInt(1); // Patient ID

                        // Insert the visit using the lastInsertedId
                        insertVisit(lastInsertedId, visitDate, visitTime, doctorId);

                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Success");
                        alert.setContentText("Patient and visit added successfully!");
                        alert.showAndWait();
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Database Error");
                alert.setContentText("Failed to add patient or visit. Please try again.");
                alert.showAndWait();
            }

            // Clear all form fields
            firstNameField.clear();
            lastNameField.clear();
            dobPicker.setValue(null);
            phoneField.clear();
            emailField.clear();
            addressField.clear();
            bloodTypeComboBox.getSelectionModel().clearSelection();
            genderGroup.selectToggle(null);
            allergiesField.clear();
            medicationsField.clear();
            conditionsArea.clear();
            immunizationField.clear();
            emergencyContactField.clear();
            visitReasonField.clear();
            doctorIdComboBox.setValue(null);
        });

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(gridPane);

        return scrollPane;
    }

    private void insertVisit(int patientId, LocalDate date, LocalTime time, int drId) throws SQLException {
        String sql = "INSERT INTO visit (patient_id, visit_date, visit_time, doctor_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, patientId);
            stmt.setDate(2, java.sql.Date.valueOf(date));
            stmt.setTime(3, java.sql.Time.valueOf(time));
            stmt.setInt(4, drId);

            stmt.executeUpdate();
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
}
