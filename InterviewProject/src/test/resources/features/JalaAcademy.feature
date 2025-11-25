@JalaAcademy_Sanity
Feature: Verify Jala Academy Page

  Background: Login to Jala Academy website
    Given User launch "https://magnus.jalatechnologies.com/Account/Login" site
    When User enters "training@jalaacademy.com" as username
    And User enters "jobprogram" as password
    And User clicks on "lblSignIn" button
    Then User should launch on home page of Jala Academy web site

  Scenario: Verify Creat New Employee feature
    Given User Clicks on Label Employee on Jala Academy home page
    Then User verifies and clicks on create new employee option
    When User enters "Yash" as first name
    And User enters "Sonawane" as last name
    And User enters "YashSonawane@gmail.com" as email ID
    And User enters "1123456789" as mobile Number
    And User enters "22012002" as DateOfBirth
    And user select gender as male
    And user enter address as "Shivaji Nagar Pune"
    And user selects country
    And user selects city
    And user selects Skill as Automation QA
    And user clicks on Save Button on Create New Employee Page

  Scenario: Verify Search Employee Feature
    Given User Clicks on Label Employee on Jala Academy home page
    Then User verifies and clicks on search employee option
    When user enters "Yash" in name field
    And user enters "1123456789" in mobile number field
    And user click on search button
    Then the employee should displayed in result table

  Scenario: Verify the edit employee details functionality
    Given User Clicks on Label Employee on Jala Academy home page
    Then User verifies and clicks on search employee option
    When user enters "Yash" in name field
    And user enters "1123456789" in mobile number field
    And user click on search button
    And user clicks on Edit option
    And user enters "9876543211" as mobile number field
    And User clicks on update details page
     Given User Clicks on Label Employee on Jala Academy home page
    Then User verifies and clicks on search employee option
    When user enters "Yash" in name field
    And user enters "9876543211" in mobile number field
    And user click on search button
    Then the employee should displayed in result table with number "9876543211"
    
Scenario: Verify the delete functionality
  Given User Clicks on Label Employee on Jala Academy home page
    Then User verifies and clicks on search employee option
    When user enters "Yash" in name field
    And user enters "9876543211" in mobile number field
	And user click on search button
	And user clicks on delete option
	And user clicks on Yes on Delete Pop Up
	When user enters "Yash" in name field
    And user enters "9876543211" in mobile number field
	And user click on search button
	Then Employee details should not displayed
	
	