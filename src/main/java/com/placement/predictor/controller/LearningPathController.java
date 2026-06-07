package com.placement.predictor.controller;

import com.placement.predictor.dto.LearningPathResult;
import com.placement.predictor.service.LearningPathService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/learning")
public class LearningPathController {

    @Autowired
    private LearningPathService learningPathService;

    @GetMapping("/{email}/{companyTier}")
    public LearningPathResult getRecommendations(
            @PathVariable String email,
            @PathVariable String companyTier) {
        return learningPathService.getRecommendations(email, companyTier);
    }
}