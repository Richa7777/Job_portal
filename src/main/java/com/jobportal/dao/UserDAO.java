package com.jobportal.dao;

import com.jobportal.model.Admin;
import com.jobportal.model.JobSeeker;
import com.jobportal.model.User;
import com.jobportal.util.DatabaseConnection;
import com.jobportal.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public boolean registerUser(String name, String email, String password, String phone) {
        if (isEmailExists(email)) {
            System.err.println("Email already exists: " + email);
            return false;
        }

        String sql = "INSERT INTO users(name, email, password, phone, role, status) VALUES(?, ?, ?, ?, ?, ?)";
        String hashedPassword = PasswordUtil.hashPassword(password);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, hashedPassword);
            ps.setString(4, phone);
            ps.setString(5, "JobSeeker");
            ps.setString(6, "Active");

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isEmailExists(String email) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isEmailExistsForOtherUser(String email, int userId) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ? AND user_id != ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public User getUserByEmailAndPassword(String email, String password) {
        String sql = "SELECT user_id, name, email, password, phone, role, status FROM users WHERE email = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String fetchedPassword = rs.getString("password");
                String status = rs.getString("status");

                // Check password hash
                if (!PasswordUtil.checkPassword(password, fetchedPassword)) {
                    System.err.println("Password mismatch");
                    return null;
                }

                String userId = String.valueOf(rs.getInt("user_id"));
                String name = rs.getString("name");
                String fetchedEmail = rs.getString("email");
                String phone = rs.getString("phone");
                String role = rs.getString("role");

                User user = null;
                if ("Admin".equalsIgnoreCase(role)) {
                    user = new Admin(userId, name, fetchedEmail, fetchedPassword, phone);
                } else {
                    user = new JobSeeker(userId, name, fetchedEmail, fetchedPassword, phone, "", "", "");
                }
                user.setStatus(status);
                return user;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String role = rs.getString("role");
                String userId = String.valueOf(rs.getInt("user_id"));
                String name = rs.getString("name");
                String email = rs.getString("email");
                String password = rs.getString("password");
                String phone = rs.getString("phone");
                String status = rs.getString("status");

                User user;
                if ("Admin".equalsIgnoreCase(role)) {
                    user = new Admin(userId, name, email, password, phone);
                } else {
                    user = new JobSeeker(userId, name, email, password, phone, "", "", "");
                }
                user.setStatus(status);
                users.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }

    public boolean addUser(User user) {
        if (isEmailExists(user.getEmail())) {
            return false;
        }
        String sql = "INSERT INTO users(name, email, password, phone, role, status) VALUES(?, ?, ?, ?, ?, ?)";
        String hashedPassword = PasswordUtil.hashPassword(user.getPassword());
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, hashedPassword);
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getRole());
            ps.setString(6, user.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateUser(User user) {
        boolean updatePassword = user.getPassword() != null && !user.getPassword().isEmpty() && user.getPassword().length() < 40;

        String sql;
        if (updatePassword) {
            sql = "UPDATE users SET name = ?, email = ?, password = ?, phone = ?, role = ?, status = ? WHERE user_id = ?";
        } else {
            sql = "UPDATE users SET name = ?, email = ?, phone = ?, role = ?, status = ? WHERE user_id = ?";
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            if (updatePassword) {
                ps.setString(3, PasswordUtil.hashPassword(user.getPassword()));
                ps.setString(4, user.getPhone());
                ps.setString(5, user.getRole());
                ps.setString(6, user.getStatus());
                ps.setInt(7, Integer.parseInt(user.getUserId()));
            } else {
                ps.setString(3, user.getPhone());
                ps.setString(4, user.getRole());
                ps.setString(5, user.getStatus());
                ps.setInt(6, Integer.parseInt(user.getUserId()));
            }
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteUser(int userId) {
        String sql = "DELETE FROM users WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateUserStatus(int userId, String status) {
        String sql = "UPDATE users SET status = ? WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public JobSeeker getJobSeekerProfile(int seekerId) {
        String sqlUser = "SELECT * FROM users WHERE user_id = ?";
        String sqlResume = "SELECT * FROM resume WHERE job_seeker_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement psUser = conn.prepareStatement(sqlUser)) {

            psUser.setInt(1, seekerId);
            try (ResultSet rsUser = psUser.executeQuery()) {
                if (rsUser.next()) {
                    JobSeeker seeker = new JobSeeker();
                    seeker.setUserId(String.valueOf(seekerId));
                    seeker.setName(rsUser.getString("name"));
                    seeker.setEmail(rsUser.getString("email"));
                    seeker.setPassword(rsUser.getString("password"));
                    seeker.setPhone(rsUser.getString("phone"));
                    seeker.setStatus(rsUser.getString("status"));

                    try (PreparedStatement psResume = conn.prepareStatement(sqlResume)) {
                        psResume.setInt(1, seekerId);
                        try (ResultSet rsResume = psResume.executeQuery()) {
                            if (rsResume.next()) {
                                seeker.setSkills(rsResume.getString("skills"));
                                seeker.setExperience(rsResume.getString("experience"));
                                seeker.setEducation(rsResume.getString("education"));
                                seeker.setAddress(rsResume.getString("address"));
                                seeker.setResumePath(rsResume.getString("resume_path"));
                            } else {
                                seeker.setSkills("");
                                seeker.setExperience("");
                                seeker.setEducation("");
                                seeker.setAddress("");
                                seeker.setResumePath("");
                            }
                        }
                    }
                    return seeker;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateJobSeekerProfile(JobSeeker seeker) {
        String sqlUser = "UPDATE users SET name = ?, email = ?, phone = ? WHERE user_id = ?";
        String sqlResume = "INSERT INTO resume (job_seeker_id, address, education, skills, experience, resume_path) " +
                           "VALUES (?, ?, ?, ?, ?, ?) " +
                           "ON DUPLICATE KEY UPDATE address = ?, education = ?, skills = ?, experience = ?, resume_path = ?";

        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement psUser = conn.prepareStatement(sqlUser)) {
                psUser.setString(1, seeker.getName());
                psUser.setString(2, seeker.getEmail());
                psUser.setString(3, seeker.getPhone());
                psUser.setInt(4, Integer.parseInt(seeker.getUserId()));
                psUser.executeUpdate();
            }

            try (PreparedStatement psResume = conn.prepareStatement(sqlResume)) {
                int seekerId = Integer.parseInt(seeker.getUserId());
                psResume.setInt(1, seekerId);
                psResume.setString(2, seeker.getAddress());
                psResume.setString(3, seeker.getEducation());
                psResume.setString(4, seeker.getSkills());
                psResume.setString(5, seeker.getExperience());
                psResume.setString(6, seeker.getResumePath());

                psResume.setString(7, seeker.getAddress());
                psResume.setString(8, seeker.getEducation());
                psResume.setString(9, seeker.getSkills());
                psResume.setString(10, seeker.getExperience());
                psResume.setString(11, seeker.getResumePath());

                psResume.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }

    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        String sqlSelect = "SELECT password FROM users WHERE user_id = ?";
        String sqlUpdate = "UPDATE users SET password = ? WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement psSelect = conn.prepareStatement(sqlSelect)) {

            psSelect.setInt(1, userId);
            try (ResultSet rs = psSelect.executeQuery()) {
                if (rs.next()) {
                    String currentHashed = rs.getString("password");
                    if (PasswordUtil.checkPassword(oldPassword, currentHashed)) {
                        try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate)) {
                            psUpdate.setString(1, PasswordUtil.hashPassword(newPassword));
                            psUpdate.setInt(2, userId);
                            return psUpdate.executeUpdate() > 0;
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}