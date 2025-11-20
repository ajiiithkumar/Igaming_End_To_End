#Calvin
#28-04-2023
#Smoke Test Script for BB Prod
Feature: BB Prod Smoke Test - Mobile Registration

  @tag1
  Scenario Outline: New User - Mobile Registration
    Given Open Site -Mob Reg
    And close cookies -Mob Reg
    And close banners -Mob Reg
    When Click on signup button -Mob Reg
    And Enter username -Mob Reg "<newuserusername1>"
    And Enter mobnum -Mob Reg "<mobnum>"
    And Enter password -Mob Reg <password>
    And click 18+ checkbox -Mob Reg
    And click google captcha -Mob Reg
    And Click on submit -Mob Reg
    Then Verify if registration is successful -Mob Reg
    And close promo pop up -Mob Reg
    When Click on Hamburger menu -Mob Reg
    And Click on logout button one -Mob Reg
    And Click on logout button two -Mob Reg
    Then Verify if logout is successful - new user -Mob Reg

    Examples: 
      | newuserusername1   |  password |   mobnum    |
      | <newuserusername1> |  Test@123 |  <mobnum>   |
