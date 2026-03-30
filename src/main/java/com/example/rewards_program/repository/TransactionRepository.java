package com.example.rewards_program.repository;

import com.example.rewards_program.model.Transaction;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Repository
public class TransactionRepository {

    public List<Transaction> getAllTransactions() {
        return Arrays.asList(
                new Transaction("C1", 120, LocalDate.now().minusMonths(1)),
                new Transaction("C1", 75, LocalDate.now().minusMonths(2)),
                new Transaction("C1", 200, LocalDate.now()),

                new Transaction("C2", 50, LocalDate.now()),
                new Transaction("C2", 130, LocalDate.now().minusMonths(1)),
                new Transaction("C2", 90, LocalDate.now().minusMonths(2))
        );
    }
}