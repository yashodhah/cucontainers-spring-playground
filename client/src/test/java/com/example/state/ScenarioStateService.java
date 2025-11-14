package com.example.state;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ScenarioStateService {
    private final ScenarioStateRepository repository;

    public ScenarioStateService(ScenarioStateRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void recordStatus(String scenarioName, String status) {
        repository.save(new ScenarioState(scenarioName, status));
    }

    @Transactional(readOnly = true)
    public long count(String scenarioName) {
        return repository.countByScenarioName(scenarioName);
    }

    @Transactional
    public void clear(String scenarioName) {
        repository.deleteByScenarioName(scenarioName);
    }
}

