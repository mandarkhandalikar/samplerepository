Feature: Test multiple scenarios of login

Background:

Given I am on login page

@smoke
Scenario: Verify successfull login with valid credentials
When I enter correct username "<username>" 
And I enter correct password "<password>"
And I click on signin button
Then I verify login result 


Scenario: Verify unsuccessfull login with invalid credentials
When I enter correct username "<username>"
And I enter incorrect password "<password>"
And I click on signin button
Then I verify login result


Scenario: Verify unsuccessfull login with invalid credentials
When I enter incorrect username "<username>"
And I enter incorrect password "<password>"
And I click on signin button
Then I verify login result

@smoke
Scenario: Verify unsuccessfull login with blank credentials
When I enter blank username "<username>"
And I enter blank password "<password>"
And I click on signin button
Then I verify login result


