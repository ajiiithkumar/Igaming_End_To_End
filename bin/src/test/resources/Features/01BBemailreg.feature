#Calvin
#28-04-2023
#Smoke Test Script for BB Prod
Feature: BB Prod Smoke Test - Email Registration

  @tag2
  Scenario Outline: New User - Email Registration
    Given Open Site -Email Reg
    And close cookies -Email Reg
    And close banners -Email Reg
    When Click on signup button -Email Reg
    And switch to Email ID registration -Email Reg
    And Enter username -Email Reg "<newuserusername2>"
    And Enter email -Email Reg "<email>"
    And Enter password -Email Reg <password>
    And click 18+ checkbox -Email Reg
    And click google captcha -Email Reg
    And Click on submit -Email Reg
    Then Verify if registration is successful -Email Reg
    And close promo pop up -Email Reg
    When Click on Hamburger menu -Email Reg
    And Click on logout button one -Email Reg
    And Click on logout button two -Email Reg
    Then Verify if logout is successful - new user -Email Reg

    Examples: 
      | newuserusername2   |  password |  email  |
      | <newuserusername2> |  Test@123 | <email> |
