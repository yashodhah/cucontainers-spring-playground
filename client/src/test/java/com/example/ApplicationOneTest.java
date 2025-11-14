package com.example;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    glue = "com.example.application.one",
    features = "classpath:com/example/application.one",
    plugin = {"pretty"}
)
public class ApplicationOneTest {
    // JUnit 4 Cucumber runner for features under classpath:com/example/application.one
}

