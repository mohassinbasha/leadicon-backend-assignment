package com.example.demo.controller;

import com.example.demo.model.Transaction;
import com.example.demo.service.RuleEngineService;
import com.example.demo.store.RuleStore;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RuleController {

    private final RuleEngineService service;
    private final RuleStore ruleStore;

    public RuleController(RuleEngineService service, RuleStore ruleStore) {
        this.service = service;
        this.ruleStore = ruleStore;
    }

    @PostMapping("/rules")
    public String addRules(@RequestBody List<String> rules) {
        ruleStore.addRules(rules);
        return "Rules added successfully";
    }

    @GetMapping("/rules")
    public List<String> getRules() {
        return ruleStore.getRules();
    }

    @PostMapping("/validate")
    public List<Transaction> validate(@RequestBody List<Transaction> transactions) {
        return service.validate(transactions);
    }
}
