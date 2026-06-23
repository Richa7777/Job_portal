package com.jobportal.model;

/**
 * Represents a Job Seeker.
 * Extends User and adds skills, experience, education, address, and resume path.
 */
public class JobSeeker extends User {

    private String skills;
    private String experience;
    private String education;
    private String address;
    private String resumePath;

    // Constructors
    public JobSeeker(String userId, String name, String email,
                     String password, String phone,
                     String skills, String experience, String education) {
        super(userId, name, email, password, phone);
        this.skills     = skills;
        this.experience = experience;
        this.education  = education;
    }

    public JobSeeker(String userId, String name, String email,
                     String password, String phone, String status,
                     String skills, String experience, String education,
                     String address, String resumePath) {
        super(userId, name, email, password, phone, status);
        this.skills     = skills;
        this.experience = experience;
        this.education  = education;
        this.address    = address;
        this.resumePath = resumePath;
    }

    public JobSeeker() {
        super();
    }

    @Override
    public String getRole() { return "JOBSEEKER"; }

    // --- Getters ---
    public String getSkills()     { return skills; }
    public String getExperience() { return experience; }
    public String getEducation()  { return education; }
    public String getAddress()    { return address; }
    public String getResumePath() { return resumePath; }

    // --- Setters ---
    public void setSkills(String skills)         { this.skills     = skills; }
    public void setExperience(String experience) { this.experience = experience; }
    public void setEducation(String education)   { this.education  = education; }
    public void setAddress(String address)       { this.address    = address; }
    public void setResumePath(String resumePath) { this.resumePath = resumePath; }
}
