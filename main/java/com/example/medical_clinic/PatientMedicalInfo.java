package com.example.medical_clinic;

import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.RowConstraints;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientMedicalInfo {

    private ComboBox<String> patientIdComboBox;  // ComboBox to display patient IDs

    public PatientMedicalInfo() {
        // Initialize the ComboBox for patient ID
        patientIdComboBox = new ComboBox<>();
        patientIdComboBox.setPromptText("Select Patient ID");
    }

    public GridPane getPatientMedicalInfo(User user) {
        GridPane gridPane = new GridPane();
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));

        // Define column and row constraints
        ColumnConstraints col1 = new ColumnConstraints();
        ColumnConstraints col2 = new ColumnConstraints();
        gridPane.getColumnConstraints().addAll(col1, col2);

        RowConstraints row1 = new RowConstraints();
        row1.setMinHeight(30);
        RowConstraints row2 = new RowConstraints();
        row2.setMinHeight(30);
        // More rows can be added if needed
        gridPane.getRowConstraints().addAll(row1, row2);

        // Create the labels for the medical information
        Label bloodTypeLabel = new Label("Blood Type:");
        Label genderLabel = new Label("Gender:");
        Label allergiesLabel = new Label("Allergies:");
        Label medicationsLabel = new Label("Medications:");
        Label conditionsLabel = new Label("Conditions:");
        Label immunizationsLabel = new Label("Immunizations:");
        Label emergencyContactLabel = new Label("Emergency Contact:");
        Label visitReasonLabel = new Label("Visit Reason:");

        Label bloodTypeValue = new Label();
        Label genderValue = new Label();
        Label allergiesValue = new Label();
        Label medicationsValue = new Label();
        Label conditionsValue = new Label();
        Label immunizationsValue = new Label();
        Label emergencyContactValue = new Label();
        Label visitReasonValue = new Label();
        Label vaccinations = new Label();

        // Add the ComboBox to the grid
        gridPane.add(new Label("Patient ID:"), 0, 0);
        gridPane.add(patientIdComboBox, 1, 0);

        Button fetchButton = new Button("Fetch Medical Info");
        fetchButton.setOnAction(e -> fetchMedicalInfo(user, bloodTypeValue, genderValue, allergiesValue, medicationsValue,
                conditionsValue, immunizationsValue, emergencyContactValue, visitReasonValue, vaccinations));

        gridPane.add(fetchButton, 0, 1);

        // Add the medical info labels to the grid
        gridPane.add(bloodTypeLabel, 0, 2);
        gridPane.add(bloodTypeValue, 1, 2);

        gridPane.add(genderLabel, 0, 3);
        gridPane.add(genderValue, 1, 3);

        gridPane.add(allergiesLabel, 0, 4);
        gridPane.add(allergiesValue, 1, 4);

        gridPane.add(medicationsLabel, 0, 5);
        gridPane.add(medicationsValue, 1, 5);

        gridPane.add(conditionsLabel, 0, 6);
        gridPane.add(conditionsValue, 1, 6);

        gridPane.add(immunizationsLabel, 0, 7);
        gridPane.add(immunizationsValue, 1, 7);

        gridPane.add(emergencyContactLabel, 0, 8);
        gridPane.add(emergencyContactValue, 1, 8);

        gridPane.add(visitReasonLabel, 0, 9);
        gridPane.add(visitReasonValue, 1, 9);

        gridPane.add(vaccinations, 0, 10);

        // Populate the ComboBox with patient IDs for the doctor
        populatePatientIds(patientIdComboBox, user);

        return gridPane;
    }

    private void populatePatientIds(ComboBox<String> comboPatientId, User user) {
        try (Connection connection = DBConnect.getConnection()) {
            String sql;

            // Check if the user is a doctor
            if (user.getIsDoctor()) {
                sql = "SELECT id FROM patients WHERE doctor_id = ?";
                PreparedStatement statement = connection.prepareStatement(sql);
                statement.setInt(1, user.getId());  // Use the doctor's ID
                ResultSet resultSet = statement.executeQuery();

                while (resultSet.next()) {
                    comboPatientId.getItems().add(resultSet.getString("id"));
                }
            } else {
                // If not a doctor, populate with all patients
                sql = "SELECT id FROM patients";
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();

                while (resultSet.next()) {
                    comboPatientId.getItems().add(resultSet.getString("id"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void fetchMedicalInfo(User user, Label bloodType, Label gender, Label allergies, Label medications,
                                  Label conditions, Label immunizations, Label emergencyContact, Label visitReason, Label vacc) {
        // Parse the selected patient ID from the ComboBox
        String selectedPatientIdStr = patientIdComboBox.getValue();
        if (selectedPatientIdStr == null) {
            showError("Invalid Selection", "Please select a patient ID.");
            return;
        }

        Integer selectedPatientId;
        try {
            selectedPatientId = Integer.parseInt(selectedPatientIdStr); // Parse the patient ID string to an integer
        } catch (NumberFormatException e) {
            showError("Invalid Patient ID", "The selected Patient ID is not valid.");
            return;
        }

        try (Connection connection = DBConnect.getConnection()) {

            String query = "SELECT first_name, last_name, dob, blood_type, gender, allergies, medications, conditions, " +
                    "immunizations, emergency_contact, visit_reason, " +
                    "HepatitisB, Penta_2Months, PolioIM_2Months, Rota_2Months, Prevnar_2Months, " +
                    "Penta_4Months, PolioOral_4Months, Rota_4Months, Prevnar_4Months, " +
                    "Penta_6Months, PolioOral_6Months, Rota_6Months, Prevnar_6Months, " +
                    "Measle_9Months, MMR_1Year, Varicella_1Year, HepatitisA_1Year, Prevnar_1Year, " +
                    "Penta_1Year6Months, Menectra_2Years, Penta_4Years, PolioOral_4Years, MMR_4Years, " +
                    "Varicella_4Years, HPV, Tdap " +
                    "FROM patients WHERE id = ? ";;

            if (user.getIsDoctor()) {
                query += " AND doctor_id = ?";

            }


            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, selectedPatientId);
            if (user.getIsDoctor()) {
                preparedStatement.setInt(2, user.getId());
            }
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                bloodType.setText(resultSet.getString("blood_type"));
                gender.setText(resultSet.getString("gender"));
                allergies.setText(resultSet.getString("allergies"));
                medications.setText(resultSet.getString("medications"));
                conditions.setText(resultSet.getString("conditions"));
                immunizations.setText(resultSet.getString("immunizations"));
                emergencyContact.setText(resultSet.getString("emergency_contact"));
                visitReason.setText(resultSet.getString("visit_reason"));

                String dob = resultSet.getString("dob");
                int age = calculateAge(dob);

                int mAge = calculateAgeInMonths(dob);

                if (age < 18) {
                    StringBuilder vaccinations = new StringBuilder("Vaccinations: ");
                    StringBuilder missedVaccinations = new StringBuilder("Vaccinations NOT taken: ");
                    if (resultSet.getInt("HepatitisB") == 1) vaccinations.append("\nHepatitis B, ");
                    else if (mAge >= 0 && mAge <= 2) missedVaccinations.append("\nHepatitis B, ");

                    if (resultSet.getInt("Penta_2Months") == 1) vaccinations.append("\nPenta (2 months), ");
                    else if (mAge >= 2 && mAge <= 4) missedVaccinations.append("\nPenta (2 months), ");

                    if (resultSet.getInt("PolioIM_2Months") == 1) vaccinations.append("\nPolio (IM, 2 months), ");
                    else if (mAge >= 2 && mAge <= 4) missedVaccinations.append("\nPolio (IM, 2 months), ");

                    if (resultSet.getInt("Rota_2Months") == 1) vaccinations.append("\nRota (2 months), ");
                    else if (mAge >= 2 && mAge <= 4) missedVaccinations.append("\nRota (2 months), ");

                    if (resultSet.getInt("Prevnar_2Months") == 1) vaccinations.append("\nPrevnar (2 months), ");
                    else if (mAge >= 2 && mAge <= 4) missedVaccinations.append("\nPrevnar (2 months), ");

                    if (resultSet.getInt("Penta_4Months") == 1) vaccinations.append("\nPenta (4 months), ");
                    else if (mAge >= 4 && mAge <= 6) missedVaccinations.append("\nPenta (4 months), ");

                    if (resultSet.getInt("PolioOral_4Months") == 1) vaccinations.append("\nPolio (Oral, 4 months), ");
                    else if (mAge >= 4 && mAge <= 6) missedVaccinations.append("\nPolio (Oral, 4 months), ");

                    if (resultSet.getInt("Rota_4Months") == 1) vaccinations.append("\nRota (4 months), ");
                    else if (mAge >= 4 && mAge <= 6) missedVaccinations.append("\nRota (4 months), ");

                    if (resultSet.getInt("Prevnar_4Months") == 1) vaccinations.append("\nPrevnar (4 months), ");
                    else if (mAge >= 4 && mAge <= 6) missedVaccinations.append("\nPrevnar (4 months), ");

                    if (resultSet.getInt("Penta_6Months") == 1) vaccinations.append("\nPenta (6 months), ");
                    else if (mAge >= 6 && mAge <= 9) missedVaccinations.append("\nPenta (6 months), ");

                    if (resultSet.getInt("PolioOral_6Months") == 1) vaccinations.append("\nPolio (Oral, 6 months), ");
                    else if (mAge >= 6 && mAge <= 9) missedVaccinations.append("\nPolio (Oral, 6 months), ");

                    if (resultSet.getInt("Rota_6Months") == 1) vaccinations.append("\nRota (6 months), ");
                    else if (mAge >= 6 && mAge <= 9) missedVaccinations.append("\nRota (6 months), ");

                    if (resultSet.getInt("Prevnar_6Months") == 1) vaccinations.append("\nPrevnar (6 months), ");
                    else if (mAge >= 6 && mAge <= 9) missedVaccinations.append("\nPrevnar (6 months), ");

                    if (resultSet.getInt("Measle_9Months") == 1) vaccinations.append("\nMeasles (9 months), ");
                    else if (mAge >= 9 && mAge <= 12) missedVaccinations.append("\nMeasles (9 months), ");

                    if (resultSet.getInt("MMR_1Year") == 1) vaccinations.append("\nMMR (1 year), ");
                    else if (mAge >= 12 && mAge <= 15) missedVaccinations.append("\nMMR (1 year), ");

                    if (resultSet.getInt("Varicella_1Year") == 1) vaccinations.append("\nVaricella (1 year), ");
                    else if (mAge >= 12 && mAge <= 15) missedVaccinations.append("\nVaricella (1 year), ");

                    if (resultSet.getInt("HepatitisA_1Year") == 1) vaccinations.append("\nHepatitis A (1 year), ");
                    else if (mAge >= 12 && mAge <= 18) missedVaccinations.append("\nHepatitis A (1 year), ");
                    if (resultSet.getInt("Prevnar_1Year") == 1) vaccinations.append("\nPrevnar (1 year), ");
                    else if (mAge >= 12 && mAge <= 18) missedVaccinations.append("\nPrevnar (1 year), ");

                    if (resultSet.getInt("Penta_1Year6Months") == 1) vaccinations.append("\nPenta (1 year 6 months), ");
                    else if (mAge >= 18 && mAge <= 24) missedVaccinations.append("\nPenta (1 year 6 months), ");

                    if (resultSet.getInt("Menectra_2Years") == 1) vaccinations.append("\nMenectra (2 years), ");
                    else if (mAge >= 24 && mAge <= 30) missedVaccinations.append("\nMenectra (2 years), ");

                    if (resultSet.getInt("Penta_4Years") == 1) vaccinations.append("\nPenta (4 years), ");
                    else if (mAge >= 48 && mAge <= 54) missedVaccinations.append("\nPenta (4 years), ");

                    if (resultSet.getInt("PolioOral_4Years") == 1) vaccinations.append("\nPolio (Oral, 4 years), ");
                    else if (mAge >= 48 && mAge <= 54) missedVaccinations.append("\nPolio (Oral, 4 years), ");

                    if (resultSet.getInt("MMR_4Years") == 1) vaccinations.append("\nMMR (4 years), ");
                    else if (mAge >= 48 && mAge <= 54) missedVaccinations.append("\nMMR (4 years), ");

                    if (resultSet.getInt("Varicella_4Years") == 1) vaccinations.append("\nVaricella (4 years), ");
                    else if (mAge >= 48 && mAge <= 54) missedVaccinations.append("\nVaricella (4 years), ");

                    if (resultSet.getInt("HPV") == 1) vaccinations.append("\nHPV, ");
                    else if (mAge >= 12) missedVaccinations.append("\nHPV, ");

                    if (resultSet.getInt("Tdap") == 1) vaccinations.append("\nTdap, ");
                    else if (mAge >= 12) missedVaccinations.append("\nTdap, ");

                    // Remove trailing commas
                    if (vaccinations.length() > 0) vaccinations.setLength(vaccinations.length() - 2);
                    if (missedVaccinations.length() > 0) missedVaccinations.setLength(missedVaccinations.length() - 2);

                    if (missedVaccinations.length() > 0) {
                        // Show an alert if there are missed vaccinations
                        Alert missedAlert = new Alert(Alert.AlertType.WARNING);
                        missedAlert.setTitle("Missed Vaccinations");
                        missedAlert.setHeaderText(null);
                        missedAlert.setContentText("The following vaccinations have been missed:\n" + missedVaccinations.toString());
                        missedAlert.showAndWait();
                    }

                    vacc.setText(vaccinations.toString() + "\n" + missedVaccinations.toString());
                } else {
                    vacc.setText("All vaccinations are up to date.");
                }
            } else {
                // Show a message if the patient ID does not exist in the database
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Patient Not Found");
                alert.setHeaderText(null);
                alert.setContentText("No patient found with the given ID.");
                alert.showAndWait();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            // Handle potential SQL exceptions
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database Error");
            alert.setHeaderText(null);
            alert.setContentText("Error retrieving patient information.");
            alert.showAndWait();
        }
    }

    private int calculateAge(String dob) {
        // Implement the logic to calculate the age from the date of birth (dob)
        // For simplicity, assuming the dob is in "YYYY-MM-DD" format
        String[] dobParts = dob.split("-");
        int birthYear = Integer.parseInt(dobParts[0]);
        int currentYear = java.time.Year.now().getValue();
        return currentYear - birthYear;
    }

    private int calculateAgeInMonths(String dob) {
        // Calculate the age in months from the date of birth (dob)
        String[] dobParts = dob.split("-");
        int birthYear = Integer.parseInt(dobParts[0]);
        int birthMonth = Integer.parseInt(dobParts[1]);
        int currentYear = java.time.Year.now().getValue();
        int currentMonth = java.time.Month.from(java.time.LocalDate.now()).getValue();

        // Calculate age in months
        return (currentYear - birthYear) * 12 + (currentMonth - birthMonth);
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
