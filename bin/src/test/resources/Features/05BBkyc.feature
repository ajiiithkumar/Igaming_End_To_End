#Calvin
#28-04-2023
#Smoke Test Script for BB Prod
Feature: BB Prod Smoke Test - KYC

  @tag6
  Scenario Outline: KYC update and Verification - BB
    Given Open Site kyc
    And close cookies kyc
    And close banners kyc
    And Click on login button kyc
    And Enter username for login kyc "<newuserusername1>"
    And Enter login password kyc <new user password>
    And Click on login submit kyc
    Given Pause execution
    Then Verify if login is successful kyc
    And close promo pop up kyc
    When Click on Hamburger menu kyc
    And Click on my account dropdown kyc
    And Click on kyc in dropdown kyc
    And select proof from dropdown kyc
    And Enter Document number kyc
    And Enter Expiry date kyc
    And upload front image kyc
    And upload back image kyc
    And Click submit button for kyc
    Then Verify if kyc is submitted successfully
    When Click on Hamburger menu kyc
    And Click on logout button one - kyc
    And Click on logout button two - kyc
    Then Verify if logout is successful - kyc

    Examples: 
      | newuserusername1    | new user password |
      | <newuserusername1>  | Test@123          |
