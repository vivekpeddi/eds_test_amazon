Feature: Search Mobile

Scenario: Search Mobile
Given user navigates to amazon "url"
And user clicks on sign in option
And user enters email id and click on continue
And user enters password and click on sign in
Then user successfully logged into Amazon
And user enters search mobile name and click on search
And find Lowest and Highest price product
Then click on lowest value product and print details
Then click on highest value product and print details