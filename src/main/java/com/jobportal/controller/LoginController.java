package com.jobportal.controller;

import com.jobportal.dao.UserDAO;
import com.jobportal.model.User;
import com.jobportal.util.SessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Hyperlink registerLink;

    @FXML
    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = passwordField.getText();

        // Validate input
        if (email.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Login Failure", "Please enter both email and password.");
            return;
        }

        UserDAO dao = new UserDAO();
        User user = dao.getUserByEmailAndPassword(email, password);

        if (user != null) {
            // Check for locked/deactivated accounts
            if ("Deactivated".equalsIgnoreCase(user.getStatus())) {
                showAlert(Alert.AlertType.ERROR, "Login Restricted", "Your account is deactivated. Please contact the administrator.");
                return;
            }

            // Store user in session
            SessionManager.setCurrentUser(user);

            try {
                String fxmlFile = "";
                String role = user.getRole();

                if ("Admin".equalsIgnoreCase(role)) {
                    fxmlFile = "/com.jobportal/AdminDashboard.fxml";
                }
                else if ("JobSeeker".equalsIgnoreCase(role)) {
                    fxmlFile = "/com.jobportal/JobSeekerDashboard.fxml";
                }

                if (!fxmlFile.isEmpty()) {
                    Parent root = FXMLLoader.load(
                            getClass().getResource(fxmlFile)
                    );

                    Stage stage = (Stage) loginButton.getScene().getWindow();
                    stage.setScene(new Scene(root, 1024, 768));
                    stage.show();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Access Denied", "Unknown user role: " + role);
                }

            } catch (Exception e) {
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Error", "Error loading dashboard: " + e.getMessage());
            }

        } else {
            showAlert(Alert.AlertType.ERROR, "Invalid Credentials", "Incorrect email or password.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleRegisterLink() {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/com.jobportal/RegisterPage.fxml"));
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Error loading register page: " + e.getMessage());
        }
    }
}