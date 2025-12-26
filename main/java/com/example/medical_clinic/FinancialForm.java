package com.example.medical_clinic;

import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class FinancialForm {

    private final ObservableList<FinancialRecords.FinancialRecord> sharedRecords;

    public FinancialForm(ObservableList<FinancialRecords.FinancialRecord> sharedRecords) {
        this.sharedRecords = sharedRecords;
    }

    public GridPane createFinancialForm(User user) {

        // Create a GridPane
        GridPane gridPane = new GridPane();
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));

        // Create form fields
        Label lblDescription = new Label("Description:");
        TextField tfDescription = new TextField();


        Label lblAmount = new Label("Amount:");
        TextField tfAmount = new TextField();

        // Add fields to the layout
        gridPane.add(lblDescription, 0, 0);
        gridPane.add(tfDescription, 1, 0);


        gridPane.add(lblAmount, 0, 2);
        gridPane.add(tfAmount, 1, 2);

        // Create buttons
        Button btnIncome = new Button("Add Income");
        Button btnPayment = new Button("Add Payment");

        gridPane.add(btnIncome, 0, 3);
        gridPane.add(btnPayment, 1, 3);

        // Add event handlers for the buttons
        btnIncome.setOnAction(event -> handleSubmission("income", tfDescription,  tfAmount, user));
        btnPayment.setOnAction(event -> handleSubmission("payment", tfDescription , tfAmount, user));

        return gridPane;
    }

    private void handleSubmission(String tableName, TextField tfDescription, TextField tfAmount, User user) {
        // Database insert logic
        try (Connection connection = DBConnect.getConnection()) {
            String sql = "INSERT INTO " + tableName + " (description, ammount, doctor_id) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            // Description
            preparedStatement.setString(1, tfDescription.getText().isEmpty() ? null : tfDescription.getText());

            // Amount
            double amount = 0.0;
            if (!tfAmount.getText().isEmpty()) {
                try {
                    amount = Double.parseDouble(tfAmount.getText());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid amount. Defaulting to 0.0.");
                }
            }
            preparedStatement.setDouble(2, amount);

            preparedStatement.setInt(3, user.getId());


            // Execute update
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Data inserted successfully into " + tableName + " table!");

                // Fetch the generated ID
                int paymentId = 0;
                var generatedKeys = preparedStatement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    paymentId = generatedKeys.getInt(1);
                }

                // Add the record to the shared list
                sharedRecords.add(new FinancialRecords.FinancialRecord(
                        paymentId,
                        tfDescription.getText(),
                        tableName.equals("income") ? amount : -amount,
                        user.getId()
                ));

                tfDescription.clear();
                tfAmount.clear();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
