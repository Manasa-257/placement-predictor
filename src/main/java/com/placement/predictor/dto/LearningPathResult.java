package com.placement.predictor.dto;

import com.placement.predictor.model.Course;
import java.util.List;
import java.util.Map;

public class LearningPathResult {

    private String email;
    private String companyTier;
    private List<String> missingSkills;
    private Map<String, List<Course>> recommendedCourses;

    public LearningPathResult(String email,
                              String companyTier,
                              List<String> missingSkills,
                              Map<String, List<Course>> recommendedCourses) {
        this.email = email;
        this.companyTier = companyTier;
        this.missingSkills = missingSkills;
        this.recommendedCourses = recommendedCourses;
    }

    public String getEmail() { return email; }
    public String getCompanyTier() { return companyTier; }
    public List<String> getMissingSkills() { return missingSkills; }
    public Map<String, List<Course>> getRecommendedCourses() { return recommendedCourses; }
}