package com.example.rewards_program.controller;


import com.example.rewards_program.model.RewardResponse;
import com.example.rewards_program.service.RewardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private final RewardService service;

    public RewardController(RewardService service) {
        this.service = service;
    }

    @GetMapping
    public List<RewardResponse> getRewards() {
        return service.calculateRewards();
    }
}