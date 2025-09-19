Feature: Login and Verify the Account Details

  As a user of the OpenCart website
  I want to be able to log in with my account
  So that I can access my account and verify other details
  
Background:
  Given I am on the OpenCart login page
  
Scenario: Successful login with valid credentials
 	Given I have entered a valid username and password
  	When I click on the login button
  	Then I should be logged in successfully
  	When I click on the MyAccount page
	Then I should be navigated to MyAccount page
	Then I should check all the account page links

	
   