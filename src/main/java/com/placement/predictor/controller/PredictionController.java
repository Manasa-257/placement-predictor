package com.placement.predictor.controller;

import com.placement.predictor.dto.PredictionResult;
import com.placement.predictor.ml.PlacementMLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prediction")
public class PredictionController {

    @Autowired
    private PlacementMLService mlService;

    @GetMapping("/{email}")
    public PredictionResult predict(@PathVariable String email) {
        return mlService.predict(email);
    }
}