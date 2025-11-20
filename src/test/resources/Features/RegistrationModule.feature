# Sutharson
# 03-04-2025 - 07-04-2025
# Registration Functionality Full Coverage - iGaming Regression Suite

@tag2
Feature: iGaming Regression Suite - Registration Functionality Complete Coverage

  Scenario Outline: "<tcid>" Sign with valid username and valid password for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on Signup button - Registration
    And Enter "<currency>" username -Registration
    And Select Country Code dropdown "<countrycode>" for "<tenant>" -Registration
    And Enter  Mobile Number in Mobile text box -Registration
    And Select the country in the country dropdown with respective states "<country>" for "<tenant>" -Registration
    And Select the state of the country "<state>" for "<tenant>" -Registration
    And Select the currency in the currency dropdown "<regcurrency>" for "<tenant>" -Registration
    And Enter email address in email text box -Registration
    And Enter Valid Password in Password Text Box "<password>" for "<tenant>" -Registration
    And Select the Eighteenplus and TC checkboxes -Registration
    And Click Signup Button to submit the signup -Registration
    Then Verify Signup is successfull for "<currency>"
    And Click Ok Button in Signup Success
    And Scroll down and Click Logout button one -Login
    And Click Logout button two -Login
    And Click Logout button three -Login
    Then Verify Logout is Successful -Login


    Examples:
      | tenant      | currency | countrycode    | country    | state    | regcurrency | password      | tcid    |
      | StakeHeroes | EUR      | EURCountryCode | EURCountry | EURState | EURCurrency | ValidPassword | IGPS-39 |
      | StakeHeroes | USD      | USDCountryCode | USDCountry | USDState | USDCurrency | ValidPassword | IGPS-40 |
      | StakeHeroes | INR      | INRCountryCode | INRCountry | INRState | INRCurrency | ValidPassword | IGPS-41 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Fetching the Random Country and Compare the States
    Given Open "<tenant>" Site
    And Click on Signup button - Registration
    And Select the country in the country dropdown with respective states "<country>" for "<tenant>" -Registration
    And Fetch the State for the country and compare with original states and territories
    Examples:
      | tenant      | country    |
      | StakeHeroes | INRCountry |


  Scenario Outline: "<tcid>" Validate the Element Visibility in the SignUp Page"<tenant>"
    Given Open "<tenant>" Site
    And Click on Signup button - Registration
    And then Verify Registration Text is displayed in Registration Page
    And then Verify Registration Button is displayed and Clickable in Registration Page
    And then Verify Username Textbox is displayed and Enterable in Registration Page "<username>" "<tenant>"
    And then Verify CountryCode dropdown is displayed and Selectable in Registration Page
    And then Verify Mobile Textbox is displayed and Enterable in Registration Page "<mobile>" "<tenant>"
    And then Verify country dropdown is displayed and Selectable in Registration Page "<drpcountry>" "<tenant>"
    And then Verify State dropdown is displayed and Selectable in Registration Page
    And then Verify currency dropdown is displayed and Selectable in Registration Page
    And then Verify Email Textbox is displayed and Enterable in Registration Page "<email>" "<tenant>"
    And then Verify Password Textbox is displayed and Enterable in Signup Page "<password>" "<tenant>"
    And then verify Eighteen plus message is displayed and checkbox is clickable
    And then verify Terms and Condition message is displayed and the check box is clickable and it gets navigating to Terms and Condition Page
    And then Verify Login Button is displayed and Clickable and then Navigate to Login Page in Signup Page
    And Welcome Messages is displayed in SignUp Page
    And Verify the Info Buttons is displayed in Signup Page
    And then Close Button is displayed and Close the Signup page upon clicking

    Examples:
      | tenant      | username          | mobile          | drpcountry      | email          | password      | tcid    |
      | StakeHeroes | SignUpEURUsername | SignupINRMobile | DropdownCountry | SignupINREmail | ValidPassword | IGPS-40 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |