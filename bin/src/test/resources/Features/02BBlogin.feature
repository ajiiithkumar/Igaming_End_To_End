#Calvin
#28-04-2023
#Smoke Test Script for BB Prod
Feature: BB Prod Smoke Test - Login

  @tag3
  Scenario Outline: New User and Existing User Login - BB
    Given Open Site login
    And close cookies login
    And close banners login
    And Click on login button login
    And Enter username for login login "<newuserusername1>"
    And Enter login password login <new user password>
    And Click on login submit login
    Given Pause execution
    Then Verify if login is successful login
    And close promo pop up
    When Click on Hamburger menu login
    And Click on logout button one login
    And Click on logout button two login
    Then Verify if logout is successful - new user login
    And Click on login button login
    And Enter ex username for login login <ex user username>
    And Enter login password login <ex user password>
    And Click on login submit login
    Given Pause execution
    Then Verify if login is successful login
    And close promo pop up
    When Click on Hamburger menu login
    And Click on logout button one login
    And Click on logout button two login
    Then Verify if logout is successful - ex user login

    Examples: 
      | newuserusername1   | new user password | ex user username | ex user password |
      | <newuserusername1> | Test@123          | Testuser01       | Test@123         |
