package com.placement.predictor.model;

import jakarta.persistence.*;

@Entity
@Table(name = "required_skills")
public class RequiredSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String companyTier;

    @Column(nullable = false)
    private String skillName;

    public RequiredSkill() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCompanyTier() { return companyTier; }
    public void setCompanyTier(String companyTier) { this.companyTier = companyTier; }

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }
}