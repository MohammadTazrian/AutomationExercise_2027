@functional
Feature: Testing Login functionality of Automation Exercise Website
Description: User should already have an account in the Automation Exercise Website 
#Backgroud: 

@TC1 @smoke
Scenario Outline: As a user, I want to login to Automation Exercise Website with valid credentials, so that I can 
use the website for shopping
Given Open the browser
And Pass the AutomationExercise URL "<URL>" 
When Click on Signup/Login button on Homepage 
And Enter the email "<Email>"
And Enter the Password "<Password>"
And Click on the Login button
Then Verify Logout button is visible
Then Validate Login is successful
Given Quit all browser

Examples: 
|URL                                 |Email                 |Password|
|https://www.automationexercise.com/ |jirusama111@gmail.com |ps1295ps|