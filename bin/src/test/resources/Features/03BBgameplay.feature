#Calvin
#28-04-2023
#Smoke Test Script for BB Prod
Feature: BB Prod Smoke Test - Gameplay

  @tag4
  Scenario Outline: Gameplay Validation - Casino - BB
    Given Open Site - game
    And close cookies - game
    And close banners - game
    And Click on login button - game
    And Enter username for login - game <ex user username>
    And Enter login password - game <ex user password>
    And Click on login submit - game
    Given Pause execution
    Then Verify if login is successful - game
    And close promo pop up - game
    And Open casino page - game
    And Search game - game
    And Click play now for slot - game
    #Era of God Game
    And Click on sound off slot - game
    And Click on continue slot - game
    And Click on stake button slot - game
    And Click on stake minus button slot - game
    And Click on spin button slot - game
    And Click the close button for slot - game
    When Click on Hamburger menu - game
    And Click on logout button one - game
    And Click on logout button two - game
    Then Verify if logout is successful - game

    
    
    Examples: 
      | ex user username | ex user password |
      | Test2712         | Test@123         |
