package com.placement.predictor.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private double cgpa;

    @Column(nullable = false)
    private int internships;

    @Column(nullable = false)
    private int projects;

    @Column(nullable = false)
    private int backlogs;

    public Student() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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
}