Feature: Scenario state persistence
  Scenario: Initial record
    Given scenario status is "STARTED"
    Then scenario count is 1


  Scenario: Second record
    Given scenario status is "STARTED"
    Then scenario count is 1

