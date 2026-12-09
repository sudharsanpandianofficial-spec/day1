Feature: Validate the Login Functionality


  @Smoke
  Scenario: Validate the login with Invalid credentials
    When User enters invalid username and password
    And User clicks on login button
    Then Users should see the error message


  @Smoke @Regression
  Scenario: Validate the login with valid credentials
    When User enters  valid username and password
      # two dimensional map
      | username | password |
      | lenin    | 123324   |
      | jamal    | 424234   |
      | kalith   | 34535    |
      | jegan    | 344      |
    And User clicks on login button
    Then Users should redirect to the page

  @Sanity
  Scenario Outline: Validate the login with dynamic credentials
    When User enters invalid "<username>" and "<password>"
    And User clicks on login button
    Then Users should see the error message

    Examples:
      | username | password |
      | lenin    | 2334     |
      | arief    | 234234   |
      | jamal    | 567567   |
