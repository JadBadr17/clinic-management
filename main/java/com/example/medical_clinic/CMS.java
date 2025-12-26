package com.example.medical_clinic;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CMS extends Application {


    @Override
    public void start(Stage primaryStage) {
        PatientList patientList = new PatientList();
        User user = new User();
        user.display(user, primaryStage, patientList);
    }

    public void openDoctorWindow(User user) {
        Stage doctorStage = new Stage();
        GridPane doctorMenu = new GridPane();
        doctorMenu.setStyle("-fx-padding: 20; -fx-hgap: 10; -fx-vgap: 20;");

        Button btnPatientList = new Button("Patients List");
        Button btnAddPatient = new Button("Add Patient");
        Button btnUpdatePatient = new Button("Update Patient");
        Button btnViewMedicalInfo = new Button("View Medical Info");
        Button btnSearchPatients = new Button("Search Patients");
        Button btnMakeReport = new Button("Make Report");
        Button btnMakeAppointment = new Button("Make Appointment");
        Button btnMakeVisit = new Button("Make Visit");
        Button btnShowAppointmentsVisits = new Button("Show Appointments and Visits");
        Button btnFinancial = new Button("Financial");

        setButtonSize(btnPatientList, btnAddPatient, btnUpdatePatient, btnViewMedicalInfo, btnSearchPatients,
                btnMakeReport, btnMakeAppointment, btnMakeVisit, btnShowAppointmentsVisits, btnFinancial);

        if (!user.getIsDoctor()) {
            btnMakeReport.setVisible(false);
            btnFinancial.setVisible(false);
        }

        btnPatientList.setOnAction(e -> openNewWindow("Patient List", user));
        btnAddPatient.setOnAction(e -> openNewWindow("Add Patient", user));
        btnUpdatePatient.setOnAction(e -> openNewWindow("Update Patient", user));
        btnViewMedicalInfo.setOnAction(e -> openNewWindow("View Medical Info", user));
        btnSearchPatients.setOnAction(e -> openNewWindow("Search Patients", user));
        btnMakeReport.setOnAction(e -> openNewWindow("Make Report", user));
        btnMakeAppointment.setOnAction(e -> openNewWindow("Make Appointment", user));
        btnMakeVisit.setOnAction(e -> openNewWindow("Make Visit", user));
        btnShowAppointmentsVisits.setOnAction(e -> openNewWindow("Appointments and Visits", user));
        btnFinancial.setOnAction(e -> openNewWindow("Financial", user));

        doctorMenu.add(btnPatientList, 0, 0);
        doctorMenu.add(btnAddPatient, 1, 0);
        doctorMenu.add(btnUpdatePatient, 0, 1);
        doctorMenu.add(btnViewMedicalInfo, 1, 1);
        doctorMenu.add(btnSearchPatients, 0, 2);
        doctorMenu.add(btnMakeAppointment, 0, 3);
        doctorMenu.add(btnMakeVisit, 1, 3);
        doctorMenu.add(btnShowAppointmentsVisits, 1, 2);

        doctorMenu.add(btnMakeReport, 0, 4);
        doctorMenu.add(btnFinancial, 1, 4);

        Scene scene = new Scene(doctorMenu, 500, 600);
        doctorStage.setScene(scene);
        if(user.getIsDoctor()) {
            doctorStage.setTitle("Doctor's Dashboard");
        }else{
            doctorStage.setTitle("Secretary's Dashboard");
        }
        doctorStage.show();
    }


    private void openNewWindow(String title, User user) {
        Stage newStage = new Stage();
        PatientList patientList = new PatientList();

        Thread taskThread = new Thread(() -> {

            Platform.runLater(() -> {
                switch (title) {
                    case "Patient List":
                        newStage.setScene(new Scene(patientList.getPatientTable(user), 700, 500));
                        break;
                    case "Add Patient":
                        PatientForm patientForm = new PatientForm(patientList);
                        newStage.setScene(new Scene(patientForm.showPatientForm(user), 700, 500));
                        break;
                    case "Update Patient":
                        UpdatePatient updatePatient = new UpdatePatient();
                        ScrollPane scrollPane = new ScrollPane();
                        scrollPane.setContent(updatePatient.createUpdatePatientForm(user));
                        newStage.setScene(new Scene(scrollPane, 700, 500));
                        break;
                    case "View Medical Info":
                        PatientMedicalInfo patientMedicalInfo = new PatientMedicalInfo();
                        newStage.setScene(new Scene(patientMedicalInfo.getPatientMedicalInfo(user), 700, 500));
                        break;
                    case "Search Patients":
                        PatientSearchForm patientSearchForm = new PatientSearchForm();
                        newStage.setScene(new Scene(patientSearchForm.getSearchForm(), 700, 500));
                        break;
                    case "Make Report":
                        MakeReport makeReport = new MakeReport();
                        newStage.setScene(new Scene(makeReport.createReport(user), 700, 500));
                        break;
                    case "Make Appointment":
                        AppointmentForm appointmentForm = new AppointmentForm();
                        newStage.setScene(new Scene(appointmentForm.displayForm(user), 700, 500));
                        break;
                    case "Make Visit":
                        VisitForm visitForm = new VisitForm();
                        newStage.setScene(new Scene(visitForm.displayForm(user), 700, 500));
                        break;
                    case "Appointments and Visits":
                        ShowAppointments showAppointments = new ShowAppointments();
                        ShowVisits showVisits = new ShowVisits();
                        HBox appAndVis = new HBox();
                        appAndVis.getChildren().addAll(showAppointments.displayAppointments(user), showVisits.displayVisits(user));
                        newStage.setScene(new Scene(appAndVis, 700, 500));
                        break;
                    case "Financial":
                        FinancialRecords financialRecords = new FinancialRecords();
                        FinancialForm financialForm = new FinancialForm(financialRecords.getRecords());

                        VBox financial = new VBox();
                        financial.getChildren().addAll(financialRecords.createFinancialReport(), financialForm.createFinancialForm(user));
                        newStage.setScene(new Scene(financial, 700, 500));
                        break;
                    default:
                        break;
                }
            });
        });

        taskThread.setDaemon(true);
        taskThread.start();

        newStage.setTitle(title);
        newStage.show();
    }

    private void setButtonSize(Button... buttons) {
        for (Button btn : buttons) {
            btn.setPrefWidth(180);
            btn.setPrefHeight(40);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
