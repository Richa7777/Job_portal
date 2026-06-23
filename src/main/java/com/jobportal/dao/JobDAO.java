package com.jobportal.dao;

import com.jobportal.model.Job;
import com.jobportal.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    public boolean postJob(Job job) {
        String sql = "INSERT INTO jobs (title, company, location, salary, description, job_type, experience_level, requirements, deadline, posted_by) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getCompany());
            ps.setString(3, job.getLocation());
            ps.setString(4, job.getSalary());
            ps.setString(5, job.getDescription());
            ps.setString(6, job.getJobType());
            ps.setString(7, job.getExperienceLevel());
            ps.setString(8, job.getRequirements());
            ps.setDate(9, job.getDeadline() != null ? Date.valueOf(job.getDeadline()) : null);
            ps.setInt(10, job.getPostedBy());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateJob(Job job) {
        String sql = "UPDATE jobs SET title = ?, company = ?, location = ?, salary = ?, description = ?, job_type = ?, experience_level = ?, requirements = ?, deadline = ?, posted_by = ? WHERE job_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getCompany());
            ps.setString(3, job.getLocation());
            ps.setString(4, job.getSalary());
            ps.setString(5, job.getDescription());
            ps.setString(6, job.getJobType());
            ps.setString(7, job.getExperienceLevel());
            ps.setString(8, job.getRequirements());
            ps.setDate(9, job.getDeadline() != null ? Date.valueOf(job.getDeadline()) : null);
            ps.setInt(10, job.getPostedBy());
            ps.setInt(11, job.getJobId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteJob(int jobId) {
        String sql = "DELETE FROM jobs WHERE job_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Job> getAllJobs() {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Date deadlineDate = rs.getDate("deadline");
                String deadlineStr = deadlineDate != null ? deadlineDate.toString() : "";
                Job job = new Job(
                        rs.getInt("job_id"),
                        rs.getString("title"),
                        rs.getString("company"),
                        rs.getString("location"),
                        rs.getString("salary"),
                        rs.getString("description"),
                        rs.getString("job_type"),
                        rs.getString("experience_level"),
                        rs.getString("requirements"),
                        deadlineStr,
                        rs.getInt("posted_by")
                );
                jobs.add(job);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return jobs;
    }

    public List<Job> searchJobs(String title, String company, String location, String category) {
        List<Job> jobs = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM jobs WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (title != null && !title.trim().isEmpty()) {
            sql.append(" AND title LIKE ?");
            params.add("%" + title.trim() + "%");
        }
        if (company != null && !company.trim().isEmpty()) {
            sql.append(" AND company LIKE ?");
            params.add("%" + company.trim() + "%");
        }
        if (location != null && !location.trim().isEmpty()) {
            sql.append(" AND location LIKE ?");
            params.add("%" + location.trim() + "%");
        }
        if (category != null && !category.trim().isEmpty()) {
            sql.append(" AND job_type LIKE ?");
            params.add("%" + category.trim() + "%");
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Date deadlineDate = rs.getDate("deadline");
                String deadlineStr = deadlineDate != null ? deadlineDate.toString() : "";
                Job job = new Job(
                        rs.getInt("job_id"),
                        rs.getString("title"),
                        rs.getString("company"),
                        rs.getString("location"),
                        rs.getString("salary"),
                        rs.getString("description"),
                        rs.getString("job_type"),
                        rs.getString("experience_level"),
                        rs.getString("requirements"),
                        deadlineStr,
                        rs.getInt("posted_by")
                );
                jobs.add(job);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return jobs;
    }

    public List<Job> getJobsByPostedBy(int postedBy) {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs WHERE posted_by = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, postedBy);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Date deadlineDate = rs.getDate("deadline");
                String deadlineStr = deadlineDate != null ? deadlineDate.toString() : "";
                Job job = new Job(
                        rs.getInt("job_id"),
                        rs.getString("title"),
                        rs.getString("company"),
                        rs.getString("location"),
                        rs.getString("salary"),
                        rs.getString("description"),
                        rs.getString("job_type"),
                        rs.getString("experience_level"),
                        rs.getString("requirements"),
                        deadlineStr,
                        rs.getInt("posted_by")
                );
                jobs.add(job);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return jobs;
    }
}