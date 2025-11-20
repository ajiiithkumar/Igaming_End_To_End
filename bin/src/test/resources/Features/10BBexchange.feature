#Calvin
#28-04-2023
#Smoke Test Script for BB Prod
Feature: BB Prod Smoke Test - Exchange Validation

  @tag11
  Scenario Outline: Exchange Validation - BB
    Given Open Site - exch
    And close cookies - exch
    And close banners - exch
    And Click on login button - exch
    And Enter username for login - exch <ex user username>
    And Enter login password - exch <ex user password>
    And Click on login submit - exch
    Then Verify if login is successful - exch
    Given Pause execution
    And close promo pop up - exch
    When Click on Hamburger menu - exch
    And Click on Transfer to-from exchange - exch
    And Select deposit as payment type - exch
    And Enter amount - exch
    And Enter password - exch <ex user password>
    And Click submit - exch
    Then Verify if deposit to exchange is successful - exch
    And Close success popup - exch
    And Select withdraw as payment type - exch
    And Enter amount - exch
    And Enter password - exch <ex user password>
    And Click submit - exch
    Then Verify if withdraw from exchange is successful - exch
    And Close success popup - exch
    When Click on Hamburger menu - exch
    And Click on logout button one - exch
    And Click on logout button two - exch
    Then Verify if logout is successful - exch

    
    Examples: 
      | ex user username | ex user password |
      | Test02           | Test@123         |
