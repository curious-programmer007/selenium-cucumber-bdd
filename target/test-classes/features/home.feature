
Feature: Open Google and check title
  Scenario: Verify Google title using customer data
    Given I launch Google homepage
    Then I print firstname and lastname for customer "1233"
