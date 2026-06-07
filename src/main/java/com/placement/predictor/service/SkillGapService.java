package com.placement.predictor.service;

import com.placement.predictor.dto.SkillGapResult;
import com.placement.predictor.model.RequiredSkill;
import com.placement.predictor.model.Skill;
import com.placement.predictor.repository.RequiredSkillRepository;
import com.placement.predictor.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SkillGapService {

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private RequiredSkillRepository requiredSkillRepository;

    public SkillGapResult analyzeSkillGap(String email, String companyTier) {
        // Get student skills
        List<Skill> studentSkills = skillRepository.findByEmail(email);
        List<String> yourSkills = studentSkills.stream()
                .map(s -> s.getSkillName().toLowerCase())
                .collect(Collectors.toList());

        // Get required skills for company tier
        List<RequiredSkill> required = requiredSkillRepository
                .findByCompanyTier(companyTier);
        List<String> requiredSkills = required.stream()
                .map(s -> s.getSkillName().toLowerCase())
                .collect(Collectors.toList());

        // Find missing skills
        List<String> missingSkills = new ArrayList<>();
        for (String req : requiredSkills) {
            if (!yourSkills.contains(req)) {
                missingSkills.add(req);
            }
        }

        // Calculate readiness
        int totalRequired = requiredSkills.size();
        int matched = totalRequired - missingSkills.size();
        double percentage = totalRequired == 0 ? 100 :
                ((double) matched / totalRequired) * 100;

        String readiness;
        if (percentage >= 80) readiness = "READY ✅ (" + (int)percentage + "%)";
        else if (percentage >= 50) readiness = "PARTIALLY READY ⚠️ (" + (int)percentage + "%)";
        else readiness = "NOT READY ❌ (" + (int)percentage + "%)";

        return new SkillGapResult(
                companyTier,
                studentSkills.stream().map(Skill::getSkillName).collect(Collectors.toList()),
                required.stream().map(RequiredSkill::getSkillName).collect(Collectors.toList()),
                missingSkills,
                readiness
        );
    }
}