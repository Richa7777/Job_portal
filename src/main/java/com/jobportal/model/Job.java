package com.jobportal.model;

public class Job {

    private int jobId;
    private String title;
    private String company;
    private String location;
    private String salary;
    private String description;
    private String jobType;
    private String experienceLevel;
    private String requirements;
    private String deadline;
    private int postedBy;

    // Constructors
    public Job(int jobId, String title, String company, String location, String salary, 
               String description, String jobType, String experienceLevel, 
               String requirements, String deadline, int postedBy) {
        this.jobId = jobId;
        this.title = title;
        this.company = company;
        this.location = location;
        this.salary = salary;
        this.description = description;
        this.jobType = jobType;
        this.experienceLevel = experienceLevel;
        this.requirements = requirements;
        this.deadline = deadline;
        this.postedBy = postedBy;
    }

    public Job(String title, String company, String location, String salary, 
               String description, String jobType, String experienceLevel, 
               String requirements, String deadline, int postedBy) {
        this.title = title;
        this.company = company;
        this.location = location;
        this.salary = salary;
        this.description = description;
        this.jobType = jobType;
        this.experienceLevel = experienceLevel;
        this.requirements = requirements;
        this.deadline = deadline;
        this.postedBy = postedBy;
    }

    // Compatibility constructor
    public Job(String title, String company, String location,
               String salary, String description, String employerId) {
        this.title = title;
        this.company = company;
        this.location = location;
        this.salary = salary;
        this.description = description;
        try {
            this.postedBy = Integer.parseInt(employerId);
        } catch (NumberFormatException e) {
            this.postedBy = 0;
        }
    }

    public Job() {}

    // --- Getters ---
    public int getJobId() { return jobId; }
    public String getTitle() { return title; }
    public String getCompany() { return company; }
    public String getLocation() { return location; }
    public String getSalary() { return salary; }
    public String getDescription() { return description; }
    public String getJobType() { return jobType; }
    public String getExperienceLevel() { return experienceLevel; }
    public String getRequirements() { return requirements; }
    public String getDeadline() { return deadline; }
    public int getPostedBy() { return postedBy; }

    // --- Setters ---
    public void setJobId(int jobId) { this.jobId = jobId; }
    public void setTitle(String title) { this.title = title; }
    public void setCompany(String company) { this.company = company; }
    public void setLocation(String location) { this.location = location; }
    public void setSalary(String salary) { this.salary = salary; }
    public void setDescription(String description) { this.description = description; }
    public void setJobType(String jobType) { this.jobType = jobType; }
    public void setExperienceLevel(String experienceLevel) { this.experienceLevel = experienceLevel; }
    public void setRequirements(String requirements) { this.requirements = requirements; }
    public void setDeadline(String deadline) { this.deadline = deadline; }
    public void setPostedBy(int postedBy) { this.postedBy = postedBy; }

    @Override
    public String toString() {
        return title + " @ " + company;
    }
}