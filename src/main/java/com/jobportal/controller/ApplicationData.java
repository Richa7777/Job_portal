package com.jobportal.controller;

public class ApplicationData {

    private final String jobTitle;
    private final String applicantName;
    private final String applicantEmail;
    private final String status;
    private final String applicationDate;

    public ApplicationData(String jobTitle,
                           String applicantName,
                           String applicantEmail,
                           String status,
                           String applicationDate) {
        this.jobTitle = jobTitle;
        this.applicantName = applicantName;
        this.applicantEmail = applicantEmail;
        this.status = status;
        this.applicationDate = applicationDate;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public String getApplicantEmail() {
        return applicantEmail;
    }

    public String getStatus() {
        return status;
    }

    public String getApplicationDate() {
        return applicationDate;
    }
}