package com.example.demo.store;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class RuleStore {

    private final List<String> rules = new ArrayList<>();

    public void addRules(List<String> newRules) {
        rules.addAll(newRules);
    }

    public List<String> getRules() {
        return rules;
    }
}
