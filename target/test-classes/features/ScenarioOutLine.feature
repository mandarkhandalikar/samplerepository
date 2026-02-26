Feature:  Test

Background:
Given I am on login page


Scenario Outline: Verify successfull login with multiple credentials
When I enter username "<username>"
And I enter password "<password>"
And I click on signin button
Then I verify login result

Examples:

| username              | password           |
| mandar.kh25@gmail.com | rahulshettyacademy |
| mandar.kh25@gmail.com | incorrectpassword  |
| incorrectusername     | test123            |
|                       |                    |
