package com.example.rewards_program.model;

import java.util.List;

public class RewardResponse {

    private String customerId;
    private List<MonthlyReward> monthlyRewards;
    private int totalPoints;

    public RewardResponse(String customerId, List<MonthlyReward> monthlyRewards, int totalPoints) {
        this.customerId = customerId;
        this.monthlyRewards = monthlyRewards;
        this.totalPoints = totalPoints;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<MonthlyReward> getMonthlyRewards() {
        return monthlyRewards;
    }

    public int getTotalPoints() {
        return totalPoints;
    }
}