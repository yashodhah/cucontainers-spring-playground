package com.example.state;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ScenarioStateRepository extends JpaRepository<ScenarioState, Long> {
    long countByScenarioName(String scenarioName);
    void deleteByScenarioName(String scenarioName);
}

