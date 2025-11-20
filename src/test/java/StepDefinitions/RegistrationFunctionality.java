package StepDefinitions;

import org.openqa.selenium.WebDriver;
import pages.Registerpages;
import helperclass.HelperClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.apache.poi.ss.formula.functions.T;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.WebDriver;
import pages.Registerpages;
import utils.AvailabilityAndGeneration;
import utils.ExtentTestManager;
import utils.JsonDataReader;
import utils.TestResultStore;

public class RegistrationFunctionality {

    private WebDriver driver;
    private Registerpages register;

    @Given("Click on Signup button - Registration")
    public void click_on_signup_button_registration() throws Throwable {
        try {
            HelperClass.getDriver();
            driver = HelperClass.getDriver();
            register = new Registerpages(driver);
            Thread.sleep(5000);
            register.click_Signup();
            ExtentTestManager.logInfo("Click SignUp");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Failed to Click Signup ", driver);
            throw e2;
        }

    }

    @And("Enter {string} username -Registration")
    public void enterUsernameRegistration(String currency) throws Throwable {
        try {
            // Get site URL dynamically
            String actualValidUsernameRegistration = AvailabilityAndGeneration.getAvailableUsername();

            while (actualValidUsernameRegistration == null) {
                actualValidUsernameRegistration = AvailabilityAndGeneration.getAvailableUsername();
            }
            Thread.sleep(1000);
            register.enter_username_SignUp(actualValidUsernameRegistration);
            ExtentTestManager.logInfo("Enter " + currency + " SignUp username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter  " + currency + "SignUp username", driver);
            throw e6;
        }
    }

    @And("Click on Signup button")
    public void clickOnSignupButton() throws Throwable {
        try {
            HelperClass.getDriver();
            driver = HelperClass.getDriver();
            register = new Registerpages(driver);
            Thread.sleep(3000);
            register.click_login();
            ExtentTestManager.logInfo("Click Login");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Failed to Click Login ", driver);
            throw e2;
        }
    }

    @And("then Verify Registration Text is displayed in Registration Page")
    public void thenVerifyRegistrationTextIsDisplayedInRegistrationPage() throws Throwable {
        try {
            register.verify_Signup_text_in_Signup_page();
            ExtentTestManager.logInfo("Signup Text Displayed in Login Page");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Signup Text Not Displayed", driver);
            throw e2;
        }
    }

    @And("then Verify Registration Button is displayed and Clickable in Registration Page")
    public void thenVerifyRegistrationButtonIsDisplayedAndClickableInRegistrationPage() throws Throwable {
        try {
            register.verify_Registration_button_displayed_and_clickable();
            ExtentTestManager.logInfo("Signup Button is displayed and clickable");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Signup Button is not displayed and not clickable", driver);
            throw e2;
        }
    }

    @And("then Verify Username Textbox is displayed and Enterable in Registration Page {string} {string}")
    public void thenVerifyUsernameTextboxIsDisplayedAndEnterableInRegistrationPage(String username, String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username '" + username + "' not found in StakeHeroes config.");
            }
            // Get site URL dynamically
            String actualValidUsernameSignup = stakeHeroesData.getJSONObject(username).getString("signUpusername");
            while (actualValidUsernameSignup == null) {
                actualValidUsernameSignup = stakeHeroesData.getJSONObject(username).getString("signUpusername");
            }
            register.verify_username_textbox_is_displayed_and_has_value_in_signup(actualValidUsernameSignup);
            if (TestResultStore.isuservisiblesignupstatus) {
                ExtentTestManager.logPass("Username textbox is displayed and it is enterable in Registration Page", driver);
            } else {
                ExtentTestManager.logFail("Username textbox is not displayed and it is not enterable in Registration Page", driver);
            }
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Username textbox is not displayed and it is not enterable", driver);
            throw e2;
        }
    }


    @And("then Verify Mobile Textbox is displayed and Enterable in Registration Page {string} {string}")
    public void thenVerifyMobileTextboxIsDisplayedAndEnterableInRegistrationPage(String mobile, String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(mobile)) {
                throw new IllegalArgumentException("mobile '" + mobile + "' not found in StakeHeroes config.");
            }
            // Get site URL dynamically
            String actualmobileSignup = stakeHeroesData.getJSONObject(mobile).getString("signupInrMobile");
            while (actualmobileSignup == null) {
                actualmobileSignup = stakeHeroesData.getJSONObject(mobile).getString("signupInrMobile");
            }
            register.verify_mobile_textbox_is_displayed_and_has_value_in_signup(actualmobileSignup);
            if (TestResultStore.issignupmobileinrstatus) {
                ExtentTestManager.logPass("Mobile textbox is displayed and it is enterable in Registration Page", driver);
            } else {
                ExtentTestManager.logFail("Mobile textbox is not displayed and it is not enterable in Registration Page", driver);
            }
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Username textbox is not displayed and it is not enterable", driver);
            throw e2;
        }
    }

    @And("then Verify CountryCode dropdown is displayed and Selectable in Registration Page")
    public void thenVerifyCountryCodeDropdownIsDisplayedAndSelectableInRegistrationPage() throws Throwable {
        try {
            register.verify_and_select_middle_dropdown_value_in_country_drp();
            if (TestResultStore.iscodedrpselectstatus) {
                ExtentTestManager.logPass("Code Dropdown is visible and selectable ", driver);
            } else {
                ExtentTestManager.logFail("code Dropdown is not visible and not selectable", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Code Dropdown is not visible and not selectable", driver);
            throw e;
        }
    }

    @And("then Verify country dropdown is displayed and Selectable in Registration Page {string} {string}")
    public void thenVerifyCountryDropdownIsDisplayedAndSelectableInRegistrationPage(String drpcountry, String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(drpcountry)) {
                throw new IllegalArgumentException("drpcountry '" + drpcountry + "' not found in StakeHeroes config.");
            }
            // Get site URL dynamically
            String actualCountry = stakeHeroesData.getJSONObject(drpcountry).getString("dropDownCountry");
            while (actualCountry == null) {
                actualCountry = stakeHeroesData.getJSONObject(drpcountry).getString("dropDownCountry");
            }
            register.verify_and_select_country_in_drp(actualCountry);
            if (TestResultStore.iscountrydrpselectstatus) {
                ExtentTestManager.logPass("Country dropdown is displayed and it is Selectable in Registration Page", driver);
            } else {
                ExtentTestManager.logFail("Country dropdown is not displayed and it is not Selectable in Registration Page", driver);
            }
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Country dropdown is not displayed and it is not Selectable in Registration Page", driver);
            throw e2;
        }
    }

    @And("then Verify State dropdown is displayed and Selectable in Registration Page")
    public void thenVerifyStateDropdownIsDisplayedAndSelectableInRegistrationPage() throws Throwable {
        try {
            register.verify_and_select_middle_dropdown_value_in_state_drp();
            if (TestResultStore.isstatedrpselectstatus) {
                ExtentTestManager.logPass("State Dropdown is visible and selectable ", driver);
            } else {
                ExtentTestManager.logFail("State Dropdown is not visible and not selectable", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("State Dropdown is not visible and not selectable", driver);
            throw e;
        }
    }

    @And("then Verify currency dropdown is displayed and Selectable in Registration Page")
    public void thenVerifyCurrencyDropdownIsDisplayedAndSelectableInRegistrationPage() throws Throwable {
        try {
            register.verify_and_select_middle_dropdown_value_in_currency_drp();
            if (TestResultStore.iscurrencydrpselectstatus) {
                ExtentTestManager.logPass("Currency Dropdown is visible and selectable ", driver);
            } else {
                ExtentTestManager.logFail("Currency Dropdown is not visible and not selectable", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Currency Dropdown is not visible and not selectable", driver);
            throw e;
        }
    }

    @And("then Verify Email Textbox is displayed and Enterable in Registration Page {string} {string}")
    public void thenVerifyEmailTextboxIsDisplayedAndEnterableInRegistrationPage(String email, String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(email)) {
                throw new IllegalArgumentException("email '" + email + "' not found in StakeHeroes config.");
            }
            // Get site URL dynamically
            String actualemail = stakeHeroesData.getJSONObject(email).getString("signUpINREmail");
            while (actualemail == null) {
                actualemail = stakeHeroesData.getJSONObject(email).getString("signUpINREmail");
            }
            register.verify_email_textbox_is_displayed_and_has_value_in_signup(actualemail);
            if (TestResultStore.isemailselectstatus) {
                ExtentTestManager.logPass("Email textbox is displayed and it is Selectable in Registration Page", driver);
            } else {
                ExtentTestManager.logFail("Email textbox is not displayed and it is not Selectable in Registration Page", driver);
            }
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Email textbox is not displayed and it is not Selectable in Registration Page", driver);
            throw e2;
        }
    }

    @And("then Verify Password Textbox is displayed and Enterable in Signup Page {string} {string}")
    public void thenVerifyPasswordTextboxIsDisplayedAndEnterableInSignupPage(String password, String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(password)) {
                throw new IllegalArgumentException("password '" + password + "' not found in StakeHeroes config.");
            }
            String actualValidPasswordLogin = stakeHeroesData.getJSONObject(password).getString("validPassword");
            while (actualValidPasswordLogin == null) {
                actualValidPasswordLogin = stakeHeroesData.getJSONObject(password).getString("validPassword");
            }
            register.verify_password_textbox__in_signup_is_displayed_and_has_value(actualValidPasswordLogin);
            if (TestResultStore.ispassvisiblesignupstatus) {
                ExtentTestManager.logPass("password textbox is displayed and it is enterable in Signup", driver);
            } else {
                ExtentTestManager.logFail("password textbox is not displayed and it is not enterable in Signup", driver);
            }
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("password textbox is not displayed and it is not enterable", driver);
            throw e6;
        }
    }

    @And("then verify Eighteen plus message is displayed and checkbox is clickable")
    public void thenVerifyEighteenPlusMessageIsDisplayedAndCheckboxIsClickable() throws Throwable {
        try {
            register.verify_18plus_message_is_displayed_and_checkbox_is_checked();
            if (TestResultStore.is18pluscheckboxstatus) {
                ExtentTestManager.logPass("18+ Message is successfully displayed and checkbox is clicked ", driver);
            } else {
                ExtentTestManager.logFail("18+ Message is not displayed and checkbox is not clicked", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("18+ Message is not displayed and checkbox is not clicked", driver);
            throw e;
        }

    }

    @And("then verify Terms and Condition message is displayed and the check box is clickable and it gets navigating to Terms and Condition Page")
    public void thenVerifyTermsAndConditionMessageIsDisplayedAndTheCheckBoxIsClickableAndItGetsNavigatingToTermsAndConditionPage() throws Throwable {
        try {
            register.verify_tc_message_is_displayed_and_checkbox_is_checked_and_terms_and_Condition_Page_displayed_upon_click();
            if (TestResultStore.istcpageverifystatus) {
                ExtentTestManager.logPass("Tc Message and TC Link is successfully displayed and checkbox is clicked and Navigated to Terms and Condition Page upon Click", driver);
            } else {
                ExtentTestManager.logFail("Tc Message and TC Link is not displayed and checkbox is not clicked and not Navigated to Terms and Condition Page upon Click", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Tc Message and TC Link is not displayed and checkbox is not clicked and not Navigated to Terms and Condition Page upon Click", driver);
            throw e;
        }
    }

    @And("then Verify Login Button is displayed and Clickable and then Navigate to Login Page in Signup Page")
    public void thenVerifyLoginButtonIsDisplayedAndClickableAndThenNavigateToLoginPageInSignupPage() throws Throwable {
        try {
            register.verify_Login_button_displayed_and_navigate_to_Login_password_page_upon_click_in_signup();
            ExtentTestManager.logInfo("Login Button  is displayed and it is navigating to Login Page upon click");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Login  Button  is not displayed and it is not navigating to Login Page upon click", driver);
            throw e2;
        }
    }

    @And("Welcome Messages is displayed in SignUp Page")
    public void welcomeMessagesIsDisplayedInSignUpPage() throws Throwable {
        try {
            register.verify_Welcome_Message_in_SignUpPage();
            ExtentTestManager.logInfo("Welcome Message Displayed in Signup Page");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Welcome Message Not Displayed in Signup Page", driver);
            throw e2;
        }
    }

    @And("Verify the Info Buttons is displayed in Signup Page")
    public void verifyTheInfoButtonsIsDisplayedInSignupPage() throws Throwable {
        try {
            register.verify_Info_Button_in_SignUpPage();
            ExtentTestManager.logInfo("Info Buttons is Displayed in Signup Page");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Info Buttons is Not Displayed in Signup Page", driver);
            throw e2;
        }
    }

    @And("then Close Button is displayed and Close the Signup page upon clicking")
    public void thenCloseButtonIsDisplayedAndCloseTheSignupPageUponClicking() throws Throwable {
        try {
            register.verify_close_button_in_signup_displayed_and_close_signup_upon_click();
            ExtentTestManager.logInfo("Close Button is displayed and gets Closed upon Click in Signup");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Close Button is not displayed and not Closed upon Click in Sign Up", driver);
            throw e2;
        }
    }

    @And("Select Country Code dropdown {string} for {string} -Registration")
    public void selectCountryCodeDropdownForRegistration(String countrycode, String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(countrycode)) {
                throw new IllegalArgumentException("countryCode '" + countrycode + "' not found in StakeHeroes config.");
            }
            String actualcountrycode = stakeHeroesData.getJSONObject(countrycode).getString("countryCode");
            while (actualcountrycode == null) {
                actualcountrycode = stakeHeroesData.getJSONObject(countrycode).getString("countryCode");
            }
            register.select_country_code_for_registration(actualcountrycode);
            ExtentTestManager.logInfo("Selected Country Code");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Select Country Code", driver);
            throw e6;
        }

    }


    @And("Enter  Mobile Number in Mobile text box -Registration")
    public void enterMobileNumberInMobileTextBoxRegistration() throws Throwable {
        try {
            // Get site URL dynamically
            String actualValidMobileRegistration = AvailabilityAndGeneration.getAvailableMobileNumber();

            while (actualValidMobileRegistration == null) {
                actualValidMobileRegistration = AvailabilityAndGeneration.getAvailableMobileNumber();
            }
            Thread.sleep(1000);
            register.enter_mobile_in_registration(actualValidMobileRegistration);
            ExtentTestManager.logInfo("Enter SignUp Mobile Number");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter SignUp Mobile Number", driver);
            throw e6;
        }
    }

    @And("Select the country in the country dropdown with respective states {string} for {string} -Registration")
    public void selectTheCountryInTheCountryDropdownWithRespectiveStatesForRegistration(String country, String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(country)) {
                throw new IllegalArgumentException("country '" + country + "' not found in StakeHeroes config.");
            }
            String actualcountry = stakeHeroesData.getJSONObject(country).getString("country");
            while (actualcountry == null) {
                actualcountry = stakeHeroesData.getJSONObject(country).getString("country");
            }
            register.select_country_for_registration(actualcountry);
            ExtentTestManager.logInfo("Selected Country ");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Select Country", driver);
            throw e6;
        }
    }

    @And("Select the state of the country {string} for {string} -Registration")
    public void selectTheStateOfTheCountryFor(String state, String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(state)) {
                throw new IllegalArgumentException("state '" + state + "' not found in StakeHeroes config.");
            }
            String actualstate = stakeHeroesData.getJSONObject(state).getString("state");
            while (actualstate == null) {
                actualstate = stakeHeroesData.getJSONObject(state).getString("state");
            }
            register.select_state_for_registration(actualstate);
            ExtentTestManager.logInfo("Selected state ");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Select state", driver);
            throw e6;
        }
    }

    @And("Select the currency in the currency dropdown {string} for {string} -Registration")
    public void selectTheCurrencyInTheCurrencyDropdownFor(String currency, String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(currency)) {
                throw new IllegalArgumentException("currency '" + currency + "' not found in StakeHeroes config.");
            }
            String actualcurrency = stakeHeroesData.getJSONObject(currency).getString("currency");
            while (actualcurrency == null) {
                actualcurrency = stakeHeroesData.getJSONObject(currency).getString("currency");
            }
            register.select_currency_for_registration(actualcurrency);
            ExtentTestManager.logInfo("Selected currency ");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Select currency", driver);
            throw e6;
        }
    }


    @And("Enter email address in email text box -Registration")
    public void enterEmailAddressInEmailTextBoxRegistration() throws Throwable{
        try {
            // Get site URL dynamically
            String actualValidEmailRegistration = AvailabilityAndGeneration.getAvailableEmail();

            while (actualValidEmailRegistration == null) {
                actualValidEmailRegistration = AvailabilityAndGeneration.getAvailableEmail();
            }
            Thread.sleep(1000);
            register.enter_email_in_registration(actualValidEmailRegistration);
            ExtentTestManager.logInfo("Enter SignUp Email");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter SignUp Email", driver);
            throw e6;
        }
    }

    @And("Enter Valid Password in Password Text Box {string} for {string} -Registration")
    public void enterValidPasswordInPasswordTextBoxForRegistration(String password, String tenant) throws Throwable{
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(password)) {
                throw new IllegalArgumentException("password '" + password + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualValidPasswordSignup = stakeHeroesData.getJSONObject(password).getString("validPassword");

            while (actualValidPasswordSignup == null) {
                actualValidPasswordSignup = stakeHeroesData.getJSONObject(password).getString("validPassword");
            }
            Thread.sleep(1000);
            register.enter_password_Signup(actualValidPasswordSignup);
            ExtentTestManager.logInfo("Enter Valid password");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Valid  password", driver);
            throw e6;
        }
    }

    @And("Select the Eighteenplus and TC checkboxes -Registration")
    public void selectTheEighteenplusAndTCCheckboxesRegistration() throws Throwable{
        try {
            register.click_18plus_And_tc();
            ExtentTestManager.logPass("18 Plus and TC Clicked",driver);
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("18 Plus and TC not Clicked", driver);
            throw e2;
        }
    }

    @And("Click Signup Button to submit the signup -Registration")
    public void clickSignupButtonToSubmitTheSignupRegistration() throws Throwable{
        try {
            register.signup_submit();
            ExtentTestManager.logInfo("Signup Submited");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Failed to Submit Signup", driver);
            throw e2;
        }
    }

    @Then("Verify Signup is successfull for {string}")
    public void verifySignupIsSuccessfullFor(String currency) throws Throwable{
        try {
            register.verify_signup_success();
            ExtentTestManager.logPass("Signup Successfull for " +currency+ " User" ,driver);
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Signup not Successfull for " +currency+ " User", driver);
            throw e2;
        }
    }

    @And("Click Ok Button in Signup Success")
    public void clickOkButtonInSignupSuccess() throws Throwable{
        try {
            register.click_ok_in_signup_success();
            ExtentTestManager.logInfo("Ok Clicked in Signup Success");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Ok not Clicked in Signup Success", driver);
            throw e2;
        }
    }

    @And("Fetch the State for the country and compare with original states and territories")
    public void fetchTheStateForTheCountryAndCompareWithOriginalStatesAndTerritories() throws Throwable{
        try {
            register.fetch_the_states_and_compare_with_original();
            if (TestResultStore.isstatecomparisonstatus) {
                ExtentTestManager.logInfo("All States are Correctly Available for Indian Country");
            } else {
                ExtentTestManager.logFail("Some States are not available", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Some States are not available", driver);
            throw e;
        }

    }
}

