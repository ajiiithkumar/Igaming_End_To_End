# Calvin
# Sutharson
# 03-04-2025 - 07-04-2025
# Login Functionality Full Coverage - iGaming Regression Suite

@tag1
Feature: iGaming Regression Suite - Login Functionality Complete Coverage

  Scenario Outline: "<tcid>" Login with valid username and valid password for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter Valid "<currency>" username -Login "<username>" for "<tenant>"
    And Enter Valid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if "<currency>" User login is successful -Login
    And Scroll down and Click Logout button one -Login
    And Click Logout button two -Login
    And Click Logout button three -Login
    Then Verify Logout is Successful -Login

    Examples:
      | tenant      | currency | username         | password      | tcid    |
      | StakeHeroes | EUR      | ValidEURUsername | ValidPassword | IGPS-01 |
      | StakeHeroes | USD      | ValidUSDUsername | ValidPassword | IGPS-02 |
      | StakeHeroes | INR      | ValidINRUsername | ValidPassword | IGPS-03 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Login with Invalid username and valid password for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter InValid "<currency>" username -Login "<username>" for "<tenant>"
    And Enter Valid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if Invalid UserName login is not successful -Login "<tenant>"

    Examples:
      | tenant      | currency | username           | password      | tcid    |
      | StakeHeroes | EUR      | InValidEURUsername | ValidPassword | IGPS-04 |
      | StakeHeroes | USD      | InValidUSDUsername | ValidPassword | IGPS-05 |
      | StakeHeroes | INR      | InValidINRUsername | ValidPassword | IGPS-06 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Login with Valid username and Invalid password for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter Valid "<currency>" username -Login "<username>" for "<tenant>"
    And Enter InValid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if Invalid Password login is not successful -Login "<tenant>"

    Examples:
      | tenant      | currency | username         | password        | tcid    |
      | StakeHeroes | EUR      | ValidEURUsername | InValidPassword | IGPS-07 |
      | StakeHeroes | USD      | ValidUSDUsername | InValidPassword | IGPS-08 |
      | StakeHeroes | INR      | ValidINRUsername | InValidPassword | IGPS-09 |
##      | PokerBet    | EUR      | Testonpl |
##      | PokerBet    | USD      | Testonpl |
##      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Login with InValid username and Invalid password for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter InValid "<currency>" username -Login "<username>" for "<tenant>"
    And Enter InValid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if Invalid Username and Invalid Password login is not successful -Login "<tenant>"

    Examples:
      | tenant      | currency | username           | password        | tcid    |
      | StakeHeroes | EUR      | InValidEURUsername | InValidPassword | IGPS-10 |
      | StakeHeroes | USD      | InValidUSDUsername | InValidPassword | IGPS-11 |
      | StakeHeroes | INR      | InValidINRUsername | InValidPassword | IGPS-12 |
##      | PokerBet    | EUR      | Testonpl |
##      | PokerBet    | USD      | Testonpl |
##      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>"  Login with Valid Username and without Password for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter Valid "<currency>" username -Login "<username>" for "<tenant>"
    And Click Login button -Login
    Then Verify if Valid Username with Empty Password login is not successful -Login "<tenant>"

    Examples:
      | tenant      | currency | username         | tcid    |
      | StakeHeroes | EUR      | ValidEURUsername | IGPS-13 |
      | StakeHeroes | USD      | ValidUSDUsername | IGPS-14 |
      | StakeHeroes | INR      | ValidINRUsername | IGPS-15 |
##      | PokerBet    | EUR      | Testonpl |
##      | PokerBet    | USD      | Testonpl |
##      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>"  Login with InValid Username and without Password for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter InValid "<currency>" username -Login "<username>" for "<tenant>"
    And Click Login button -Login
    Then Verify if  InValid Username with Empty Password login is not successful -Login "<tenant>"

    Examples:
      | tenant      | currency | username           | tcid    |
      | StakeHeroes | EUR      | InValidEURUsername | IGPS-16 |
      | StakeHeroes | USD      | InValidUSDUsername | IGPS-17 |
      | StakeHeroes | INR      | InValidINRUsername | IGPS-18 |
##      | PokerBet    | EUR      | Testonpl |
##      | PokerBet    | USD      | Testonpl |
##      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Login with Empty Username with password for a User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter Valid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if Empty UserName with  Password login is not successful -Login "<tenant>"

    Examples:
      | tenant      | password      | tcid    |
      | StakeHeroes | ValidPassword | IGPS-19 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Login with Empty Username and Empty password for a User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Click Login button -Login
    Then Verify if Empty UserName and empty Password login is not successful -Login "<tenant>"

    Examples:
      | tenant      | tcid    |
      | StakeHeroes | IGPS-20 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Validate the Username and Password fields with input values shorter than the required minimum length "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter below six inputs in Username text box -Login "<username>" "<tenant>"
    And Enter below six inputs in Password text box -Login "<password>" "<tenant>"
    Then Verify Username text box throws Error Message "<tenant>"
    Then Verify Password text box throws Error Message "<tenant>"

    Examples:
      | tenant      | username         | password     | tcid    |
      | StakeHeroes | MinUsernameValue | MinPassValue | IGPS-21 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Validate the Username and Password fields with input values More than the required maximum length "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter more than twentyfive inputs in Username text box -Login "<username>""<tenant>"
    Then Verify if Username text box has twenty five inputs "<tenant>"
    And Enter more than twenty  inputs in Password text box -Login "<password>""<tenant>"
    Then Verify if Password text box has twenty inputs "<tenant>"


    Examples:
      | tenant      | username         | password     | tcid    |
      | StakeHeroes | MaxUsernameValue | MaxPassValue | IGPS-22 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |


  Scenario Outline: "<tcid>" Validate the Username and Password fields with Exactly Six input values"<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter the exact six inputs "<exactver>" "<tenant>"
    Then Verify the error message removed "<tenant>"

    Examples:
      | tenant      | exactver | tcid    |
      | StakeHeroes | ExactSix | IGPS-23 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Validate the All Possiblities Field Validation Inputs in Username Text Box"<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter the username text box with Alphanumeric Value "<username>" "<tenant>"
    Then Verify Error Message not displayed for valid inputs in username textbox "<tenant>"
    And Enter the username text box with Alphabets Value "<usernamealphabets>" "<tenant>"
    Then Verify Error Message not displayed for valid inputs in username textbox "<tenant>"
    And Enter the username text box with Numerics Value "<usernamenumeric>" "<tenant>"
    Then Verify Enter a Valid Username Error Message should display "<tenant>"
    And Enter the username text box with Special Character Value "<usernamespecialchar>" "<tenant>"
    Then Verify username text box should not have special characters "<tenant>"
    And Enter the username text box with BlankSpace Value "<usernameblankspace>""<tenant>"
    Then Verify username text box should not have BlankSpace "<tenant>"
    And Enter the username text box with Emojies Value "<usernameemojies>" "<tenant>"
    Then Verify username text box should not have Emojies"<tenant>"
    And Enter the username text box with Other Language Value "<usernameotherlang>""<tenant>"
    Then Verify username text box should not have OtherLanguage"<tenant>"
    And Enter the username text box with Combination of all Value "<usernamecomb>" "<tenant>"
    Then Verify username text box should not have Combination of all and it should accept only alphabets and numerics "<tenant>"


    Examples:
      | tenant      | username     | usernamealphabets | usernamenumeric | usernamespecialchar | usernameblankspace | usernameemojies | usernameotherlang | usernamecomb     | tcid    |
      | StakeHeroes | Alphanumeric | Alphabets         | Numeric         | SpecialChar         | BlankSpace         | Emojies         | OtherLang         | CombinationOfAll | IGPS-24 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Validate the All Possiblities Field Validation Inputs in Password Text Box"<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter the password text box with Alphanumeric Value "<password>" "<tenant>"
    Then Verify Error Message displayed for alphanumeric inputs in password textbox "<tenant>"
    And Enter the Password text box with Alphabets Value "<passwordalphabets>" "<tenant>"
    Then Verify Error Message displayed for Alphabet inputs in password textbox "<tenant>"
    And Enter the Password text box with Numeric Value "<passwordnumeric>" "<tenant>"
    Then Verify Error Message displayed for Numeric inputs in password textbox "<tenant>"
    And Enter the Password text box with Special Characters Value "<passwordspecialchar>" "<tenant>"
    Then Verify Error Message displayed for Special Characters inputs in password textbox "<tenant>"
    And Enter the Password text box with Blank Space Value "<passwordblankspace>" "<tenant>"
    Then Verify Error Message not displayed for Blank Space inputs in password textbox "<tenant>"
    And Enter the Password text box with Emojies  Value "<passwordemojies>" "<tenant>"
    Then Verify Error Message not displayed for Emojies inputs in password textbox "<tenant>"
    And Enter the Password text box with Other Lang  Value "<passwordotherlang>" "<tenant>"
    Then Verify Error Message not displayed for Other Lang inputs in password textbox "<tenant>"
    And Enter the Password text box with Combination of all Value "<passwordcomb>" "<tenant>"
    Then Verify password text box should have all the values except Blank "<tenant>"

    Examples:
      | tenant      | password     | passwordalphabets | passwordnumeric | passwordspecialchar | passwordblankspace | passwordemojies | passwordotherlang | passwordcomb     | tcid    |
      | StakeHeroes | Alphanumeric | Alphabets         | Numeric         | SpecialChar         | BlankSpace         | Emojies         | OtherLang         | CombinationOfAll | IGPS-25 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Validate the Requirement Error Message Displayed and then removed after valid fields"<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter below six inputs in Username text box -Login "<username>" "<tenant>"
    And Enter below six inputs in Password text box -Login "<password>" "<tenant>"
    Then Verify Username text box throws Error Message "<tenant>"
    Then Verify Password text box throws Error Message "<tenant>"
    And Clear the Old Inputs and Enter the exact six inputs "<exactver>" "<tenant>"
    Then Verify the error message removed in End "<tenant>"

    Examples:
      | tenant      | username         | password     | exactver | tcid    |
      | StakeHeroes | MinUsernameValue | MinPassValue | ExactSix | IGPS-26 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Validate the Element Visibility in the Login Page"<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And then Verify Login Text is displayed in Login Page
    And then Verify Login Button is displayed and Clickable in Login Page
    And then Verify Username Textbox is displayed and Enterable in Login Page "<username>" "<tenant>"
    And then Verify Password Textbox is displayed and Enterable in Login Page "<password>" "<tenant>"
    And then Verify Forgot Password link is displayed and Clickable and then Navigate to Forgot Password in Login Page
    And then Verify Signup Button is displayed and Clickable and then Navigate to Signup Page in Login Page
    And Welcome Messages is displayed in Login Page
    And then Close Button is displayed and Close the login page upon clicking

    Examples:
      | tenant      | username         | password      | tcid    |
      | StakeHeroes | ValidEURUsername | ValidPassword | IGPS-27 |
#      | PokerBet    | EUR      | Testonpl |
#      | PokerBet    | USD      | Testonpl |
#      | PokerBet    | INR      | Testonpl |

  Scenario Outline: "<tcid>" Login the User with Small Case Letters for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter Valid "<currency>" username with Small Case letters -Login "<username>" "<tenant>"
    And Enter Valid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if "<currency>" User login is successful for small letters -Login
    And Scroll down and Click Logout button one -Login
    And Click Logout button two -Login
    And Click Logout button three -Login
    Then Verify Logout is Successful -Login

    Examples:
      | tenant      | currency | username         | password      | tcid    |
      | StakeHeroes | EUR      | SmallEURUsername | ValidPassword | IGPS-28 |
      | StakeHeroes | USD      | SmallUSDUsername | ValidPassword | IGPS-29 |
      | StakeHeroes | INR      | SmallINRUsername | ValidPassword | IGPS-30 |

  Scenario Outline: "<tcid>" Login the User with Upper Case Letters for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter Valid "<currency>" username with Upper Case letters -Login "<username>" "<tenant>"
    And Enter Valid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if "<currency>" User login is successful for upper Case letters -Login
    And Scroll down and Click Logout button one -Login
    And Click Logout button two -Login
    And Click Logout button three -Login
    Then Verify Logout is Successful -Login

    Examples:
      | tenant      | currency | username         | password      | tcid    |
      | StakeHeroes | EUR      | UpperEURUsername | ValidPassword | IGPS-31 |
      | StakeHeroes | USD      | UpperUSDUsername | ValidPassword | IGPS-32 |
      | StakeHeroes | INR      | UpperINRUsername | ValidPassword | IGPS-33 |

  Scenario Outline: "<tcid>" Verify Whether the Session Expiry displaying in old tab when the user performs logout action in new tab for same user  for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter Valid "<currency>" username with Upper Case letters -Login "<username>" "<tenant>"
    And Enter Valid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if "<currency>" User login is successful for upper Case letters -Login
    Then switch the tab "<sessionUrl>"
    Then load the "<tenant>" Site in new tab
    And Scroll down and Click Logout button one -Login
    And Click Logout button two -Login
    And Click Logout button three -Login
    Then Verify Logout is Successful -Login
    And Switch Back to old tab and refresh the tab
    Then Verify Session got expired in this tab too
    And Click Session ok button

    Examples:
      | tenant      | currency | username         | password      | sessionUrl | tcid    |
      | StakeHeroes | EUR      | UpperEURUsername | ValidPassword | Google     | IGPS-34 |

  Scenario Outline: "<tcid>" Verify Whether the session got expired for the same user when they logged in different Window for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter Valid "<currency>" username with Upper Case letters -Login "<username>" "<tenant>"
    And Enter Valid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if "<currency>" User login is successful for upper Case letters -Login
    And Open and switch the window "<tenant>"
    And Click on login button
    And Enter Valid "<currency>" username with Upper Case letters -Login "<username>" "<tenant>"
    And Enter Valid "<currency>" password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if "<currency>" User login is successful for upper Case letters -Login
    And Switch Back to old window and refresh the window
    Then Verify Session got expired in this window
    And Click Session ok button

    Examples:
      | tenant      | currency | username         | password      | tcid    |
      | StakeHeroes | EUR      | UpperEURUsername | ValidPassword | IGPS-35 |

  Scenario Outline: "<tcid>" Verify Whether the cursor moves to all element inside login page when performed tab on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    Then Verify Upon Click Tab it should moves only inside the login form
    And then Close Button is displayed and Close the login page upon clicking

    Examples:
      | tenant      | tcid    |
      | StakeHeroes | IGPS-36 |

  Scenario Outline: "<tcid>" Verify Whether the cursor moves backward to all element inside login page when performed shift plus tab on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    Then Verify Upon Click Shift plus Tab it should moves only inside the login form in backward
    And then Close Button is displayed and Close the login page upon clicking

    Examples:
      | tenant      | tcid    |
      | StakeHeroes | IGPS-37 |

  Scenario Outline: "<tcid>" Login with blocked User to check whether the user was not able to login in for "<currency>" User on "<tenant>"
    Given Open "<tenant>" Site
    And Click on login button
    And Enter Blocked username -Login "<username>" for "<tenant>"
    And Enter Valid password -Login "<password>" for "<tenant>"
    And Click Login button -Login
    Then Verify if  User login is not successful for block User-Login "<tenant>"

    Examples:
      | tenant      | username        | password      | tcid    |
      | StakeHeroes | BlockedUsername | ValidPassword | IGPS-38 |










