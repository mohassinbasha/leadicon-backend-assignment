package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Transaction;
import com.example.demo.store.RuleStore;

@Service
public class RuleEngineService {

    private final RuleStore ruleStore;

    public RuleEngineService(RuleStore ruleStore) {
        this.ruleStore = ruleStore;
    }

    public List<Transaction> validate(List<Transaction> transactions) {

        for (Transaction tx : transactions) {
            // Simple rule example
            if (tx.getAmount() > 1000 && "credit".equalsIgnoreCase(tx.getType())) {
                tx.setValid(true);
            } else {
                tx.setValid(false);
            }
        }
        return transactions;
    }
}
