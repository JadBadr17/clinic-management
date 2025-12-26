package com.example.medical_clinic;

import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class ShowVisits {

    public GridPane displayVisits(User user) {
        // Create the GridPane
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(20));
        gridPane.setVgap(10);
        gridPane.setHgap(10);

        // Labels and input
        Label lblPatientId = new Label("Patient ID:");
        ComboBox<String> comboPatientId = new ComboBox<>();
        populatePatientIdComboBox(comboPatientId, user); // Populate the ComboBox based on the user type

        // Buttons
        Button btnShowPrevious = new Button("Show Previous Visits");
        Button btnShowUpcoming = new Button("Show Upcoming Visits");

        // Results area
        VBox resultsBox = new VBox();
        resultsBox.setSpacing(10);

        // Add components to GridPane
        gridPane.add(lblPatientId, 0, 0);
        gridPane.add(comboPatientId, 1, 0);

        gridPane.add(btnShowPrevious, 0, 1);
        gridPane.add(btnShowUpcoming, 1, 1);

        gridPane.add(resultsBox, 0, 2, 2, 1);

        // Button actions
        btnShowPrevious.setOnAction(event -> {
            resultsBox.getChildren().clear();
            String patientId = comboPatientId.getValue();
            resultsBox.getChildren().add(showVisits(patientId, false, user));
        });

        btnShowUpcoming.setOnAction(event -> {
            resultsBox.getChildren().clear();
            String patientId = comboPatientId.getValue();
            resultsBox.getChildren().add(showVisits(patientId, true, user));
        });

        return gridPane;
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

    private TableView<Visits> showVisits(String patientId, boolean upcoming, User user) {
        TableView<Visits> tableView = new TableView<>();

        // Table columns
        TableColumn<Visits, Integer> colVisitId = new TableColumn<>("Visit ID");
        colVisitId.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getVisitId()));

        TableColumn<Visits, Integer> colPatientId = new TableColumn<>("Patient ID");
        colPatientId.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getPatientId()));

        TableColumn<Visits, LocalDate> colDate = new TableColumn<>("Date");
        colDate.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getDate()));

        TableColumn<Visits, LocalTime> colTime = new TableColumn<>("Time");
        colTime.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getTime()));

        TableColumn<Visits, Integer> colDrId = new TableColumn<>("Doctor ID");
        colDrId.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getdrId()));

        tableView.getColumns().addAll(colVisitId, colPatientId, colDate, colTime, colDrId);

        String sql = "SELECT visit_id, patient_id, visit_date, visit_time, doctor_id " +
                "FROM visit WHERE visit_date " + (upcoming ? ">=" : "<") + " CURDATE()";

        if (patientId != null && !patientId.isEmpty()) {
            sql += " AND patient_id = ?";
        }

        if(user.getIsDoctor()){
            sql += " AND doctor_id = ?";
        }

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (patientId != null && !patientId.isEmpty()) {
                stmt.setInt(1, Integer.parseInt(patientId));
            }

            if(user.getIsDoctor() && patientId != null && !patientId.isEmpty()){
                stmt.setInt(2, user.getId());
            }else if(user.getIsDoctor()){
                stmt.setInt(1, user.getId());;
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int visitId = rs.getInt("visit_id");
                    int id = rs.getInt("patient_id");
                    LocalDate date = rs.getDate("visit_date").toLocalDate();
                    LocalTime time = rs.getTime("visit_time").toLocalTime();
                    int drId = rs.getInt("doctor_id");

                    tableView.getItems().add(new Visits(visitId, id, date, time, drId));
                }
            }
        } catch (SQLException | NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage());
            alert.showAndWait();
        }

        return tableView;
    }
}
