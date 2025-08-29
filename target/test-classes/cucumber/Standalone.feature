@tag
Feature: Purchase the order from Ecommerce Website 
Background:
Given I landed on Ecommerce Page
@Regression
Scenario Outline: Positive test of submitting the order

	Given Logged in with <username> and <password>
	When I add the <productName> to cart
	And Checkout <productName> and submit the order
	Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

	Examples:
	| username 				  | password   | productName |
	| ayushiagrawal@gmail.com | Ayushi@123 | ZARA COAT 3 |

