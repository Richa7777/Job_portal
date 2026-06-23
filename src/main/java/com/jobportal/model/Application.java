package com.jobportal.model;

public class Application {

    private int applicationId;
    private int jobId;
    private int jobSeekerId;
    private String status;
    private String applicationDate;
    private String resumePath;
    
    // Joined fields for easy display
    private String jobTitle;
    private String company;
    private String seekerName;
    private String seekerEmail;

    public Application() {
    }

    public Application(int applicationId, int jobId, int jobSeekerId, String status) {
        this.applicationId = applicationId;
        this.jobId = jobId;
        this.jobSeekerId = jobSeekerId;
        this.status = status;
    }

    public Application(int applicationId, int jobId, int jobSeekerId, String status, 
                       String applicationDate, String resumePath, String jobTitle, 
                       String company, String seekerName, String seekerEmail) {
        this.applicationId = applicationId;
        this.jobId = jobId;
        this.jobSeekerId = jobSeekerId;
        this.status = status;
        this.applicationDate = applicationDate;
        this.resumePath = resumePath;
        this.jobTitle = jobTitle;
        this.company = company;
        this.seekerName = seekerName;
        this.seekerEmail = seekerEmail;
    }

    // --- Getters ---
    public int getApplicationId() { return applicationId; }
    public int getJobId() { return jobId; }
    public int getJobSeekerId() { return jobSeekerId; }
    public String getStatus() { return status; }
    public String getApplicationDate() { return applicationDate; }
    public String getResumePath() { return resumePath; }
    public String getJobTitle() { return jobTitle; }
    public String getCompany() { return company; }
    public String getSeekerName() { return seekerName; }
    public String getSeekerEmail() { return seekerEmail; }

    // --- Setters ---
    public void setApplicationId(int applicationId) { this.applicationId = applicationId; }
    public void setJobId(int jobId) { this.jobId = jobId; }
    public void setJobSeekerId(int jobSeekerId) { this.jobSeekerId = jobSeekerId; }
    public void setStatus(String status) { this.status = status; }
    public void setApplicationDate(String applicationDate) { this.applicationDate = applicationDate; }
    public void setResumePath(String resumePath) { this.resumePath = resumePath; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public void setCompany(String company) { this.company = company; }
    public void setSeekerName(String seekerName) { this.seekerName = seekerName; }
    public void setSeekerEmail(String seekerEmail) { this.seekerEmail = seekerEmail; }
}
