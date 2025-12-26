package com.example.medical_clinic;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class User {
    private int id;
    private String username;
    private String password;
    private boolean isDoctor;

    // Constructors
    public User(String username, String password, boolean isDoctor) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.isDoctor = isDoctor;
    }

    public User() {

    }

    // Getters
    public int getId() {
        return id;  // Getter for the id field
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean getIsDoctor() {
        return isDoctor;
    }

    // Setters
    public void setId(int id) {
        this.id = id;  // Setter for the id field
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setDoctor(boolean isDoctor) {
        this.isDoctor = isDoctor;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +  // Include id in the toString representation
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", isDoctor=" + isDoctor +
                '}';
    }

    public void display(User user, Stage primaryStage, PatientList patientList) {
        Stage stage = new Stage();
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(20));
        gridPane.setVgap(10);
        gridPane.setHgap(10);

        Label lblTitle = new Label("Login / Registration");
        lblTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        gridPane.add(lblTitle, 0, 0, 2, 1);

        Label lblUsername = new Label("Username:");
        TextField tfUsername = new TextField();
        gridPane.add(lblUsername, 0, 1);
        gridPane.add(tfUsername, 1, 1);

        Label lblPassword = new Label("Password:");
        PasswordField pfPassword = new PasswordField();
        gridPane.add(lblPassword, 0, 2);
        gridPane.add(pfPassword, 1, 2);

        CheckBox cbIsDoctor = new CheckBox("Is Doctor");
        gridPane.add(cbIsDoctor, 1, 3);
        cbIsDoctor.setVisible(false);

        Button btnSubmit = new Button("Login");
        Button btnToggle = new Button("Switch to Registration");
        gridPane.add(btnSubmit, 0, 4);
        gridPane.add(btnToggle, 1, 4);

        final boolean[] isRegistrationMode = {false}; // To track the current mode

        btnToggle.setOnAction(event -> { //google
            isRegistrationMode[0] = !isRegistrationMode[0];
            if (isRegistrationMode[0]) {
                btnSubmit.setText("Register");
                btnToggle.setText("Switch to Login");
                cbIsDoctor.setVisible(true);
            } else {
                btnSubmit.setText("Login");
                btnToggle.setText("Switch to Registration");
                cbIsDoctor.setVisible(false);
            }
        });

        btnSubmit.setOnAction(event -> {
            String username = tfUsername.getText().trim();
            String password = pfPassword.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", "Username and Password cannot be empty.");
                return;
            }

            try (Connection conn = DBConnect.getConnection()) {
                if (isRegistrationMode[0]) {
                    // Registration logic
                    boolean isDoctor = cbIsDoctor.isSelected();
                    if (registerUser(conn, username, password, isDoctor)) {//google
                        showAlert(Alert.AlertType.INFORMATION, "Registration Successful", "You can now log in.");
                        btnToggle.fire();
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Registration Failed", "Username already exists.");
                    }
                } else {
                    // Login logic
                    if (authenticateUser(conn, username, password)) {
                        showAlert(Alert.AlertType.INFORMATION, "Login Successful", "Welcome, " + username + "!");
                        this.setUsername(username);
                        this.setPassword(password);
                        this.setDoctor(getIsDoctor(username));
                        this.setId(ID(username));
                        System.out.println(user.toString());

                        stage.close();
                        CMS cms = new CMS();
                        cms.openDoctorWindow(this);
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid username or password.");
                    }
                }
            } catch (SQLException e) {
                showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
            }
        });


        Scene scene = new Scene(gridPane, 400, 250);
        stage.setScene(scene);
        stage.setTitle("User Login/Registration");
        stage.show();
    }

    private boolean authenticateUser(Connection conn, String username, String password) throws SQLException {
        String query = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        }
    }

    private boolean registerUser(Connection conn, String username, String password, boolean isDoctor) throws SQLException {

        String checkQuery = "SELECT * FROM users WHERE username = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                return false;
            }
        }

        // Insert new user
        String insertQuery = "INSERT INTO users (username, password, isDoctor) VALUES (?, ?, ?)";
        try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
            insertStmt.setString(1, username);
            insertStmt.setString(2, password);
            insertStmt.setBoolean(3, isDoctor);
            insertStmt.executeUpdate();
            return true;
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public boolean getIsDoctor(String username) {
        String query = "SELECT isDoctor FROM users WHERE username = ?";
        boolean isDoctor = false;

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                isDoctor = rs.getBoolean("isDoctor"); // Retrieve the boolean value
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return isDoctor;
    }

    public int ID(String username) {
        String query = "SELECT id FROM users WHERE username = ?";
        int id = 0;

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                id = rs.getInt("id"); // Retrieve the boolean value
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return id;
    }

}
