Feature: Login with Valid Credentials
	
	@sanity @regression
  Scenario: Successful Login with Valid Credentials
    Given the user navigates to login page
    When the user enters email as "srinu1234@gmail.com" and password as "srinu123"
    And the user clicks on login button
    Then the user should be redircted to the My Account page
    
    
  #@regression
  #Scenario Outline: Login Data Driven
    #Given the user navigates to login page
    #When the user enters email as "<email>" and password as "<password>"
    #And the user clicks on login button
    #Then the user should be redircted to the My Account page
#	
#	Examples:
#	|email									|password|
#	|srinu1234@gmail.com    |srinu123|
#	|srinu122@gmail.com			|srinu12 |
#	
	
	 #Given the user is on the nopCommerce login page
   #When the user enters valid credentials (username: "srinu1@gmail.com", password: "srinu123")
   #And the user clicks on login button
   #Then the user should be redircted to the My Account page
	