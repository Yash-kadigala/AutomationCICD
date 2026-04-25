Feature: Error Validation

  @ErrorValidation
  Scenario Outline: Title of scenario outline
    Given I landed on e-commerce website
    And Logged in with username <username> and <password>
    Then "Incorrect email or password." message is displayed

    Examples:
      | username         | password |
      | Yash12@gmail.com | Yash@199 |