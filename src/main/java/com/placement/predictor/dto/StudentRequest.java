package com.placement.predictor.dto;

import java.util.List;

public class StudentRequest {
    private String email;
    private double cgpa;
    private int internships;
    private int projects;
    private int backlogs;
    private List<String> skills;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    public int getInternships() { return internships; }
    public void setInternships(int internships) { this.internships = internships; }

    public int getProjects() { return projects; }
    public void setProjects(int projects) { this.projects = projects; }

    public int getBacklogs() { return backlogs; }
    public void setBacklogs(int backlogs) { this.backlogs = backlogs; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
}