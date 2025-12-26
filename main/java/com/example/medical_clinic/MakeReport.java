package com.example.medical_clinic;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MakeReport {

    public GridPane createReport(User user) {
        GridPane gridPane = new GridPane();
        GridPane rep = new GridPane();
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));
        rep.setHgap(10);

        Label lblPatientId = new Label("Patient ID:");
        ComboBox<String> comboPatientId = new ComboBox<>();
        populatePatientIdComboBox(comboPatientId, user);

        Label lblVisitId = new Label("Visit ID:");
        ComboBox<String> comboVisitId = new ComboBox<>();
        populateVisitIdComboBox(comboVisitId);

        Label lblSymptoms = new Label("Symptoms:");
        TextArea taSymptoms = new TextArea();

        Label lblDiagnosis = new Label("Diagnosis:");
        TextArea taDiagnosis = new TextArea();

        Label lblTreatmentPlan = new Label("Treatment Plan:");
        TextArea taTreatmentPlan = new TextArea();

        Label lblTestName = new Label("Test Name:");
        TextField tfTestName = new TextField();

        Label lblTestResult = new Label("Test Result (PDF):");
        Button btnUploadPDF = new Button("Upload PDF");
        Label lblUploadedFile = new Label("No file selected");

        Label lblAgeCategory = new Label("Age Category:");
        ComboBox<String> comboAgeCategory = new ComboBox<>();
        comboAgeCategory.getItems().addAll("Child", "Teen", "Adult", "Senior");

        File[] uploadedFile = {null};
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));

        btnUploadPDF.setOnAction(event -> {
            Stage stage = (Stage) gridPane.getScene().getWindow();
            File file = fileChooser.showOpenDialog(stage);
            if (file != null) {
                uploadedFile[0] = file;
                lblUploadedFile.setText("File selected: " + file.getName());
            }
        });


        gridPane.add(lblPatientId, 0, 0);
        gridPane.add(comboPatientId, 1, 0);


        gridPane.add(lblVisitId, 0, 1);
        gridPane.add(comboVisitId, 1, 1);

        gridPane.add(lblSymptoms, 0, 2);
        gridPane.add(taSymptoms, 1, 2);

        gridPane.add(lblDiagnosis, 0, 3);
        gridPane.add(taDiagnosis, 1, 3);

        gridPane.add(lblTreatmentPlan, 0, 4);
        gridPane.add(taTreatmentPlan, 1, 4);

        gridPane.add(lblTestName, 0, 5);
        gridPane.add(tfTestName, 1, 5);

        rep.add(btnUploadPDF, 0, 0);
        rep.add(lblUploadedFile, 1, 0);

        gridPane.add(lblTestResult, 0, 6);
        gridPane.add(rep, 1, 6);

        gridPane.add(lblAgeCategory, 0, 7);
        gridPane.add(comboAgeCategory, 1, 7);

        Label lblPayment = new Label("Payment Amount:");
        TextField tfPayment = new TextField();

        gridPane.add(lblPayment, 0, 8);
        gridPane.add(tfPayment, 1, 8);

        Button btnSubmit = new Button("Submit Report");
        btnSubmit.setOnAction(event -> {
            try (Connection connection = DBConnect.getConnection()) {
                String sql = "INSERT INTO PatientReports (patient_id, visit_id, symptoms, diagnosis, treatment_plan, test_name, test_result, age_category, payment, doctor_id) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                preparedStatement.setString(1, comboPatientId.getValue() == null ? null : comboPatientId.getValue());
                preparedStatement.setString(2, comboVisitId.getValue() == null ? null : comboVisitId.getValue());
                preparedStatement.setString(3, taSymptoms.getText().isEmpty() ? null : taSymptoms.getText());
                preparedStatement.setString(4, taDiagnosis.getText().isEmpty() ? null : taDiagnosis.getText());
                preparedStatement.setString(5, taTreatmentPlan.getText().isEmpty() ? null : taTreatmentPlan.getText());
                preparedStatement.setString(6, tfTestName.getText().isEmpty() ? null : tfTestName.getText());

                if (uploadedFile[0] != null) {
                    InputStream inputStream = new FileInputStream(uploadedFile[0]);
                    preparedStatement.setBlob(7, inputStream);
                } else {
                    preparedStatement.setNull(7, java.sql.Types.BLOB);
                }

                preparedStatement.setString(8, comboAgeCategory.getValue() == null ? null : comboAgeCategory.getValue());

                double payment = 0.0;
                if (!tfPayment.getText().isEmpty()) {
                    try {
                        payment = Double.parseDouble(tfPayment.getText());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid payment input. Defaulting to 0.0.");
                    }
                }
                preparedStatement.setDouble(9, payment);
                preparedStatement.setInt(10, user.getId());

                int rowsAffected = preparedStatement.executeUpdate();

                if (rowsAffected > 0) {
                    System.out.println("Report submitted successfully!");

                    String paymentSql = "INSERT INTO income (description, ammount) VALUES(?, ?)";
                    PreparedStatement paymentStatement = connection.prepareStatement(paymentSql);
                    paymentStatement.setString(1, "Report");
                    paymentStatement.setDouble(2, payment);

                    int incomeRowsAffected = paymentStatement.executeUpdate();
                    if (incomeRowsAffected > 0) {
                        System.out.println("Income record added successfully!");
                    }

                    comboPatientId.setValue(null);
                    comboVisitId.setValue(null);
                    taSymptoms.clear();
                    taDiagnosis.clear();
                    taTreatmentPlan.clear();
                    tfTestName.clear();
                    lblUploadedFile.setText("No file selected");
                    comboAgeCategory.setValue(null);
                    tfPayment.clear();
                    uploadedFile[0] = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        gridPane.add(btnSubmit, 1, 9);

        return gridPane;
    }

    private void populateVisitIdComboBox(ComboBox<String> comboVisitId) {
        try (Connection connection = DBConnect.getConnection()) {
            String sql = "SELECT visit_id FROM Visit";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                comboVisitId.getItems().add(resultSet.getString("visit_id"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void populatePatientIdComboBox(ComboBox<String> comboPatientId, User user) {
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
}
