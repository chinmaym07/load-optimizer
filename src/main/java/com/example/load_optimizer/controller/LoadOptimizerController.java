package com.example.load_optimizer.controller;

import com.example.load_optimizer.dtos.OptimalCombinationReqDto;
import com.example.load_optimizer.dtos.OptimizationResult;
import com.example.load_optimizer.service.LoadOptimizerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/load-optimizer/")
public class LoadOptimizerController {
    @Autowired
    private LoadOptimizerService loadOptimizerService;

    @PostMapping("/optimize")
    public OptimizationResult getOptimizeCombinationOfLoadForATruck(@Valid @RequestBody OptimalCombinationReqDto optimalCombinationReqDto) {
        return loadOptimizerService.optimizeLoadCombinationForTruck(optimalCombinationReqDto);
    }
}
