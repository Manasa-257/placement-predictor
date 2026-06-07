package com.placement.predictor.controller;

import com.placement.predictor.dto.SkillGapResult;
import com.placement.predictor.service.SkillGapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/skillgap")
public class SkillGapController {

    @Autowired
    private SkillGapService skillGapService;

    @GetMapping("/{email}/{companyTier}")
    public SkillGapResult analyzeGap(
            @PathVariable String email,
            @PathVariable String companyTier) {
        return skillGapService.analyzeSkillGap(email, companyTier);
    }
}