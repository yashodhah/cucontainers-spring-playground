package com.example.application.one;

import com.example.state.TestConfigurations;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * The class annotated with @CucumberContextConfiguration is instantiated but not initialized by Spring.
 * Instead, this instance is processed by Springs test execution listeners.
 * So Spring features that depend on a test execution listeners,such as mock beans,
 * will work on the annotated class - but not on other step definition classes.
 */
@CucumberContextConfiguration
@SpringBootTest(classes = TestConfigurations.class)
public class SpringCucumberConfig {
}
