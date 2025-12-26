package com.example.medical_clinic;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdatePatient {

    public GridPane createUpdatePatientForm(User user) {
        // Create a GridPane
        GridPane gridPane = new GridPane();
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));

        Label lblPatientId = new Label("Patient ID:");
        ComboBox<String> comboPatientId = new ComboBox<>();


        Label lblPhone = new Label("Phone:");
        TextField tfPhone = new TextField();

        Label lblEmail = new Label("Email:");
        TextField tfEmail = new TextField();

        Label lblAddress = new Label("Address:");
        TextField tfAddress = new TextField();

        Label lblAllergies = new Label("Allergies:");
        TextArea taAllergies = new TextArea();

        Label lblMedications = new Label("Medications:");
        TextArea taMedications = new TextArea();

        Label lblConditions = new Label("Conditions:");
        TextArea taConditions = new TextArea();

        Label lblImmunizations = new Label("Immunizations:");
        TextArea taImmunizations = new TextArea();

        Label lblEmergencyContact = new Label("Emergency Contact:");
        TextField tfEmergencyContact = new TextField();

        Label lblVisitReason = new Label("Visit Reason:");
        TextArea taVisitReason = new TextArea();

        // Create Checkboxes for Vaccines
        CheckBox cbHepatitisB = new CheckBox("Hepatitis B");
        CheckBox cbPenta2Months = new CheckBox("Penta (2 Months)");
        CheckBox cbPolioIM2Months = new CheckBox("Polio (2 Months)");
        CheckBox cbRota2Months = new CheckBox("Rota (2 Months)");
        CheckBox cbPrevnar2Months = new CheckBox("Prevnar (2 Months)");
        CheckBox cbPenta4Months = new CheckBox("Penta (4 Months)");
        CheckBox cbPolioOral4Months = new CheckBox("Polio Oral (4 Months)");
        CheckBox cbRota4Months = new CheckBox("Rota (4 Months)");
        CheckBox cbPrevnar4Months = new CheckBox("Prevnar (4 Months)");
        CheckBox cbPenta6Months = new CheckBox("Penta (6 Months)");
        CheckBox cbPolioOral6Months = new CheckBox("Polio Oral (6 Months)");
        CheckBox cbRota6Months = new CheckBox("Rota (6 Months)");
        CheckBox cbPrevnar6Months = new CheckBox("Prevnar (6 Months)");
        CheckBox cbMeasle9Months = new CheckBox("Measle (9 Months)");
        CheckBox cbMMR1Year = new CheckBox("MMR (1 Year)");
        CheckBox cbVaricella1Year = new CheckBox("Varicella (1 Year)");
        CheckBox cbHepatitisA1Year = new CheckBox("Hepatitis A (1 Year)");
        CheckBox cbPrevnar1Year = new CheckBox("Prevnar (1 Year)");
        CheckBox cbPenta1Year6Months = new CheckBox("Penta (1 Year 6 Months)");
        CheckBox cbMenectra2Years = new CheckBox("Menectra (2 Years)");
        CheckBox cbPenta4Years = new CheckBox("Penta (4 Years)");
        CheckBox cbPolioOral4Years = new CheckBox("Polio Oral (4 Years)");
        CheckBox cbMMR4Years = new CheckBox("MMR (4 Years)");
        CheckBox cbVaricella4Years = new CheckBox("Varicella (4 Years)");
        CheckBox cbHPV = new CheckBox("HPV");
        CheckBox cbTdap = new CheckBox("Tdap");

        gridPane.add(lblPatientId, 0, 0);
        gridPane.add(comboPatientId, 1, 0);

        gridPane.add(lblPhone, 0, 1);
        gridPane.add(tfPhone, 1, 1);

        gridPane.add(lblEmail, 0, 2);
        gridPane.add(tfEmail, 1, 2);

        gridPane.add(lblAddress, 0, 3);
        gridPane.add(tfAddress, 1, 3);

        gridPane.add(lblAllergies, 0, 4);
        gridPane.add(taAllergies, 1, 4);

        gridPane.add(lblMedications, 0, 5);
        gridPane.add(taMedications, 1, 5);

        gridPane.add(lblConditions, 0, 6);
        gridPane.add(taConditions, 1, 6);

        gridPane.add(lblImmunizations, 0, 7);
        gridPane.add(taImmunizations, 1, 7);

        gridPane.add(lblEmergencyContact, 0, 8);
        gridPane.add(tfEmergencyContact, 1, 8);

        gridPane.add(lblVisitReason, 0, 9);
        gridPane.add(taVisitReason, 1, 9);

        // Add vaccine checkboxes to layout
        gridPane.add(cbHepatitisB, 0, 10);
        gridPane.add(cbPenta2Months, 0, 11);
        gridPane.add(cbPolioIM2Months, 0, 12);
        gridPane.add(cbRota2Months, 0, 13);
        gridPane.add(cbPrevnar2Months, 0, 14);
        gridPane.add(cbPenta4Months, 0, 15);
        gridPane.add(cbPolioOral4Months, 0, 16);
        gridPane.add(cbRota4Months, 0, 17);
        gridPane.add(cbPrevnar4Months, 0, 18);
        gridPane.add(cbPenta6Months, 0, 19);
        gridPane.add(cbPolioOral6Months, 0, 20);
        gridPane.add(cbRota6Months, 0, 21);
        gridPane.add(cbPrevnar6Months, 0, 22);
        gridPane.add(cbMeasle9Months, 0, 23);
        gridPane.add(cbMMR1Year, 0, 24);
        gridPane.add(cbVaricella1Year, 0, 25);
        gridPane.add(cbHepatitisA1Year, 0, 26);
        gridPane.add(cbPrevnar1Year, 0, 27);
        gridPane.add(cbPenta1Year6Months, 0, 28);
        gridPane.add(cbMenectra2Years, 0, 29);
        gridPane.add(cbPenta4Years, 0, 30);
        gridPane.add(cbPolioOral4Years, 0, 31);
        gridPane.add(cbMMR4Years, 0, 32);
        gridPane.add(cbVaricella4Years, 0, 33);
        gridPane.add(cbHPV, 0, 34);
        gridPane.add(cbTdap, 0, 35);

        // Create Update button
        Button btnUpdate = new Button("Update");
        gridPane.add(btnUpdate, 1, 36);

        // Add event handler for the Update button
        btnUpdate.setOnAction(event -> handleUpdate(comboPatientId, tfPhone, tfEmail, tfAddress, taAllergies,
                taMedications, taConditions, taImmunizations, tfEmergencyContact, taVisitReason,
                cbHepatitisB, cbPenta2Months, cbPolioIM2Months, cbRota2Months, cbPrevnar2Months, cbPenta4Months,
                cbPolioOral4Months, cbRota4Months, cbPrevnar4Months, cbPenta6Months, cbPolioOral6Months,
                cbRota6Months, cbPrevnar6Months, cbMeasle9Months, cbMMR1Year, cbVaricella1Year, cbHepatitisA1Year,
                cbPrevnar1Year, cbPenta1Year6Months, cbMenectra2Years, cbPenta4Years, cbPolioOral4Years,
                cbMMR4Years, cbVaricella4Years, cbHPV, cbTdap)
        );

        populatePatientIds(comboPatientId, user);


        return gridPane;
    }

    private void handleUpdate(ComboBox<String> comboPatientId, TextField tfPhone, TextField tfEmail, TextField tfAddress,
                              TextArea taAllergies, TextArea taMedications, TextArea taConditions, TextArea taImmunizations,
                              TextField tfEmergencyContact, TextArea taVisitReason,
                              CheckBox cbHepatitisB, CheckBox cbPenta2Months, CheckBox cbPolioIM2Months,
                              CheckBox cbRota2Months, CheckBox cbPrevnar2Months, CheckBox cbPenta4Months,
                              CheckBox cbPolioOral4Months, CheckBox cbRota4Months, CheckBox cbPrevnar4Months,
                              CheckBox cbPenta6Months, CheckBox cbPolioOral6Months, CheckBox cbRota6Months,
                              CheckBox cbPrevnar6Months, CheckBox cbMeasle9Months, CheckBox cbMMR1Year,
                              CheckBox cbVaricella1Year, CheckBox cbHepatitisA1Year, CheckBox cbPrevnar1Year,
                              CheckBox cbPenta1Year6Months, CheckBox cbMenectra2Years, CheckBox cbPenta4Years,
                              CheckBox cbPolioOral4Years, CheckBox cbMMR4Years, CheckBox cbVaricella4Years,
                              CheckBox cbHPV, CheckBox cbTdap) {

        // Create a new thread to handle the database update
        Thread updateThread = new Thread(() -> {
            try (Connection connection = DBConnect.getConnection()) {
                StringBuilder sql = new StringBuilder("UPDATE patients SET ");
                int paramIndex = 1;

                // Add fields to SQL dynamically based on non-empty fields
                if (!tfPhone.getText().isEmpty()) {
                    sql.append("phone = ?, ");
                }
                if (!tfEmail.getText().isEmpty()) {
                    sql.append("email = ?, ");
                }
                if (!tfAddress.getText().isEmpty()) {
                    sql.append("address = ?, ");
                }
                if (!taAllergies.getText().isEmpty()) {
                    sql.append("allergies = ?, ");
                }
                if (!taMedications.getText().isEmpty()) {
                    sql.append("medications = ?, ");
                }
                if (!taConditions.getText().isEmpty()) {
                    sql.append("conditions = ?, ");
                }
                if (!taImmunizations.getText().isEmpty()) {
                    sql.append("immunizations = ?, ");
                }
                if (!tfEmergencyContact.getText().isEmpty()) {
                    sql.append("emergency_contact = ?, ");
                }
                if (!taVisitReason.getText().isEmpty()) {
                    sql.append("visit_reason = ?, ");
                }

                if (cbHepatitisB.isSelected()) {
                    sql.append("HepatitisB = ?, ");
                }
                if (cbPenta2Months.isSelected()) {
                    sql.append("Penta_2Months = ?, ");
                }
                if (cbPolioIM2Months.isSelected()) {
                    sql.append("PolioIM_2Months = ?, ");
                }
                if (cbRota2Months.isSelected()) {
                    sql.append("Rota_2Months = ?, ");
                }
                if (cbPrevnar2Months.isSelected()) {
                    sql.append("Prevnar_2Months = ?, ");
                }
                if (cbPenta4Months.isSelected()) {
                    sql.append("Penta_4Months = ?, ");
                }
                if (cbPolioOral4Months.isSelected()) {
                    sql.append("PolioOral_4Months = ?, ");
                }
                if (cbRota4Months.isSelected()) {
                    sql.append("Rota_4Months = ?, ");
                }
                if (cbPrevnar4Months.isSelected()) {
                    sql.append("Prevnar_4Months = ?, ");
                }
                if (cbPenta6Months.isSelected()) {
                    sql.append("Penta_6Months = ?, ");
                }
                if (cbPolioOral6Months.isSelected()) {
                    sql.append("PolioOral_6Months = ?, ");
                }
                if (cbRota6Months.isSelected()) {
                    sql.append("Rota_6Months = ?, ");
                }
                if (cbPrevnar6Months.isSelected()) {
                    sql.append("Prevnar_6Months = ?, ");
                }
                if (cbMeasle9Months.isSelected()) {
                    sql.append("Measle_9Months = ?, ");
                }
                if (cbMMR1Year.isSelected()) {
                    sql.append("MMR_1Year = ?, ");
                }
                if (cbVaricella1Year.isSelected()) {
                    sql.append("Varicella_1Year = ?, ");
                }
                if (cbHepatitisA1Year.isSelected()) {
                    sql.append("HepatitisA_1Year = ?, ");
                }
                if (cbPrevnar1Year.isSelected()) {
                    sql.append("Prevnar_1Year = ?, ");
                }
                if (cbPenta1Year6Months.isSelected()) {
                    sql.append("Penta_1Year6Months = ?, ");
                }
                if (cbMenectra2Years.isSelected()) {
                    sql.append("Menectra_2Years = ?, ");
                }
                if (cbPenta4Years.isSelected()) {
                    sql.append("Penta_4Years = ?, ");
                }
                if (cbPolioOral4Years.isSelected()) {
                    sql.append("PolioOral_4Years = ?, ");
                }
                if (cbMMR4Years.isSelected()) {
                    sql.append("MMR_4Years = ?, ");
                }
                if (cbVaricella4Years.isSelected()) {
                    sql.append("Varicella_4Years = ?, ");
                }
                if (cbHPV.isSelected()) {
                    sql.append("HPV = ?, ");
                }
                if (cbTdap.isSelected()) {
                    sql.append("Tdap = ?, ");
                }


                // Remove the last comma and space
                if (sql.toString().endsWith(", ")) {
                    sql.delete(sql.length() - 2, sql.length());
                }

                // Add the WHERE clause
                sql.append(" WHERE id = ?");

                // Prepare the statement
                PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());

                if (!tfPhone.getText().isEmpty()) {
                    preparedStatement.setString(paramIndex++, tfPhone.getText());
                }
                if (!tfEmail.getText().isEmpty()) {
                    preparedStatement.setString(paramIndex++, tfEmail.getText());
                }
                if (!tfAddress.getText().isEmpty()) {
                    preparedStatement.setString(paramIndex++, tfAddress.getText());
                }
                if (!taAllergies.getText().isEmpty()) {
                    preparedStatement.setString(paramIndex++, taAllergies.getText());
                }
                if (!taMedications.getText().isEmpty()) {
                    preparedStatement.setString(paramIndex++, taMedications.getText());
                }
                if (!taConditions.getText().isEmpty()) {
                    preparedStatement.setString(paramIndex++, taConditions.getText());
                }
                if (!taImmunizations.getText().isEmpty()) {
                    preparedStatement.setString(paramIndex++, taImmunizations.getText());
                }
                if (!tfEmergencyContact.getText().isEmpty()) {
                    preparedStatement.setString(paramIndex++, tfEmergencyContact.getText());
                }
                if (!taVisitReason.getText().isEmpty()) {
                    preparedStatement.setString(paramIndex++, taVisitReason.getText());
                }

                // Set the selected vaccines
                if (cbHepatitisB.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPenta2Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPolioIM2Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbRota2Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPrevnar2Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPenta4Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPolioOral4Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbRota4Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPrevnar4Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPenta6Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPolioOral6Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbRota6Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPrevnar6Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbMeasle9Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbMMR1Year.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbVaricella1Year.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbHepatitisA1Year.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPrevnar1Year.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPenta1Year6Months.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbMenectra2Years.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPenta4Years.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbPolioOral4Years.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbMMR4Years.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbVaricella4Years.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbHPV.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }
                if (cbTdap.isSelected()) {
                    preparedStatement.setBoolean(paramIndex++, true);
                }

                // Set the patient ID (this is the WHERE condition)
                preparedStatement.setInt(paramIndex, Integer.parseInt(comboPatientId.getValue()));

                // Execute the update
                preparedStatement.executeUpdate();

                // Handle successful update (e.g., show a success message)
                System.out.println("Patient updated successfully.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Start the update thread
        updateThread.start();
    }

    private void populatePatientIds(ComboBox<String> comboPatientId, User user) {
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
