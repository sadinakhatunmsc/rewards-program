package com.example.rewards_program.service;

import com.example.rewards_program.model.MonthlyReward;
import com.example.rewards_program.model.RewardResponse;
import com.example.rewards_program.model.Transaction;
import com.example.rewards_program.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RewardService {

    private final TransactionRepository repository;

    public RewardService(TransactionRepository repository) {
        this.repository = repository;
    }

    public List<RewardResponse> calculateRewards() {

        List<Transaction> transactions = repository.getAllTransactions();

        Map<String, List<Transaction>> groupedByCustomer =
                transactions.stream().collect(Collectors.groupingBy(Transaction::getCustomerId));

        List<RewardResponse> responseList = new ArrayList<>();

        for (String customerId : groupedByCustomer.keySet()) {

            Map<Month, Integer> monthlyPoints = new HashMap<>();

            for (Transaction t : groupedByCustomer.get(customerId)) {

                int points = calculatePoints(t.getAmount());
                Month month = t.getDate().getMonth();

                monthlyPoints.put(month,
                        monthlyPoints.getOrDefault(month, 0) + points);
            }

            List<MonthlyReward> monthlyRewards = monthlyPoints.entrySet()
                    .stream()
                    .map(e -> new MonthlyReward(e.getKey().toString(), e.getValue()))
                    .collect(Collectors.toList());

            int total = monthlyPoints.values().stream().mapToInt(Integer::intValue).sum();

            responseList.add(new RewardResponse(customerId, monthlyRewards, total));
        }

        return responseList;
    }

    private int calculatePoints(double amount) {

        int points = 0;

        if (amount > 100) {
            points += (amount - 100) * 2;
            points += 50;
        } else if (amount > 50) {
            points += (amount - 50);
        }

        return points;
    }
}