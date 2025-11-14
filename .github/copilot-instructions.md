# Project Context

This repo consists two modules 
- framework : to develop the test framework
- client - to use the said famework for write some tests

The framework module is a Java test framework built around:
- Spring Boot
- Spring TestContext Framework
- Cucumber (BDD)
- Testcontainers

Main goal:
- Use Testcontainers to spin up heavy infra (DB, Kafka, etc.)
- Start containers ONCE and share them across all tests/scenarios
- Use per-scenario isolation for data/state (similar to Cucumber glue scope)

Think in two lifetimes:
- Global “container test context” (shared)
- Per-scenario “glue/scope context” (isolated)

# Languages / Versions / Libraries

- Language: Java (prefer Java 17+ idioms, but keep it readable)
- Test: JUnit 5, Cucumber JVM
- DI: Spring Boot + Spring TestContext Framework
- Infra: Testcontainers
- Build: Maven or Gradle (do not assume, infer from existing files)

# Architectural Rules

1. **Containers are shared, state is not**
    - Heavy containers (Postgres, Kafka, etc.) should start ONCE per test run/context.
    - Test logic must treat DB/data as per-scenario: reset/clean DB before each scenario.
    - Do NOT start/stop containers in every test or every scenario.

2. **Primary approach: Containers as Spring beans**
    - Prefer defining Testcontainers as singleton Spring beans inside a `@Configuration` class.
    - Containers should start in the bean factory method and be stopped via `destroyMethod = "stop"`.

   Example:

   ```java
   @Configuration
   public class ContainersConfig {

       @Bean(destroyMethod = "stop")
       public PostgreSQLContainer<?> postgresContainer() {
           PostgreSQLContainer<?> container = new PostgreSQLContainer<>("postgres:16")
               .withReuse(false); // explicit, unless we choose reusable mode later
           container.start();
           return container;
       }

       @Bean
       public DataSource dataSource(PostgreSQLContainer<?> postgres) {
           HikariDataSource ds = new HikariDataSource();
           ds.setJdbcUrl(postgres.getJdbcUrl());
           ds.setUsername(postgres.getUsername());
           ds.setPassword(postgres.getPassword());
           return ds;
       }
   }
