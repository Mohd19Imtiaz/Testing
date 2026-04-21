Feature: Facebook Login Functionality

Background:
  Given User launches the browser
  And User navigates to "https://www.facebook.com/"

@SmokeTest
Scenario: Login with valid credentials
  When User enters usernames "validuser@gmail.com"
  And User enters passwords "validpassword"
  And User clicks login button
  Then User should see home page

@RegressionTest
Scenario: Login with invalid credentials
  When User enters usernames "invaliduser@gmail.com"
  And User enters passwords "wrongpassword"
  And User clicks login button
  Then User should see error message


@ScenarioOutlineTest
Scenario Outline: Login with multiple credentials
  When User enters username "<username>"
  And User enters password "<password>"
  And User clicks login button 
  
Example:

  | username            | password    | 
  | Imtiazzz@gmail.com   | valid123     | 
  | MOHAMED@gmail.com    | wrong123     | 