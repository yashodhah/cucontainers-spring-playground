package com.example.state;

import jakarta.persistence.*;

@Entity
@Table(name = "scenario_state")
public class ScenarioState {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String scenarioName;

    @Column(nullable = false)
    private String status;

    public ScenarioState() {}

    public ScenarioState(String scenarioName, String status) {
        this.scenarioName = scenarioName;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getScenarioName() { return scenarioName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

