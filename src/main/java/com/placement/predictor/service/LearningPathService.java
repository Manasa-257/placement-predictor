package com.placement.predictor.service;

import com.placement.predictor.dto.LearningPathResult;
import com.placement.predictor.dto.SkillGapResult;
import com.placement.predictor.model.Course;
import com.placement.predictor.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LearningPathService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private SkillGapService skillGapService;

    public LearningPathResult getRecommendations(String email, String companyTier) {
        // Get skill gaps
        SkillGapResult gap = skillGapService.analyzeSkillGap(email, companyTier);
        List<String> missingSkills = gap.getMissingSkills();

        // Find courses for each missing skill
        Map<String, List<Course>> recommendedCourses = new HashMap<>();
        for (String skill : missingSkills) {
            List<Course> courses = courseRepository.findBySkillNameIgnoreCase(skill);
            if (!courses.isEmpty()) {
                recommendedCourses.put(skill, courses);
            }
        }

        return new LearningPathResult(email, companyTier, missingSkills, recommendedCourses);
    }
}