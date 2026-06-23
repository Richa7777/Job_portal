package com.jobportal.model;

/**
 * Represents a Resume belonging to a JobSeeker.
 * Linked to a JobSeeker by seekerId.
 */
public class Resume {

    private String resumeId;
    private String seekerId;     // links to JobSeeker's userId
    private String summary;      // short personal statement
    private String skills;       // comma-separated list e.g. "Java, SQL, JavaFX"
    private String experience;   // work history description
    private String education;    // degree / school details
    private String certifications; // any extra certifications
    private String createdDate;

    // Constructor
    public Resume(String resumeId, String seekerId, String summary,
                  String skills, String experience, String education,
                  String certifications, String createdDate) {
        this.resumeId       = resumeId;
        this.seekerId       = seekerId;
        this.summary        = summary;
        this.skills         = skills;
        this.experience     = experience;
        this.education      = education;
        this.certifications = certifications;
        this.createdDate    = createdDate;
    }

    // --- Getters ---
    public String getResumeId() {
        return resumeId;
    }
    public String getSeekerId() {
        return seekerId;
    }
    public String getSummary() {
        return summary;
    }
    public String getSkills() {
        return skills;
    }
    public String getExperience() {
        return experience;
    }
    public String getEducation() {
        return education;
    }
    public String getCertifications() {
        return certifications;
    }
    public String getCreatedDate() {
        return createdDate;
    }

    // --- Setters ---
    public void setResumeId(String resumeId) {
        this.resumeId = resumeId;
    }

    public void setSeekerId(String seekerId) {
        this.seekerId = seekerId;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public void setCertifications(String certifications) {
        this.certifications = certifications;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate  = createdDate;
    }

    @Override
    public String toString() {
        return "Resume of seeker: " + seekerId;
    }
}
