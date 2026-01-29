Feature: to validate flipkart application

Background:
Given launch the flipkart application
When close the popup
Then it should navigate to the homepage
@tc001 @Regression @ParallelSafe
Scenario: tovalidate the search functionality
Given user enter the text in the search field
When clicks the search button
Then it should navigate to the search result page and display the relevent details
And Select Minimum and Maximum Amount
And Select the Brand
And Select the Ram
And Select the Battery Capacity
Then  It should display the relavent result

@tc002 @Regression @NonParallelSafe"
Scenario:To validate the fashion Functionality

Given User to move Fashion link
When Curser to move to the kids link
And mover to girls dress and click
And click the price high to low link
Then It should display the relevent details and get the title


@tc003 @Regression @ParallelSafe
Scenario Outline:  To validate the search funcationality 

Given Enter the "<searchtext>" in the field 
When click the search button 
Then It should navigates to the next page and display the corresponding page 

Examples:
|searchtext|
|Mobile|
|TV|
|Speaker|
|Shirt|

@tc004 @Regression  @NonParallelSafe
Scenario: To validate the upto addcart functionality
Given User can move to the login link
When User can click the flipkart pluse zone
And Mouse move to the Home&Furniture link
And Going to click the wall lamp
And Scroll down the page and click one perticular result
And Enter delivery code and click the check link
Then Pincode should be checked and display and veriry the titles

@tc005 @Regression @ParallelSafe
Scenario: To get the title and price from search
Given Enter the search text i the text field
When click the search icon
Then it should display the relevent details and get the title 

@tc006 @Regression @ParallelSafe
Scenario: To test the search functionality with excel sheet  

Given Enter Search Text in the Search Field
When click  Search Icon
Then It Should Display the Relavent Result






