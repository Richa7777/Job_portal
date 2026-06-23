package com.jobportal.dao;

import com.jobportal.model.Application;
import com.jobportal.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ApplicationDAO {

    public boolean addApplication(int jobId, int seekerId, String resumePath) {
        if (isAlreadyApplied(jobId, seekerId)) {
            System.err.println("Already applied to job ID: " + jobId);
            return false;
        }

        String sql = "INSERT INTO applications(job_id, job_seeker_id, status, application_date, resume_path) VALUES(?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ps.setInt(2, seekerId);
            ps.setString(3, "Pending");
            ps.setDate(4, new Date(System.currentTimeMillis()));
            ps.setString(5, resumePath);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isAlreadyApplied(int jobId, int seekerId) {
        String sql = "SELECT COUNT(*) FROM applications WHERE job_id = ? AND job_seeker_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ps.setInt(2, seekerId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Application> getApplicationsBySeeker(int seekerId) {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT a.application_id, a.job_id, a.job_seeker_id, a.status, a.application_date, a.resume_path, " +
                     "j.title AS job_title, j.company AS job_company " +
                     "FROM applications a " +
                     "JOIN jobs j ON a.job_id = j.job_id " +
                     "WHERE a.job_seeker_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, seekerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Application app = new Application();
                app.setApplicationId(rs.getInt("application_id"));
                app.setJobId(rs.getInt("job_id"));
                app.setJobSeekerId(rs.getInt("job_seeker_id"));
                app.setStatus(rs.getString("status"));
                Date appDate = rs.getDate("application_date");
                app.setApplicationDate(appDate != null ? appDate.toString() : "");
                app.setResumePath(rs.getString("resume_path"));
                app.setJobTitle(rs.getString("job_title"));
                app.setCompany(rs.getString("job_company"));
                list.add(app);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Application> getAllApplications() {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT a.application_id, a.job_id, a.job_seeker_id, a.status, a.application_date, a.resume_path, " +
                     "j.title AS job_title, j.company AS job_company, u.name AS seeker_name, u.email AS seeker_email " +
                     "FROM applications a " +
                     "JOIN jobs j ON a.job_id = j.job_id " +
                     "JOIN users u ON a.job_seeker_id = u.user_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Application app = new Application();
                app.setApplicationId(rs.getInt("application_id"));
                app.setJobId(rs.getInt("job_id"));
                app.setJobSeekerId(rs.getInt("job_seeker_id"));
                app.setStatus(rs.getString("status"));
                Date appDate = rs.getDate("application_date");
                app.setApplicationDate(appDate != null ? appDate.toString() : "");
                app.setResumePath(rs.getString("resume_path"));
                app.setJobTitle(rs.getString("job_title"));
                app.setCompany(rs.getString("job_company"));
                app.setSeekerName(rs.getString("seeker_name"));
                app.setSeekerEmail(rs.getString("seeker_email"));
                list.add(app);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateApplicationStatus(int applicationId, String status) {
        String sql = "UPDATE applications SET status = ? WHERE application_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, applicationId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public Map<String, Integer> getStatistics() {
        Map<String, Integer> stats = new HashMap<>();

        String sqlUsers = "SELECT COUNT(*) FROM users WHERE role = 'JobSeeker'";
        String sqlJobs = "SELECT COUNT(*) FROM jobs";
        String sqlApps = "SELECT COUNT(*) FROM applications";
        String sqlAccepted = "SELECT COUNT(*) FROM applications WHERE status = 'Accepted'";
        String sqlRejected = "SELECT COUNT(*) FROM applications WHERE status = 'Rejected'";

        try (Connection conn = DatabaseConnection.getConnection()) {

            try (PreparedStatement ps = conn.prepareStatement(sqlUsers);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) stats.put("totalUsers", rs.getInt(1));
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlJobs);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) stats.put("totalJobs", rs.getInt(1));
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlApps);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) stats.put("totalApplications", rs.getInt(1));
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlAccepted);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) stats.put("acceptedApplications", rs.getInt(1));
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlRejected);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) stats.put("rejectedApplications", rs.getInt(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return stats;
    }
}