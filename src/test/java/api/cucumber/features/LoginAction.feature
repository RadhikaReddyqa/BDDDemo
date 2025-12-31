Feature: Login Action
  Scenario Outline: Successful Login with Valid Credentials
    Given User is on the HomePage
    When User Navigates to Login Page
    And User enters "<username>" and "<password>"
    Then Message displayed Login Successful
    Examples:
      | username                | password     |
      | standard_user           | secret_sauce |
      | locked_out_user         | secret_sauce |
      | problem_user            | secret_sauce |
      | performance_glitch_user | secret_sauce |
