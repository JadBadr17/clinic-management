package com.example.medical_clinic;

import com.example.medical_clinic.DBConnect;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ListChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class FinancialRecords {

    private final ObservableList<FinancialRecord> records;

    public FinancialRecords() {
        this.records = FXCollections.observableArrayList();
    }

    public VBox createFinancialReport() {
        TableView<FinancialRecord> tableView = new TableView<>();

        // Define columns
        TableColumn<FinancialRecord, Integer> paymentIdCol = new TableColumn<>("Payment ID");
        paymentIdCol.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getPaymentId()).asObject());

        TableColumn<FinancialRecord, String> descriptionCol = new TableColumn<>("Description");
        descriptionCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDescription()));

        TableColumn<FinancialRecord, Double> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getAmount()).asObject());

        TableColumn<FinancialRecord, Integer> doctorIdCol = new TableColumn<>("Doctor ID");
        doctorIdCol.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getDoctorId()).asObject());

        tableView.getColumns().addAll(paymentIdCol, descriptionCol, amountCol, doctorIdCol);

        // Bind data to the table
        tableView.setItems(records);

        // Calculate total
        Text totalText = new Text();
        updateTotalText(totalText);

        // Add a ListChangeListener to update the total whenever the list changes
        records.addListener((ListChangeListener<FinancialRecord>) change -> updateTotalText(totalText));

        VBox vbox = new VBox(tableView, totalText);
        vbox.setSpacing(10);

        // Load initial data
        fetchFinancialData();

        return vbox;
    }

    private void fetchFinancialData() {
        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement()) {

            String query = "SELECT * FROM income UNION SELECT * FROM payment";
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                int paymentId = rs.getInt("payment_id");
                String description = rs.getString("description");
                double amount = rs.getDouble("ammount");
                int doctorId = rs.getInt("doctor_id");

                boolean isIncome = rs.getString("source").equalsIgnoreCase("income");
                if (!isIncome) {
                    amount = -amount;
                }

                records.add(new FinancialRecord(paymentId, description, amount, doctorId));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateTotalText(Text totalText) {
        double totalAmount = records.stream().mapToDouble(FinancialRecord::getAmount).sum();
        totalText.setText("Total: " + totalAmount);
    }

    public ObservableList<FinancialRecord> getRecords() {
        return records;
    }

    // FinancialRecord class remains the same


public static class FinancialRecord {
        private final int paymentId;
        private final String description;
        private final double amount;
        private final int doctorId;

        public FinancialRecord(int paymentId, String description, double amount, int doctorId) {
            this.paymentId = paymentId;
            this.description = description;
            this.amount = amount;
            this.doctorId = doctorId;
        }

        public int getPaymentId() {
            return paymentId;
        }

        public String getDescription() {
            return description;
        }

        public double getAmount() {
            return amount;
        }

        public int getDoctorId() {
            return doctorId;
        }
    }
}
