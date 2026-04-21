Feature: User Registration

  Scenario: Enter First Name and Last Name successfully
    Given User is on the registration page
    When User enters first name 
    And User enters last name 
    And User clicks on submit button
    Then User should see registration success message