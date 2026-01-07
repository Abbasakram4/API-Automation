Feature: Login validation 

Scenario: Login with valid cred 

Given A user tries to launch the browser 
When A user tries to launch the application 
Then A user tries to passs the valid username and valid password 
And A user click the login button 
Then User takes the screenshot
Then Validate user is launched to home screen
And close the browser 


Scenario: Login with Invalid cred 

Given A user tries to launch the browser 
When A user tries to launch the application 
Then A user tries to passs the Invalid username and Invalid password
And A user click the login button 
Then User takes the screenshot1
Then Validate user is seen with the error message
And close the browser 

@Regression
Scenario Outline: Login with Mul Username and Password 

Given A user tries to launch the browser 
When A user tries to launch the application 
Then A user tries to passs the valid "<username>" and Invalid "<password>"
And A user click the login button 
Then Validate user is launched to home screen
And close the browser 

Examples:
|username|password|
|standard_user|secret_sauce|
|problem_user|secret_sauce|
|performance_glitch_user|secret_sauce|