package com.jobportal.controller;

import com.jobportal.dao.UserDAO;
import com.jobportal.util.ValidationUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class RegisterController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private TextField phoneField;
    @FXML private Button registerButton;
    @FXML private Hyperlink loginLink;   // "Already have an account? Login"

    @FXML
    private void handleRegister() {

        String name     = ValidationUtil.sanitize(nameField.getText());
        String email    = ValidationUtil.sanitize(emailField.getText());
        String password = passwordField.getText();
        String phone    = ValidationUtil.sanitize(phoneField.getText());

        // --- Validation ---
        if (ValidationUtil.isEmpty(name) || ValidationUtil.isEmpty(email)
                || ValidationUtil.isEmpty(password) || ValidationUtil.isEmpty(phone)) {
            showAlert(Alert.AlertType.ERROR, "All fields are required.");
            return;
        }

        if (!ValidationUtil.isValidEmail(email)) {
            showAlert(Alert.AlertType.ERROR, "Please enter a valid email address.");
            return;
        }

        if (!ValidationUtil.isValidPassword(password)) {
            showAlert(Alert.AlertType.ERROR, "Password must be at least 6 characters.");
            return;
        }

        if (!ValidationUtil.isValidPhone(phone)) {
            showAlert(Alert.AlertType.ERROR, "Phone must be 7–15 digits.");
            return;
        }

        // --- Save to DB ---
        UserDAO dao = new UserDAO();
        boolean success = dao.registerUser(name, email, password, phone);

        if (success) {
            showAlert(Alert.AlertType.INFORMATION, "Registration successful! Please log in.");
            goToLogin();
        } else {
            showAlert(Alert.AlertType.ERROR,
                    "Registration failed. Email may already be in use.");
        }
    }

    @FXML
    private void handleLoginLink() {
        goToLogin();
    }

    // ── helpers ──────────────────────────────────────────────────────────────

    private void goToLogin() {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/com.jobportal/Loginpage.fxml")
            );
            Stage stage = (Stage) registerButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}