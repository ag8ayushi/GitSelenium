Feature: Error Validation 

@ErrorValidation
Scenario Outline: Negative scenario for login

	Given I landed on Ecommerce Page
	When Logged in with <username> and <password>
	Then "Incorrect email or password." message is displayed

	Examples:
	| username 				  | password   |
	| ayushiagrawal@gmail.com | Ayushi@13 |

