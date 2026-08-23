Feature: Login Page

  Scenario: Validate login page loads
    Given I navigate to "https://corytrast.com"
    And I select the link name "MUSIC PIPELINE"
    And the page title should be "Cory Trast — Music Pipeline Showcase"
    Then the results are asserted

