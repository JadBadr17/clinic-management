package com.example.medical_clinic;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientSearchForm {

    private ObservableList<Patient> patients;
    private TableView<Patient> tableView;

    public GridPane getSearchForm() {
        GridPane gridPane = new GridPane();
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));

        Label lblBloodType = new Label("Blood Type:");
        ComboBox<String> cbBloodType = new ComboBox<>();
        cbBloodType.getItems().addAll("");
        cbBloodType.getItems().addAll(
                "A+", "A-",
                "B+", "B-",
                "AB+", "AB-",
                "O+", "O-"
        );
        cbBloodType.setPromptText("Select Blood Type");

        Label lblAllergies = new Label("Allergies:");
        TextField tfAllergies = new TextField();

        Label lblAddress = new Label("Address:");
        TextField tfAddress = new TextField();

        Label lblDob = new Label("Date of Birth (Year Span):");
        TextField tfDobFrom = new TextField();
        tfDobFrom.setPromptText("From Year");
        TextField tfDobTo = new TextField();
        tfDobTo.setPromptText("To Year");

        gridPane.add(lblBloodType, 0, 0);
        gridPane.add(cbBloodType, 1, 0);

        gridPane.add(lblAllergies, 0, 1);
        gridPane.add(tfAllergies, 1, 1);

        gridPane.add(lblAddress, 0, 2);
        gridPane.add(tfAddress, 1, 2);

        gridPane.add(lblDob, 0, 3);
        gridPane.add(tfDobFrom, 1, 3);
        gridPane.add(tfDobTo, 2, 3);

        Button btnSearch = new Button("Search");
        gridPane.add(btnSearch, 1, 4);

        tableView = new TableView<>();
        tableView.setPrefWidth(800);

        TableColumn<Patient, Integer> idColumn = createColumn("ID", "id", 50);
        TableColumn<Patient, String> firstNameColumn = createColumn("First Name", "firstName", 100);
        TableColumn<Patient, String> lastNameColumn = createColumn("Last Name", "lastName", 100);
        TableColumn<Patient, String> dobColumn = createColumn("Date of Birth", "dateOfBirth", 100);
        TableColumn<Patient, String> phoneColumn = createColumn("Phone", "phoneNumber", 120);
        TableColumn<Patient, String> emailColumn = createColumn("Email", "email", 150);
        TableColumn<Patient, String> addressColumn = createColumn("Address", "address", 200);

        tableView.getColumns().addAll(idColumn, firstNameColumn, lastNameColumn, dobColumn, phoneColumn, emailColumn, addressColumn);

        gridPane.add(tableView, 0, 5, 3, 1);

        btnSearch.setOnAction(event -> handleSearch(cbBloodType, tfAllergies, tfAddress, tfDobFrom, tfDobTo));

        return gridPane;
    }

    private <T> TableColumn<Patient, T> createColumn(String title, String property, int width) {
        TableColumn<Patient, T> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setPrefWidth(width);
        return column;
    }

    private void handleSearch(ComboBox<String> cbBloodType, TextField tfAllergies, TextField tfAddress,
                              TextField tfDobFrom, TextField tfDobTo) {

        String bloodType = cbBloodType.getValue();
        String allergies = tfAllergies.getText().trim();
        String address = tfAddress.getText().trim();
        String dobFrom = tfDobFrom.getText().trim();
        String dobTo = tfDobTo.getText().trim();

        List<String> conditions = new ArrayList<>();
        List<Object> parameters = new ArrayList<>();

        if (bloodType != null && !bloodType.isEmpty()) {
            conditions.add("blood_type = ?");
            parameters.add(bloodType);
        }

        if (!allergies.isEmpty()) {
            conditions.add("allergies LIKE ?");
            parameters.add("%" + allergies + "%");
        }

        if (!address.isEmpty()) {
            conditions.add("address LIKE ?");
            parameters.add("%" + address + "%");
        }

        if (!dobFrom.isEmpty() && !dobTo.isEmpty()) {
            conditions.add("YEAR(dob) BETWEEN ? AND ?");
            parameters.add(Integer.parseInt(dobFrom));
            parameters.add(Integer.parseInt(dobTo));
        } else if (!dobFrom.isEmpty()) {
            conditions.add("YEAR(dob) >= ?");
            parameters.add(Integer.parseInt(dobFrom));
        } else if (!dobTo.isEmpty()) {
            conditions.add("YEAR(dob) <= ?");
            parameters.add(Integer.parseInt(dobTo));
        }

        if (conditions.isEmpty()) {
            System.out.println("No search criteria entered.");
            return;
        }

        String sql = "SELECT * FROM patients WHERE " + String.join(" AND ", conditions);

        new Thread(() -> {
            try (Connection connection = DBConnect.getConnection()) {
                PreparedStatement statement = connection.prepareStatement(sql);

                for (int i = 0; i < parameters.size(); i++) {
                    statement.setObject(i + 1, parameters.get(i));
                }

                ResultSet resultSet = statement.executeQuery();
                patients = FXCollections.observableArrayList();

                while (resultSet.next()) {
                    Patient patient = new Patient(
                            resultSet.getInt("id"),
                            resultSet.getString("first_name"),
                            resultSet.getString("last_name"),
                            resultSet.getDate("dob").toLocalDate(),
                            resultSet.getString("phone"),
                            resultSet.getString("email"),
                            resultSet.getString("address"),
                            resultSet.getString("blood_type"),
                            resultSet.getString("gender"),
                            resultSet.getString("allergies"),
                            resultSet.getString("medications"),
                            resultSet.getString("conditions"),
                            resultSet.getString("immunizations"),
                            resultSet.getString("emergency_contact"),
                            resultSet.getString("visit_reason")
                    );
                    patients.add(patient);
                }

                javafx.application.Platform.runLater(() -> tableView.setItems(patients));

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
