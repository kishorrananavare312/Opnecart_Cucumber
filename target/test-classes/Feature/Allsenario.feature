Feature: Account Registration & Login 

   @Smoke
    Scenario: Verify new user account registration
    Given User is on the homepage
    When User clicks on My Account and selects Register option
    And User provides valid personal details
    And User accepts the privacy policy and submits the form
    Then A confirmation message "Your Account Has Been Created!" should be displayed
    
    @Regression
    Scenario: Successful login with valid credentials
    Given User is on the login page
    When User enters valid email and password
    And clicks on the Login button
    Then User should be navigated to My Account page