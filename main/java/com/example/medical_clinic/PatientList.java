package com.example.medical_clinic;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientList {

    private ObservableList<Patient> patients;

    public TableView<Patient> getPatientTable(User user) {
        // Create a TableView
        TableView<Patient> tableView = new TableView<>();

        // Define columns with dynamic creation
        TableColumn<Patient, Integer> idColumn = createColumn("ID", "id", 50);
        TableColumn<Patient, String> firstNameColumn = createColumn("First Name", "firstName", 100);
        TableColumn<Patient, String> lastNameColumn = createColumn("Last Name", "lastName", 100);
        TableColumn<Patient, String> dobColumn = createColumn("Date of Birth", "dateOfBirth", 100);
        TableColumn<Patient, String> phoneColumn = createColumn("Phone", "phoneNumber", 120);
        TableColumn<Patient, String> emailColumn = createColumn("Email", "email", 150);
        TableColumn<Patient, String> addressColumn = createColumn("Address", "address", 200);

        // Add all columns to TableView
        tableView.getColumns().addAll(idColumn, firstNameColumn, lastNameColumn, dobColumn, phoneColumn, emailColumn, addressColumn);

        // Load data from the database
        patients = getPatientsFromDatabase(user);
        tableView.setItems(patients);

        return tableView;
    }

    private <T> TableColumn<Patient, T> createColumn(String title, String property, int width) {
        TableColumn<Patient, T> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setPrefWidth(width);
        return column;
    }

    public ObservableList<Patient> getPatientsFromDatabase(User user) {
        ObservableList<Patient> patients = FXCollections.observableArrayList();
        String query;

        // Query based on user role
        if (user.getIsDoctor()) {
            query = "SELECT * FROM patients WHERE doctor_id = ?";
            try (Connection connection = DBConnect.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, user.getId());


                System.out.println("Executing Query: " + statement.toString());  // Debugging query

                try (ResultSet resultSet = statement.executeQuery()) {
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
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            query = "SELECT * FROM patients";
            try (Connection connection = DBConnect.getConnection();
                 PreparedStatement statement = connection.prepareStatement(query)) {


                System.out.println("Executing Query: " + statement.toString());  // Debugging query

                try (ResultSet resultSet = statement.executeQuery()) {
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
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }



        return patients;
    }
}
