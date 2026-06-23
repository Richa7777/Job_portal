package com.jobportal.controller;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.dao.JobDAO;
import com.jobportal.dao.UserDAO;
import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.util.SessionManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class AdminController {

    @FXML private Button logoutButton;
    @FXML private TableView<User> adminUserTable;
    @FXML private TableView<Job> adminJobTable;
    @FXML private TableView<Application> adminAppTable;

    @FXML
    public void initialize() {
        loadUsers();
        loadJobs();
        loadApplications();
    }

    @FXML
    private void handleManageUsers() {
        showInfo("Manage Users", "Use Add/Edit/Delete buttons below.");
    }

    @FXML
    private void handleViewApplications() {
        showInfo("Applications", "Select an application and approve or reject.");
    }

    @FXML
    private void handleManageJobs() {
        showInfo("Manage Jobs", "Use Add/Edit/Delete job buttons below.");
    }

    @FXML
    private void handleViewStatistics() {
        ApplicationDAO appDao = new ApplicationDAO();
        java.util.Map<String, Integer> stats = appDao.getStatistics();
        StringBuilder sb = new StringBuilder();
        stats.forEach((k, v) -> sb.append(k).append(": ").append(v).append("\n"));
        showInfo("Statistics", sb.toString());
    }

    @FXML
    private void handleLogout() {
        SessionManager.clearSession();
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com.jobportal/Loginpage.fxml"));
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showError("Logout Failed", e.getMessage());
        }
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void loadUsers() {
        UserDAO userDao = new UserDAO();
        ObservableList<User> data = FXCollections.observableArrayList(userDao.getAllUsers());
        adminUserTable.setItems(data);
    }

    private void loadJobs() {
        JobDAO jobDao = new JobDAO();
        ObservableList<Job> data = FXCollections.observableArrayList(jobDao.getAllJobs());
        adminJobTable.setItems(data);
    }

    private void loadApplications() {
        ApplicationDAO appDao = new ApplicationDAO();
        ObservableList<Application> data = FXCollections.observableArrayList(appDao.getAllApplications());
        adminAppTable.setItems(data);
    }
}
