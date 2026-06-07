package com.placement.predictor.dto;

import java.util.List;

public class SkillGapResult {

    private String companyTier;
    private List<String> yourSkills;
    private List<String> requiredSkills;
    private List<String> missingSkills;
    private String readinessLevel;

    public SkillGapResult(String companyTier,
                          List<String> yourSkills,
                          List<String> requiredSkills,
                          List<String> missingSkills,
                          String readinessLevel) {
        this.companyTier = companyTier;
        this.yourSkills = yourSkills;
        this.requiredSkills = requiredSkills;
        this.missingSkills = missingSkills;
        this.readinessLevel = readinessLevel;
    }

    public String getCompanyTier() { return companyTier; }
    public List<String> getYourSkills() { return yourSkills; }
    public List<String> getRequiredSkills() { return requiredSkills; }
    public List<String> getMissingSkills() { return missingSkills; }
    public String getReadinessLevel() { return readinessLevel; }
}