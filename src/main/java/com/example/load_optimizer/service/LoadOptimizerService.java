package com.example.load_optimizer.service;

import com.example.load_optimizer.dtos.OptimalCombinationReqDto;
import com.example.load_optimizer.dtos.OptimizationResult;

public interface LoadOptimizerService {
    OptimizationResult optimizeLoadCombinationForTruck(OptimalCombinationReqDto optimalCombinationDto);
}
