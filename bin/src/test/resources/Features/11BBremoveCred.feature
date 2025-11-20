#Calvin
#28-04-2023
#Smoke Test Script for BB Prod
Feature: BB Prod Smoke Test - Remove Credentials

  @tag12
  Scenario Outline: Remove Credentials - BB
    Given Launch URL
    And Enter username - Reg "<bouserusername>"
    And Enter password  Reg "<bopassword>"
    And Enter Captcha "<captcha>"
    And Click Player menu
    And Click Player Search SubMenu
    And Enter the email in player search "<email1>"
    And Edit the Player
    And Clear the Email and  Phone Number
    And Save the Player
    And Enter the another email in player search "<email2>"
    And Edit the Player
    And Clear the Email and  Phone Number
    And Save the Player

    Examples:
      | bouserusername   |  bopassword   | email1   | email2    |
      | <bouserusername> | <bopassword>  | <email1> | <email2>  |

