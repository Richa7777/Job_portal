package com.jobportal.controller;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.dao.JobDAO;
import com.jobportal.dao.UserDAO;
import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.model.JobSeeker;
import com.jobportal.util.SessionManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class JobSeekerController {

    // ── Header ────────────────────────────────────────────────
    @FXML private Button logoutButton;
    @FXML private Label  seekerNameHeader;

    // ── Browse Jobs Tab ───────────────────────────────────────
    @FXML private TextField  searchTitleField;
    @FXML private TextField  searchCompanyField;
    @FXML private TextField  searchLocationField;
    @FXML private ComboBox<String> searchTypeCombo;
    @FXML private Button     applyButton;

    @FXML private TableView<Job>          jobsTable;
    @FXML private TableColumn<Job,String> jobTitleCol;
    @FXML private TableColumn<Job,String> jobCompanyCol;
    @FXML private TableColumn<Job,String> jobLocationCol;
    @FXML private TableColumn<Job,String> jobTypeCol;
    @FXML private TableColumn<Job,String> jobSalaryCol;

    // Job detail labels
    @FXML private Label detailTitleLabel;
    @FXML private Label detailCompanyLabel;
    @FXML private Label detailLocationLabel;
    @FXML private Label detailSalaryLabel;
    @FXML private Label detailTypeLabel;
    @FXML private Label detailExpLabel;
    @FXML private Label detailDeadlineLabel;
    @FXML private Label detailDescLabel;
    @FXML private Label detailReqLabel;

    // ── My Applications Tab ───────────────────────────────────
    @FXML private TableView<Application>          applicationsTable;
    @FXML private TableColumn<Application,Integer> appIdCol;
    @FXML private TableColumn<Application,String>  appJobCol;
    @FXML private TableColumn<Application,String>  appCompanyCol;
    @FXML private TableColumn<Application,String>  appDateCol;
    @FXML private TableColumn<Application,String>  appStatusCol;
    @FXML private TableColumn<Application,String>  appResumeCol;

    // ── Profile Tab ───────────────────────────────────────────
    @FXML private TextField profileNameField;
    @FXML private TextField profileEmailField;
    @FXML private TextField profilePhoneField;
    @FXML private TextField profileAddressField;
    @FXML private TextArea  profileEducationArea;
    @FXML private TextArea  profileSkillsArea;
    @FXML private TextArea  profileExpArea;
    @FXML private Label     resumePathLabel;

    // ── Change Password ───────────────────────────────────────
    @FXML private PasswordField oldPasswordField;
    @FXML private PasswordField newPasswordField;
    @FXML private PasswordField confirmPasswordField;

    // ─────────────────────────────────────────────────────────
    @FXML
    public void initialize() {
        // Set welcome name
        if (SessionManager.getCurrentUser() != null) {
            seekerNameHeader.setText("Welcome, " + SessionManager.getCurrentUser().getName() + "!");
        }

        // Set up job table columns
        jobTitleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        jobCompanyCol.setCellValueFactory(new PropertyValueFactory<>("company"));
        jobLocationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        jobTypeCol.setCellValueFactory(new PropertyValueFactory<>("jobType"));
        jobSalaryCol.setCellValueFactory(new PropertyValueFactory<>("salary"));

        // Set up applications table columns
        appIdCol.setCellValueFactory(new PropertyValueFactory<>("applicationId"));
        appJobCol.setCellValueFactory(new PropertyValueFactory<>("jobTitle"));
        appCompanyCol.setCellValueFactory(new PropertyValueFactory<>("company"));
        appDateCol.setCellValueFactory(new PropertyValueFactory<>("applicationDate"));
        appStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        appResumeCol.setCellValueFactory(new PropertyValueFactory<>("resumePath"));

        // Populate job type combo
        searchTypeCombo.setItems(FXCollections.observableArrayList(
                "", "Full-Time", "Part-Time", "Contract", "Internship", "Remote"
        ));

        // Listen for row selection to populate detail panel
        jobsTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, selectedJob) -> showJobDetails(selectedJob)
        );

        // Load initial data
        loadJobs();
        loadMyApplications();
        loadProfile();
    }

    // ── Browse & Search Jobs ──────────────────────────────────

    private void loadJobs() {
        List<Job> jobs = new JobDAO().getAllJobs();
        jobsTable.setItems(FXCollections.observableArrayList(jobs));
    }

    @FXML
    private void handleSearchJobs() {
        String title    = searchTitleField.getText().trim();
        String company  = searchCompanyField.getText().trim();
        String location = searchLocationField.getText().trim();
        String type     = searchTypeCombo.getValue() != null ? searchTypeCombo.getValue() : "";

        List<Job> results = new JobDAO().searchJobs(title, company, location, type);
        jobsTable.setItems(FXCollections.observableArrayList(results));
    }

    @FXML
    private void handleClearSearch() {
        searchTitleField.clear();
        searchCompanyField.clear();
        searchLocationField.clear();
        searchTypeCombo.setValue(null);
        loadJobs();
    }

    private void showJobDetails(Job job) {
        if (job == null) {
            detailTitleLabel.setText("Select a job to view details");
            detailCompanyLabel.setText("");
            detailLocationLabel.setText("");
            detailSalaryLabel.setText("");
            detailTypeLabel.setText("");
            detailExpLabel.setText("");
            detailDeadlineLabel.setText("");
            detailDescLabel.setText("");
            detailReqLabel.setText("");
            return;
        }
        detailTitleLabel.setText(job.getTitle());
        detailCompanyLabel.setText(job.getCompany());
        detailLocationLabel.setText(job.getLocation());
        detailSalaryLabel.setText(job.getSalary());
        detailTypeLabel.setText(job.getJobType());
        detailExpLabel.setText(job.getExperienceLevel());
        detailDeadlineLabel.setText(job.getDeadline() != null ? job.getDeadline().toString() : "");
        detailDescLabel.setText(job.getDescription());
        detailReqLabel.setText(job.getRequirements());
    }

    @FXML
    private void handleApplyJob() {
        Job selectedJob = jobsTable.getSelectionModel().getSelectedItem();
        if (selectedJob == null) {
            showError("No Job Selected", "Please select a job from the table before applying.");
            return;
        }
        int userId = Integer.parseInt(SessionManager.getCurrentUserId());
        ApplicationDAO appDAO = new ApplicationDAO();
        if (appDAO.isAlreadyApplied(selectedJob.getJobId(), userId)) {
            showInfo("Already Applied", "You have already applied for this job.");
            return;
        }
        // Get resume path from profile
        JobSeeker seeker = new UserDAO().getJobSeekerProfile(userId);
        String resumePath = (seeker != null && seeker.getResumePath() != null) ? seeker.getResumePath() : "";
        boolean success = appDAO.addApplication(selectedJob.getJobId(), userId, resumePath);
        if (success) {
            showInfo("Application Submitted", "You have successfully applied for: " + selectedJob.getTitle());
            loadMyApplications();
        } else {
            showError("Application Failed", "Could not submit your application. Please try again.");
        }
    }

    // ── My Applications ───────────────────────────────────────

    private void loadMyApplications() {
        int userId = Integer.parseInt(SessionManager.getCurrentUserId());
        List<Application> apps = new ApplicationDAO().getApplicationsBySeeker(userId);
        applicationsTable.setItems(FXCollections.observableArrayList(apps));
    }

    // ── Profile ───────────────────────────────────────────────

    private void loadProfile() {
        int userId = Integer.parseInt(SessionManager.getCurrentUserId());
        JobSeeker seeker = new UserDAO().getJobSeekerProfile(userId);
        if (seeker != null) {
            profileNameField.setText(seeker.getName() != null ? seeker.getName() : "");
            profileEmailField.setText(seeker.getEmail() != null ? seeker.getEmail() : "");
            profilePhoneField.setText(seeker.getPhone() != null ? seeker.getPhone() : "");
            profileAddressField.setText(seeker.getAddress() != null ? seeker.getAddress() : "");
            profileEducationArea.setText(seeker.getEducation() != null ? seeker.getEducation() : "");
            profileSkillsArea.setText(seeker.getSkills() != null ? seeker.getSkills() : "");
            profileExpArea.setText(seeker.getExperience() != null ? seeker.getExperience() : "");
            resumePathLabel.setText(
                    (seeker.getResumePath() != null && !seeker.getResumePath().isEmpty())
                            ? seeker.getResumePath() : "No resume uploaded");
        }
    }

    @FXML
    private void handleSaveProfile() {
        String name    = profileNameField.getText().trim();
        String email   = profileEmailField.getText().trim();
        String phone   = profilePhoneField.getText().trim();
        String address = profileAddressField.getText().trim();
        String edu     = profileEducationArea.getText().trim();
        String skills  = profileSkillsArea.getText().trim();
        String exp     = profileExpArea.getText().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            showError("Validation Error", "Full Name, Email, and Phone are required.");
            return;
        }

        int userId = Integer.parseInt(SessionManager.getCurrentUserId());
        JobSeeker seeker = new UserDAO().getJobSeekerProfile(userId);
        String currentResume = (seeker != null && seeker.getResumePath() != null) ? seeker.getResumePath() : "";

        JobSeeker updated = new JobSeeker();
        updated.setUserId(String.valueOf(userId));
        updated.setName(name);
        updated.setEmail(email);
        updated.setPhone(phone);
        updated.setAddress(address);
        updated.setEducation(edu);
        updated.setSkills(skills);
        updated.setExperience(exp);
        updated.setResumePath(currentResume);

        if (new UserDAO().updateJobSeekerProfile(updated)) {
            // Update session name
            SessionManager.getCurrentUser().setName(name);
            seekerNameHeader.setText("Welcome, " + name + "!");
            showInfo("Profile Saved", "Your profile has been updated successfully.");
        } else {
            showError("Save Failed", "Could not save your profile. Please try again.");
        }
    }

    @FXML
    private void handleUploadResume() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Select Resume PDF");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
        File file = fc.showOpenDialog(logoutButton.getScene().getWindow());
        if (file == null) return;

        try {
            File destFolder = new File("C:/JobPortal/resumes/");
            if (!destFolder.exists()) destFolder.mkdirs();
            File dest = new File(destFolder, file.getName());
            Files.copy(file.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

            int userId = Integer.parseInt(SessionManager.getCurrentUserId());
            JobSeeker seeker = new UserDAO().getJobSeekerProfile(userId);
            if (seeker == null) seeker = new JobSeeker();
            seeker.setUserId(String.valueOf(userId));
            seeker.setResumePath(dest.getAbsolutePath());

            // Keep existing fields
            if (seeker.getName() == null) seeker.setName(profileNameField.getText().trim());
            if (seeker.getEmail() == null) seeker.setEmail(profileEmailField.getText().trim());
            if (seeker.getPhone() == null) seeker.setPhone(profilePhoneField.getText().trim());
            if (seeker.getAddress() == null) seeker.setAddress(profileAddressField.getText().trim());
            if (seeker.getEducation() == null) seeker.setEducation(profileEducationArea.getText().trim());
            if (seeker.getSkills() == null) seeker.setSkills(profileSkillsArea.getText().trim());
            if (seeker.getExperience() == null) seeker.setExperience(profileExpArea.getText().trim());

            new UserDAO().updateJobSeekerProfile(seeker);
            resumePathLabel.setText(dest.getAbsolutePath());
            showInfo("Resume Uploaded", "Resume saved to: " + dest.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            showError("Upload Failed", e.getMessage());
        }
    }

    @FXML
    private void handleChangePassword() {
        String oldPwd  = oldPasswordField.getText();
        String newPwd  = newPasswordField.getText();
        String confPwd = confirmPasswordField.getText();

        if (oldPwd.isEmpty() || newPwd.isEmpty() || confPwd.isEmpty()) {
            showError("Validation Error", "All password fields are required.");
            return;
        }
        if (!newPwd.equals(confPwd)) {
            showError("Validation Error", "New password and confirm password do not match.");
            return;
        }
        if (newPwd.length() < 6) {
            showError("Validation Error", "New password must be at least 6 characters.");
            return;
        }

        int userId = Integer.parseInt(SessionManager.getCurrentUserId());
        boolean changed = new UserDAO().changePassword(userId, oldPwd, newPwd);
        if (changed) {
            oldPasswordField.clear();
            newPasswordField.clear();
            confirmPasswordField.clear();
            showInfo("Password Changed", "Your password has been updated successfully.");
        } else {
            showError("Change Failed", "Current password is incorrect. Please try again.");
        }
    }

    // ── Logout ────────────────────────────────────────────────
    @FXML
    private void handleLogout() {
        SessionManager.clearSession();
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/com.jobportal/Loginpage.fxml"));
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showError("Logout Error", e.getMessage());
        }
    }

    // ── Helpers ───────────────────────────────────────────────
    private void showInfo(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title); a.setHeaderText(null); a.setContentText(msg);
        a.showAndWait();
    }

    private void showError(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(title); a.setHeaderText(null); a.setContentText(msg);
        a.showAndWait();
    }
}
