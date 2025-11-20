//Calvin
//Sutharson
//03-04-2025
//Login Functionality Full Coverage - iGaming Regression Suite

package StepDefinitions;

import helperclass.HelperClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.apache.poi.ss.formula.functions.T;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.WebDriver;
import pages.Registerpages;
import utils.ExtentTestManager;
import utils.JsonDataReader;
import utils.TestResultStore;

import java.io.IOException;

public class LoginFunctionality {

    private WebDriver driver;
    private Registerpages register;


    @Given("Open {string} Site")
    public void open_site(String tenant) throws IOException, JSONException {
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            // Validate platform exists in JSON
            if (!testData.has(tenant)) {
                throw new IllegalArgumentException("tenant '" + tenant + "' not found in JSON config.");
            }

            // Get site URL dynamically
            String siteUrl = testData.getJSONObject(tenant).getString("siteURL");

            HelperClass.getDriver();
            driver = HelperClass.getDriver();
            driver.manage().window().maximize();
            driver.get(siteUrl);

            ExtentTestManager.logInfo("Opened " + tenant);

        } catch (Exception e) {
            ExtentTestManager.logFail("Failed to open " + tenant, HelperClass.getDriver());
            throw e;
        }
    }

    @Given("Click on login button")
    public void click_on_login_button() throws Throwable {
        try {
            HelperClass.getDriver();
            driver = HelperClass.getDriver();
            register = new Registerpages(driver);
            Thread.sleep(5000);
            register.click_login();
            ExtentTestManager.logInfo("Click Login");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Failed to Click Login ", driver);
            throw e2;
        }
    }

    @And("Enter Valid {string} username -Login {string} for {string}")
    public void enterValidUsernameLoginFor(String currency, String username, String tenant) throws Throwable {
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username '" + username + "' not found in StakeHeroes config.");
            }


            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("validUsername");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("validUsername");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            ExtentTestManager.logInfo("Enter Valid " + currency + " username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Valid " + currency + " username", driver);
            throw e6;
        }
    }

    @And("Enter Valid {string} password -Login {string} for {string}")
    public void enterValidPasswordLoginFor(String currency, String password, String tenant) throws Throwable {
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(password)) {
                throw new IllegalArgumentException("password '" + password + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualValidPasswordLogin = stakeHeroesData.getJSONObject(password).getString("validPassword");

            while (actualValidPasswordLogin == null) {
                actualValidPasswordLogin = stakeHeroesData.getJSONObject(password).getString("validPassword");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualValidPasswordLogin);
            ExtentTestManager.logPass("Enter Valid " + currency + " password", driver);
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Valid " + currency + " password", driver);
            throw e6;
        }
    }


    @And("Click Login button -Login")
    public void clickLoginButtonLogin() throws Throwable {
        try {
            register.click_Submit_login();
            ExtentTestManager.logInfo("Click Submit Login");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Failed to Click Submit Login", driver);
            throw e2;
        }
    }

    @Then("Verify if {string} User login is successful -Login")
    public void verifyIfUserLoginIsSuccessfulLogin(String currency) throws Throwable {
        try {
            register.verify_login_success();
            ExtentTestManager.logPass("Verify " + currency + " User Login Success", driver);
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Login Failed for Valid  " + currency + " User", driver);
            throw e2;
        }
    }

    @And("Scroll down and Click Logout button one -Login")
    public void scrollDownAndClickLogoutButtonOneLogin() throws Throwable {
        try {
            HelperClass.getDriver();
            driver = HelperClass.getDriver();
            register = new Registerpages(driver);
            register.click_logout_one();
            ExtentTestManager.logInfo("Click Logout One");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Logout One Failed", driver);
            throw e2;
        }
    }

    @And("Click Logout button two -Login")
    public void clickLogoutButtonTwoLogin() throws Throwable {
        try {
            register.click_logout_two();
            ExtentTestManager.logInfo("Click Logout two");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Logout two Failed", driver);
            throw e2;
        }
    }

    @And("Click Logout button three -Login")
    public void clickLogoutButtonThreeLogin() throws Throwable {
        try {
            register.click_logout_three();
            ExtentTestManager.logInfo("Click Logout three");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Logout three Failed", driver);
            throw e2;
        }
    }

    @Then("Verify Logout is Successful -Login")
    public void verifyLogoutIsSuccessfulLogin() throws Throwable {
        try {
            register.verify_logout_success();
            Thread.sleep(1000);
            ExtentTestManager.logPass("Verify User Logout Success", driver);
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Logout Failed for User", driver);
            throw e2;
        }
    }

    @And("Enter InValid {string} username -Login {string} for {string}")
    public void enterInValidUsernameLoginFor(String currency, String username, String tenant) throws Throwable {
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username '" + username + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualInValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("inValidUsername");

            while (actualInValidUsernameLogin == null) {
                actualInValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("inValidUsername");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualInValidUsernameLogin);
            ExtentTestManager.logInfo("Enter InValid " + currency + " username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Invalid " + currency + " username", driver);
            throw e6;
        }
    }

    @Then("Verify if Invalid UserName login is not successful -Login {string}")
    public void verifyIfInvalidUserNameLoginIsNotSuccessfulLogin(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("invalidUsernameLogVer");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isInvalidUsernameCheckPassed) {
                ExtentTestManager.logPass("Should Display Username does not Exist Error Message", driver);
            } else {
                ExtentTestManager.logFail("Username does not Exist Error Message not displayed", driver);
            }
        } catch (Exception e) {
            ExtentTestManager.logFail("Username does not Exist Error Message not displayed", driver);
            e.printStackTrace();
            throw e;
        }
    }


    @And("Enter InValid {string} password -Login {string} for {string}")
    public void enterInValidPasswordLoginFor(String currency, String password, String tenant) throws Throwable {
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(password)) {
                throw new IllegalArgumentException("password '" + password + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualInValidPasswordLogin = stakeHeroesData.getJSONObject(password).getString("inValidPassword");

            while (actualInValidPasswordLogin == null) {
                actualInValidPasswordLogin = stakeHeroesData.getJSONObject(password).getString("inValidPassword");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualInValidPasswordLogin);
            ExtentTestManager.logPass("Enter InValid " + currency + " password", driver);
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter InValid " + currency + " password", driver);
            throw e6;
        }
    }

    @Then("Verify if Invalid Password login is not successful -Login {string}")
    public void verifyIfInvalidPasswordLoginIsNotSuccessfulLogin(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("invalidPasswordLogVer");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isInvalidPasswordCheckPassed) {
                ExtentTestManager.logPass("Should Display Invalid Password Error Message", driver);
            } else {
                ExtentTestManager.logFail("Invalid password Error Message not displayed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Invalid password Error Message not displayed", driver);
            throw e;
        }
    }

    @Then("Verify if Invalid Username and Invalid Password login is not successful -Login {string}")
    public void verifyIfInvalidUsernameAndInvalidPasswordLoginIsNotSuccessfulLogin(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("invalidUserAndPasswordLogVer");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isinvaliduserandpasswordcheckpassed) {
                ExtentTestManager.logPass("Should Display Username does not Exist Error Message", driver);
            } else {
                ExtentTestManager.logFail("Username does not Exist Error Message not displayed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Username does not Exist Error Message not displayed", driver);
            throw e;
        }
    }

    @Then("Verify if Valid Username with Empty Password login is not successful -Login {string}")
    public void verifyIfValidUsernameWithEmptyPasswordLoginIsNotSuccessfulLogin(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("emptyPassVer");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isemptypasswordcheckstatus) {
                ExtentTestManager.logPass("Should Display Enter a password Error Message", driver);
            } else {
                ExtentTestManager.logFail("Enter a Password Error Message not displayed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Enter a Password Error Message not displayed", driver);
            throw e;
        }
    }

    @Then("Verify if  InValid Username with Empty Password login is not successful -Login {string}")
    public void verifyIfInValidUsernameWithEmptyPasswordLoginIsNotSuccessfulLogin(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("emptyPassVer");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isemptypasswordcheckstatus) {
                ExtentTestManager.logPass("Should Display Enter a password Error Message", driver);
            } else {
                ExtentTestManager.logFail("Enter a Password Error Message not displayed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Enter a Password Error Message not displayed", driver);
            throw e;
        }
    }


    @Then("Verify if Empty UserName with  Password login is not successful -Login {string}")
    public void verifyIfEmptyUserNameWithPasswordLoginIsNotSuccessfulLogin(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("emptyUserVer");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isemptyusernamecheckstatus) {
                ExtentTestManager.logPass("Should Display Enter a Username Error Message", driver);
            } else {
                ExtentTestManager.logFail("Enter a Username Error Message not displayed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Enter a Username Error Message not displayed", driver);
            throw e;
        }
    }

    @Then("Verify if Empty UserName and empty Password login is not successful -Login {string}")
    public void verifyIfEmptyUserNameAndEmptyPasswordLoginIsNotSuccessfulLogin(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("emptyUserAndPassVer");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isemptyuserandpasscheckstatus) {
                ExtentTestManager.logPass("Should Display Enter a Username and Enter a Password Error Message", driver);
            } else {
                ExtentTestManager.logFail("Enter a Username and Enter a Password Error  Message not displayed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Enter a Username and Enter a Password Error  Message not displayed", driver);
            throw e;
        }
    }

    @And("Enter below six inputs in Username text box -Login {string} {string}")
    public void enterBelowSixInputsInUsernameTextBoxLogin(String username, String tenant) throws Throwable {
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username '" + username + "' not found in StakeHeroes config.");
            }


            // Get site URL dynamically
            String actualUsernameLogin = stakeHeroesData.getJSONObject(username).getString("minUsernameValue");

            while (actualUsernameLogin == null) {
                actualUsernameLogin = stakeHeroesData.getJSONObject(username).getString("minUsernameValue");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualUsernameLogin);
            ExtentTestManager.logInfo("Enter Below 6 Inputs in  username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter  Below 6 Inputs  in username", driver);
            throw e6;
        }
    }

    @Then("Verify Username text box throws Error Message {string}")
    public void verifyUsernameTextBoxThrowsErrorMessage(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("minValueUsername");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isminvalueusernamestatus) {
                ExtentTestManager.logPass("Should Display Username must contain at least 6 characters Error Message", driver);
            } else {
                ExtentTestManager.logFail("Username must contain at least 6 characters Error Message not displayed", driver);
            }
        } catch (Exception e) {
            ExtentTestManager.logFail("Username must contain at least 6 characters Error Message not displayed", driver);
            e.printStackTrace();
            throw e;
        }
    }

    @And("Enter below six inputs in Password text box -Login {string} {string}")
    public void enterBelowSixInputsInPasswordTextBoxLogin(String password, String tenant) throws Throwable {
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(password)) {
                throw new IllegalArgumentException("password '" + password + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(password).getString("minPassValue");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(password).getString("minPassValue");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            ExtentTestManager.logInfo("Enter password with below 6 inputs");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with below 6 inputs", driver);
            throw e6;
        }
    }

    @Then("Verify Password text box throws Error Message {string}")
    public void verifyPasswordTextBoxThrowsErrorMessage(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("minValuePassword");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isminvalpasswordstatus) {
                ExtentTestManager.logPass("Should Display Password must contain at least 6 characters Error Message", driver);
            } else {
                ExtentTestManager.logFail("Password must contain at least 6 characters Error Message not displayed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Password must contain at least 6 characters Error Message not displayed", driver);
            throw e;
        }
    }

    @And("Enter more than twentyfive inputs in Username text box -Login {string}{string}")
    public void enterMoreThanTwentyfiveInputsInUsernameTextBoxLogin(String username, String tenant) throws Throwable {
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username '" + username + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualUsernameLogin = stakeHeroesData.getJSONObject(username).getString("maxUsernameValue");

            while (actualUsernameLogin == null) {
                actualUsernameLogin = stakeHeroesData.getJSONObject(username).getString("maxUsernameValue");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualUsernameLogin);
            ExtentTestManager.logInfo("Enter More than 25 Inputs in username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter More than 25 Inputs in username", driver);
            throw e6;
        }
    }

    @Then("Verify if Username text box has twenty five inputs {string}")
    public void verifyIfUsernameTextBoxHasTwentyFiveInputs(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("maxValueUsername");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.ismaxvalueusernamestatus) {
                ExtentTestManager.logPass("Username is exactly 25 characters as expected and it is not acceped more than 25", driver);
            } else {
                ExtentTestManager.logFail("Username length validation failed. Expected: 25, But Found more than 25:", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Username length validation failed. Expected: 25, But Found more than 25:", driver);
            throw e;
        }
    }

    @And("Enter more than twenty  inputs in Password text box -Login {string}{string}")
    public void enterMoreThanTwentyInputsInPasswordTextBoxLogin(String password, String tenant) throws Throwable{
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(password)) {
                throw new IllegalArgumentException("password '" + password + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(password).getString("maxPassValue");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(password).getString("maxPassValue");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            ExtentTestManager.logInfo("Enter password with above 20 inputs");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with above 20 inputs", driver);
            throw e6;
        }
    }

    @Then("Verify if Password text box has twenty inputs {string}")
    public void verifyIfPasswordTextBoxHasTwentyInputs(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("maxValuePassword");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.ismaxvaluepasswordstatus) {
                ExtentTestManager.logPass("Password is exactly 20 characters as expected and it is not acceped more than 20", driver);
            } else {
                ExtentTestManager.logFail("Password length validation failed. Expected: 20, But Found more than 20", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Password length validation failed. Expected: 20, But Found more than 20", driver);
            throw e;
        }
    }


    @And("Clear the Old Inputs and Enter the exact six inputs {string} {string}")
    public void clearTheOldInputsAndEnterTheExactSixInputs(String exactver, String tenant) throws Throwable{
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(exactver)) {
                throw new IllegalArgumentException("exactver '" + exactver + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actual = stakeHeroesData.getJSONObject(exactver).getString("exactSix");

            while (actual == null) {
                actual = stakeHeroesData.getJSONObject(exactver).getString("exactSix");
            }
            Thread.sleep(1000);
            register.clear_and_enter_exactsix(actual);
            ExtentTestManager.logInfo("Clear the Error Message Inputs and Enter the Valid Inputs");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Cleared the Error Message Inputs and failed to Enter the Valid Inputs", driver);
            throw e6;
        }


    }

    @Then("Verify the error message removed {string}")
    public void verifyTheErrorMessageRemoved(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("exactSix");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isexactsixstatus) {
                ExtentTestManager.logPass("Values get accepted in both username and password text box ", driver);
            } else {
                ExtentTestManager.logFail("Values not gets accepted in both username and password text box", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Values not gets accepted in both username and password text box", driver);
            throw e;
        }
    }

    @And("Enter the exact six inputs {string} {string}")
    public void enterTheExactSixInputs(String exactver, String tenant) throws Throwable{
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(exactver)) {
                throw new IllegalArgumentException("exactver '" + exactver + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actual = stakeHeroesData.getJSONObject(exactver).getString("exactSix");

            while (actual == null) {
                actual = stakeHeroesData.getJSONObject(exactver).getString("exactSix");
            }
            Thread.sleep(1000);
            register.enter_exactsix(actual);
            ExtentTestManager.logInfo("Enter the Exact 6 Inputs");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter the Exact 6 Inputs", driver);
            throw e6;
        }
    }
    @And("Enter the username text box with Alphanumeric Value {string} {string}")
    public void enterTheUsernameTextBoxWithAlphanumericValue(String username, String tenant) throws Throwable {
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username Alphanumeric '" + username + "' not found in StakeHeroes config.");
            }


            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("alphaNumeric");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("alphaNumeric");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            register.click_password();
            ExtentTestManager.logInfo("Enter AlphaNumeric Value in username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter AlphaNumeric Value in username", driver);
            throw e6;
        }
    }

    @Then("Verify Error Message not displayed for valid inputs in username textbox {string}")
    public void verifyErrorMessageNotDisplayedForValidInputsInUsernameTextbox(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("errorMessageNotDisplayed");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.iserrormessagenotdisplayedstatus) {
                ExtentTestManager.logPass("Error Message not displayed ", driver);
            } else {
                ExtentTestManager.logFail("Error message is displayed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Error message is displayed", driver);
            throw e;
        }
    }

    @And("Enter the username text box with Alphabets Value {string} {string}")
    public void enterTheUsernameTextBoxWithAlphabetsValue(String usernamealphabets, String tenant) throws Throwable {
        try {
            register.clear_username();
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(usernamealphabets)) {
                throw new IllegalArgumentException("usernamealphabets '" + usernamealphabets + "' not found in StakeHeroes config.");
            }


            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernamealphabets).getString("alphabets");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernamealphabets).getString("alphabets");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            register.click_password();
            ExtentTestManager.logInfo("Enter Alphabets Value in username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Alphabets Value in username", driver);
            throw e6;
        }
    }

    @And("Enter the username text box with Numerics Value {string} {string}")
    public void enterTheUsernameTextBoxWithNumericsValue(String usernamenumeric, String tenant) throws Throwable {
        try {
            register.clear_username();
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(usernamenumeric)) {
                throw new IllegalArgumentException("usernamenumeric '" + usernamenumeric + "' not found in StakeHeroes config.");
            }


            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernamenumeric).getString("numeric");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernamenumeric).getString("numeric");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            register.click_password();
            ExtentTestManager.logInfo("Enter Numeric Value in username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Numeric Value in username", driver);
            throw e6;
        }
    }

    @Then("Verify Enter a Valid Username Error Message should display {string}")
    public void verifyEnterAValidUsernameErrorMessageShouldDisplay(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("enterAValidUsername");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isenteravalidusernamestatus) {
                ExtentTestManager.logPass("Should Display Enter a Valid Username Error Message", driver);
            } else {
                ExtentTestManager.logFail("Enter a Valid Username Error Message not displayed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Enter a Valid Username Error Message not displayed", driver);
            throw e;
        }
    }

    @And("Enter the username text box with Special Character Value {string} {string}")
    public void enterTheUsernameTextBoxWithSpecialCharacterValue(String usernamespecialchar, String tenant) throws Throwable {
        try {
            register.clear_username();
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(usernamespecialchar)) {
                throw new IllegalArgumentException("usernamespecialchar '" + usernamespecialchar + "' not found in StakeHeroes config.");
            }


            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernamespecialchar).getString("specialChar");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernamespecialchar).getString("specialChar");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            register.click_password();
            ExtentTestManager.logInfo("Enter specialChar Value in username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter specialChar Value in username", driver);
            throw e6;
        }
    }

    @Then("Verify username text box should not have special characters {string}")
    public void verifyUsernameTextBoxShouldNotHaveSpecialCharacters(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("emptyVerify");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isemptyverifystatus) {
                ExtentTestManager.logPass("Username field is empty  as expected ", driver);
            } else {
                ExtentTestManager.logFail("Username field is not empty and have special char", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Username field is not empty and have special char", driver);
            throw e;
        }
    }

    @And("Enter the username text box with BlankSpace Value {string}{string}")
    public void enterTheUsernameTextBoxWithBlankSpaceValue(String usernameblankspace, String tenant) throws Throwable {
        try {
            register.clear_username();
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(usernameblankspace)) {
                throw new IllegalArgumentException("usernameblankspace '" + usernameblankspace + "' not found in StakeHeroes config.");
            }
            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernameblankspace).getString("blankSpace");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernameblankspace).getString("blankSpace");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            register.click_password();
            ExtentTestManager.logInfo("Enter BlankSpace Value in username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter BlankSpace Value in username", driver);
            throw e6;
        }
    }

    @Then("Verify username text box should not have BlankSpace {string}")
    public void verifyUsernameTextBoxShouldNotHaveBlankSpace(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("emptyVerify");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isemptyverifystatus) {
                ExtentTestManager.logPass("Username field is empty  as expected ", driver);
            } else {
                ExtentTestManager.logFail("Username field is not empty and have Blank Space", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Username field is not empty and have Blank Space", driver);
            throw e;
        }
    }

    @And("Enter the username text box with Emojies Value {string} {string}")
    public void enterTheUsernameTextBoxWithEmojiesValue(String usernameemojies, String tenant) throws Throwable {
        try {
            register.clear_username();
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(usernameemojies)) {
                throw new IllegalArgumentException("usernameemojies '" + usernameemojies + "' not found in StakeHeroes config.");
            }
            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernameemojies).getString("emojies");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernameemojies).getString("emojies");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            register.click_password();
            ExtentTestManager.logInfo("Enter Emojies Value in username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Emojies Value in username", driver);
            throw e6;
        }
    }

    @Then("Verify username text box should not have Emojies{string}")
    public void verifyUsernameTextBoxShouldNotHaveEmojies(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("emptyVerify");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isemptyverifystatus) {
                ExtentTestManager.logPass("Username field is empty  as expected ", driver);
            } else {
                ExtentTestManager.logFail("Username field is not empty and have Emojies", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Username field is not empty and have Emojies", driver);
            throw e;
        }
    }

    @And("Enter the username text box with Other Language Value {string}{string}")
    public void enterTheUsernameTextBoxWithOtherLanguageValue(String usernameotherlang, String tenant) throws Throwable {
        try {
            register.clear_username();
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(usernameotherlang)) {
                throw new IllegalArgumentException("usernameotherlang '" + usernameotherlang + "' not found in StakeHeroes config.");
            }
            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernameotherlang).getString("otherLang");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernameotherlang).getString("otherLang");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            register.click_password();
            ExtentTestManager.logInfo("Enter Other Lang Value in username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Other Lang Value in username", driver);
            throw e6;
        }
    }

    @Then("Verify username text box should not have OtherLanguage{string}")
    public void verifyUsernameTextBoxShouldNotHaveOtherLanguage(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("emptyVerify");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isemptyverifystatus) {
                ExtentTestManager.logPass("Username field is empty  as expected ", driver);
            } else {
                ExtentTestManager.logFail("Username field is not empty and have Other Language Value", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Username field is not empty and have Other Language Value", driver);
            throw e;
        }
    }

    @And("Enter the username text box with Combination of all Value {string} {string}")
    public void enterTheUsernameTextBoxWithCombinationOfAllValue(String usernamecomb, String tenant) throws Throwable {
        try {
            register.clear_username();
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(usernamecomb)) {
                throw new IllegalArgumentException("usernamecomb '" + usernamecomb + "' not found in StakeHeroes config.");
            }
            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernamecomb).getString("combiOfAll");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(usernamecomb).getString("combiOfAll");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            register.click_password();
            ExtentTestManager.logInfo("Enter Combination Of All Value in username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Combination Of All Value in username", driver);
            throw e6;
        }
    }

    @Then("Verify username text box should not have Combination of all and it should accept only alphabets and numerics {string}")
    public void verifyUsernameTextBoxShouldNotHaveCombinationOfAllAndItShouldAcceptOnlyAlphabetsAndNumerics(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("alphanumericVerify");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isalphanumericVerifystatus) {
                ExtentTestManager.logPass("Username contains only alphabets and numbers", driver);
            } else {
                ExtentTestManager.logFail("Username contains invalid characters ", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Username contains invalid characters", driver);
            throw e;
        }

    }

    @And("Enter the password text box with Alphanumeric Value {string} {string}")
    public void enterThePasswordTextBoxWithAlphanumericValue(String password, String tenant) throws Throwable{
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(password)) {
                throw new IllegalArgumentException("password '" + password + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(password).getString("alphaNumeric");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(password).getString("alphaNumeric");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            ExtentTestManager.logInfo("Enter password with AlphaNumeric");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with AlphaNumeric", driver);
            throw e6;
        }
    }

    @Then("Verify Error Message displayed for alphanumeric inputs in password textbox {string}")
    public void verifyErrorMessageNotDisplayedForAlphanumericInputsInPasswordTextbox(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("alphanumericVerifyPass");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isalphanumericVerifyPassstatus) {
                ExtentTestManager.logPass("Password Text box accepted Alphanumeric but displayed Enter a Valid Password Error Message", driver);
            } else {
                ExtentTestManager.logFail("Password Text box accepted Alphanumeric and does not showed Enter a Valid Password", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Password Text box does not accepted Alphanumeric and does not showed Enter a Valid Password", driver);
            throw e;
        }
    }

    @And("Enter the Password text box with Alphabets Value {string} {string}")
    public void enterThePasswordTextBoxWithAlphabetsValue(String passwordalphabets, String tenant) throws Throwable{
        try {

            register.clear_password();
            register.click_password();
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(passwordalphabets)) {
                throw new IllegalArgumentException("passwordalphabets '" + passwordalphabets + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(passwordalphabets).getString("alphabets");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(passwordalphabets).getString("alphabets");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            register.click_username();
            ExtentTestManager.logInfo("Enter password with Alphabets");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with Alphabets", driver);
            throw e6;
        }

    }

    @Then("Verify Error Message displayed for Alphabet inputs in password textbox {string}")
    public void verifyErrorMessageNotDisplayedForAlphabetInputsInPasswordTextbox(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("alphabetVerifyPass");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isalphabetVerifyPassstatus) {
                ExtentTestManager.logPass("Password Text box accepted Alphabets and displayed Enter a Valid Password Error Message", driver);
            } else {
                ExtentTestManager.logFail("Password Text box  accepted Alphabets but does not displayed Enter a Valid Password Error Message", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Password Text box  accepted Alphabets but does not displayed Enter a Valid Password Error Message", driver);
            throw e;
        }
    }
    @And("Enter the Password text box with Numeric Value {string} {string}")
    public void enterThePasswordTextBoxWithNumericValue(String passwordnumeric, String tenant) throws Throwable{
        try {
            // Load JSON data
            register.clear_password();
            register.click_password();
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(passwordnumeric)) {
                throw new IllegalArgumentException("passwordnumeric '" + passwordnumeric + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(passwordnumeric).getString("numeric");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(passwordnumeric).getString("numeric");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            register.click_username();
            ExtentTestManager.logInfo("Enter password with Numeric");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with Numeric", driver);
            throw e6;
        }
    }

    @Then("Verify Error Message displayed for Numeric inputs in password textbox {string}")
    public void verifyErrorMessageNotDisplayedForNumericInputsInPasswordTextbox(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("numericVerifyPass");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isnumericVerifyPassstatus) {
                ExtentTestManager.logPass("Password Text box accepted Numeric and displayed Enter a Valid Password Error Message", driver);
            } else {
                ExtentTestManager.logFail("Password Text box accepted Numeric and does not displayed Enter a Valid Password Error Message", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Password Text box accepted Numeric and does not displayed Enter a Valid Password Error Message", driver);
            throw e;
        }
    }

    @And("Enter the Password text box with Special Characters Value {string} {string}")
    public void enterThePasswordTextBoxWithSpecialCharactersValue(String passwordspecialchar, String tenant) throws Throwable {
        try {
            // Load JSON data
            register.clear_password();
            register.click_password();
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(passwordspecialchar)) {
                throw new IllegalArgumentException("passwordnumeric '" + passwordspecialchar + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(passwordspecialchar).getString("specialChar");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(passwordspecialchar).getString("specialChar");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            register.click_username();
            ExtentTestManager.logInfo("Enter password with special Char");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with special Char", driver);
            throw e6;
        }

    }

    @Then("Verify Error Message displayed for Special Characters inputs in password textbox {string}")
    public void verifyErrorMessageNotDisplayedForSpecialCharactersInputsInPasswordTextbox(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("specialcharVerifyPass");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isspecialcharVerifyPassstatus) {
                ExtentTestManager.logPass("Password Text box accepted Special char and displayed Enter a Valid Password", driver);
            } else {
                ExtentTestManager.logFail("Password Text box  accepted Special char and does not Displayed Enter a Valid Password ", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Password Text box  accepted Special char and does not Displayed Enter a Valid Password", driver);
            throw e;
        }
    }

    @And("Enter the Password text box with Blank Space Value {string} {string}")
    public void enterThePasswordTextBoxWithBlankSpaceValue(String passwordblankspace, String tenant) throws Throwable{
        try {
            // Load JSON data
            register.clear_password();
            register.click_password();
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(passwordblankspace)) {
                throw new IllegalArgumentException("passwordblankspace '" + passwordblankspace + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(passwordblankspace).getString("blankSpace");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(passwordblankspace).getString("blankSpace");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            register.click_username();
            ExtentTestManager.logInfo("Enter password with Blank Space");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with Blank Space", driver);
            throw e6;
        }
    }

    @Then("Verify Error Message not displayed for Blank Space inputs in password textbox {string}")
    public void verifyErrorMessageNotDisplayedForBlankSpaceInputsInPasswordTextbox(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("nospaceVerifyPass");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isnospaceVerifyPassstatus) {
                ExtentTestManager.logPass("Blank Space was not accepted as expected", driver);
            } else {
                ExtentTestManager.logFail("Blank Space was  accepted", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Blank Space was  accepted", driver);
            throw e;
        }
    }

    @And("Enter the Password text box with Emojies  Value {string} {string}")
    public void enterThePasswordTextBoxWithEmojiesValue(String passwordemojies, String tenant) throws Throwable{
        try {
            // Load JSON data
            register.clear_password();
            register.click_password();
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(passwordemojies)) {
                throw new IllegalArgumentException("passwordemojies '" + passwordemojies + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(passwordemojies).getString("emojies");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(passwordemojies).getString("emojies");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            register.click_username();
            ExtentTestManager.logInfo("Enter password with Emojies");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with Emojies", driver);
            throw e6;
        }
    }

    @Then("Verify Error Message not displayed for Emojies inputs in password textbox {string}")
    public void verifyErrorMessageNotDisplayedForEmojiesInputsInPasswordTextbox(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("emojiVerifyPass");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isemojiVerifyPassstatus) {
                ExtentTestManager.logPass("Password Text Box does not accepted Emojies", driver);
            } else {
                ExtentTestManager.logFail("Password Text Box accepted Emojies", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Password Text Box accepted Emojies", driver);
            throw e;
        }
    }

    @And("Enter the Password text box with Other Lang  Value {string} {string}")
    public void enterThePasswordTextBoxWithOtherLangValue(String passwordotherlang, String tenant) throws Throwable{
        try {
            // Load JSON data
            register.clear_password();
            register.click_password();
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(passwordotherlang)) {
                throw new IllegalArgumentException("passwordotherlang '" + passwordotherlang + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(passwordotherlang).getString("otherLang");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(passwordotherlang).getString("otherLang");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            register.click_username();
            ExtentTestManager.logInfo("Enter password with Other Lang");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with Other Lang", driver);
            throw e6;
        }
    }

    @Then("Verify Error Message not displayed for Other Lang inputs in password textbox {string}")
    public void verifyErrorMessageNotDisplayedForOtherLangInputsInPasswordTextbox(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("tamilVerifyPass");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.istamilVerifyPassstatus) {
                ExtentTestManager.logPass("Password Text box does not accepted other language values", driver);
            } else {
                ExtentTestManager.logFail("Password Text box  accepted other language values", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Password Text box  accepted other language values", driver);
            throw e;
        }
    }

    @And("Enter the Password text box with Combination of all Value {string} {string}")
    public void enterThePasswordTextBoxWithCombinationOfAllValue(String passwordcomb, String tenant) throws Throwable{
        try {
            // Load JSON data
            register.clear_password();
            register.click_password();
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(passwordcomb)) {
                throw new IllegalArgumentException("passwordcomb '" + passwordcomb + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualPasswordLogin = stakeHeroesData.getJSONObject(passwordcomb).getString("combiOfAll");

            while (actualPasswordLogin == null) {
                actualPasswordLogin = stakeHeroesData.getJSONObject(passwordcomb).getString("combiOfAll");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualPasswordLogin);
            register.click_username();
            ExtentTestManager.logInfo("Enter password with Combination of all values");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter password with Combination of all values", driver);
            throw e6;
        }
    }

    @Then("Verify password text box should have all the values except Blank {string}")
    public void verifyPasswordTextBoxShouldHaveAllTheValuesExceptBlank(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("validPassVerify");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isvalidpassstatus) {
                ExtentTestManager.logPass("Password Text box accepted only Upper Case,Small Case,Numeric and Special Characters Only", driver);
            } else {
                ExtentTestManager.logFail("Password Text box accepted all values", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Password Text box accepted all values", driver);
            throw e;
        }
    }

    @And("then Verify Login Text is displayed in Login Page")
    public void thenVerifyLoginTextIsDisplayedInLoginPage() throws Throwable {
        try {
            register.verify_login_text_in_login_page();
            ExtentTestManager.logInfo("Login Text Displayed in Login Page");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Login Text Not Displayed", driver);
            throw e2;
        }

    }

    @And("then Verify Username Textbox is displayed and Enterable in Login Page {string} {string}")
    public void thenVerifyUsernameTextboxIsDisplayedAndEnterableInLoginPage(String username, String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username '" + username + "' not found in StakeHeroes config.");
            }
            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("validUsername");
            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("validUsername");
            }
            register.verify_username_textbox_is_displayed_and_has_value(actualValidUsernameLogin);
            if (TestResultStore.isuservisiblestatus) {
                ExtentTestManager.logPass("Username textbox is displayed and it is enterable", driver);
            } else {
                ExtentTestManager.logFail("Username textbox is not displayed and it is not enterable", driver);
            }
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Username textbox is not displayed and it is not enterable", driver);
            throw e2;
        }
    }

    @And("then Verify Password Textbox is displayed and Enterable in Login Page {string} {string}")
    public void thenVerifyPasswordTextboxIsDisplayedAndEnterableInLoginPage(String password, String tenant) throws Throwable{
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
            register.verify_password_textbox_is_displayed_and_has_value(actualValidPasswordLogin);
            if (TestResultStore.ispassvisiblestatus) {
                ExtentTestManager.logPass("password textbox is displayed and it is enterable", driver);
            } else {
                ExtentTestManager.logFail("password textbox is not displayed and it is not enterable", driver);
            }
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("password textbox is not displayed and it is not enterable", driver);
            throw e6;
        }
    }

    @And("then Verify Login Button is displayed and Clickable in Login Page")
    public void thenVerifyLoginButtonIsDisplayedAndClickableInLoginPage() throws Throwable {
        try {
            register.verify_login_button_displayed_and_clickable();
            ExtentTestManager.logInfo("Login Button is displayed and clickable");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Login Button is not displayed and not clickable", driver);
            throw e2;
        }
    }

    @And("then Verify Forgot Password link is displayed and Clickable and then Navigate to Forgot Password in Login Page")
    public void thenVerifyForgotPasswordLinkIsDisplayedAndClickableAndThenNavigateToForgotPasswordInLoginPage() throws Throwable {
        try {
            register.verify_forget_password_button_displayed_and_navigate_to_forgot_password_page_upon_click();
            ExtentTestManager.logInfo("Forgot Password Button  is displayed and it is navigating to Forgot Password Page upon click");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Forgot Password Button  is not displayed and it is not navigating to Forgot Password Page upon click", driver);
            throw e2;
        }
    }

    @And("then Verify Signup Button is displayed and Clickable and then Navigate to Signup Page in Login Page")
    public void thenVerifySignupButtonIsDisplayedAndClickableAndThenNavigateToSignupPageInLoginPage() throws Throwable {
        try {
            register.verify_Signup_button_displayed_and_navigate_to_signup_password_page_upon_click_in_LoginPage();
            ExtentTestManager.logInfo("SignUp  Button  is displayed and it is navigating to Signup Page upon click");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Signup  Button  is not displayed and it is not navigating to Signup Page upon click", driver);
            throw e2;
        }
    }

    @And("Welcome Messages is displayed in Login Page")
    public void welcomeMessagesIsDisplayedInLoginPage() throws Throwable {
        try {
            register.verify_Welcome_Message_in_LoginPage();
            ExtentTestManager.logInfo("Welcome Message Displayed in Login Page");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Welcome Message Not Displayed in Login Page", driver);
            throw e2;
        }
    }

    @And("then Close Button is displayed and Close the login page upon clicking")
    public void thenCloseButtonIsDisplayedAndCloseTheLoginPageUponClicking() throws Throwable {
        try {
            register.verify_close_button_in_login_displayed_and_close_login_upon_click();
            ExtentTestManager.logInfo("Close Button is displayed and gets Closed upon Click");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Close Button is not displayed and not Closed upon Click", driver);
            throw e2;
        }
    }

    @And("Enter Valid {string} username with Small Case letters -Login {string} {string}")
    public void enterValidUsernameWithSmallCaseLettersLogin(String currency, String username, String tenant) throws Throwable{
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username '" + username + "' not found in StakeHeroes config.");
            }


            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("smallUsername");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("smallUsername");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            ExtentTestManager.logInfo("Enter Valid " + currency + " username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Valid " + currency + " username", driver);
            throw e6;
        }
    }

    @Then("Verify if {string} User login is successful for small letters -Login")
    public void verifyIfUserLoginIsSuccessfulForSmallLettersLogin(String currency) throws Throwable {
        try {
            register.verify_login_success();
            ExtentTestManager.logPass("Verify " + currency + " User Login Success with small case letters", driver);
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Login Failed for Valid  " + currency + " User with small case Letters", driver);
            throw e2;
        }
    }

    @Then("Verify if {string} User login is successful for upper Case letters -Login")
    public void verifyIfUserLoginIsSuccessfulForUpperCaseLettersLogin(String currency) throws Throwable {
        try {
            register.verify_login_success();
            ExtentTestManager.logPass("Verify " + currency + " User Login Success with Upper case letters", driver);
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Login Failed for Valid  " + currency + " User with upper case Letters", driver);
            throw e2;
        }
    }

    @And("Enter Valid {string} username with Upper Case letters -Login {string} {string}")
    public void enterValidUsernameWithUpperCaseLettersLogin(String currency, String username, String tenant) throws Throwable{
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username '" + username + "' not found in StakeHeroes config.");
            }


            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("upperUsername");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("upperUsername");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            ExtentTestManager.logInfo("Enter Valid " + currency + " username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Valid " + currency + " username", driver);
            throw e6;
        }
    }
    @Then("switch the tab {string}")
    public void switchTheTab(String sessionUrl) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();

            // Validate platform exists in JSON
            if (!testData.has(sessionUrl)) {
                throw new IllegalArgumentException("sessionUrl '" + sessionUrl + "' not found in JSON config.");
            }

            // Get site URL dynamically
            String siteUrl = testData.getJSONObject(sessionUrl).getString("siteURL");
            register.switchToNewTabWithSameSession(siteUrl);
            ExtentTestManager.logInfo("Switched to new tab and opened  site: ");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Failed to open or switch to new tab with session", driver);
            throw e2;
        }
    }

    @Then("load the {string} Site in new tab")
    public void loadTheSiteInNewTab(String tenant) throws Throwable {
        // Load JSON data
        JSONObject testData = JsonDataReader.loadTestData();
        // Validate platform exists in JSON
        if (!testData.has(tenant)) {
            throw new IllegalArgumentException("tenant '" + tenant + "' not found in JSON config.");
        }
        // Get site URL dynamically
        String siteUrl = testData.getJSONObject(tenant).getString("siteURL");
        driver.get(siteUrl);
    }

    @And("Switch Back to old tab and refresh the tab")
    public void switchBackToOldTabandrefreshthetab() throws Throwable {
        try {
            register.switchToOriginalTabAndRefresh();
            ExtentTestManager.logInfo("Switched back to original tab and refreshed the page and Closed the Exisiting Tab");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Failed to switch, refresh or close tab", driver);
            throw e2;
        }
    }

    @Then("Verify Session got expired in this tab too")
    public void verifySessionGotExpiredInThisTabToo() throws Throwable {
        try {
            register.verifysessionexpiryerrormessageontabs();
            ExtentTestManager.logPass("Session Error  Message Displayed when Logout on different tab", driver);
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Session Error  Message not Displayed when Logout on different tab", driver);
            throw e2;
        }
    }


    @And("Open and switch the window {string}")
    public void openAndSwitchTheWindow(String tenant) throws Throwable {
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            if (!testData.has(tenant)) {
                throw new IllegalArgumentException("sessionUrl '" + tenant + "' not found in JSON config.");
            }
            String siteUrl = testData.getJSONObject(tenant).getString("siteURL");
            register.switchToNewWindowWithSameSession(siteUrl);
            ExtentTestManager.logInfo("Switched to new window and opened site:");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Failed to open or switch to new window with session", driver);
            throw e2;
        }
    }

    @And("Switch Back to old window and refresh the window")
    public void switchBackToOldWindowAndRefreshTheWindow() throws Throwable {
        try {
            register.switchToOriginalWindowAndRefresh();
            ExtentTestManager.logInfo("Switched back to original window and refreshed the page and switched to new window.");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Failed to switch, refresh, or close window", driver);
            throw e2;
        }
    }

    @Then("Verify Session got expired in this window")
    public void verifySessionGotExpiredInThisWindow() throws Throwable {
        try {
            register.verifysessionexpiryerrormessageonwindow();
            ExtentTestManager.logPass("Session Error  Message Displayed when Logout on different window", driver);
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Session Error  Message not Displayed when Logout on different window", driver);
            throw e2;
        }
    }

    @Then("Verify the error message removed in End {string}")
    public void verifyTheErrorMessageRemovedInEnd(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("exactSix");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isexactsixstatus) {
                ExtentTestManager.logPass("Error Message displayed first and its removed", driver);
            } else {
                ExtentTestManager.logFail("Error Message displayed first and it not removed", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Error Message displayed first and it not removed", driver);
            throw e;
        }
    }

    @Then("Verify Upon Click Tab it should moves only inside the login form")
    public void verifyUponClickTabItShouldMovesOnlyInsideTheLoginForm() throws Throwable {
        try {
            register.perform_tab();
            if (TestResultStore.isTabStatus) {
                ExtentTestManager.logPass("Cursor moved only inside Login Page while click tab", driver);
            } else {
                ExtentTestManager.logFail("Cursor moved only outside Login Page while click tab", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Cursor moved only outside  Login Page while click tab", driver);
            throw e;
        }
    }

    @Then("Verify Upon Click Shift plus Tab it should moves only inside the login form in backward")
    public void verifyUponClickShiftPlusTabItShouldMovesOnlyInsideTheLoginFormInBackward() throws Throwable {
        try {
            register.perform_shift_tab();
            if (TestResultStore.isshiftTabStatus) {
                ExtentTestManager.logPass("Cursor moved only inside Login Page while click shift plus tab in Backward", driver);
            } else {
                ExtentTestManager.logFail("Cursor moved only outside Login Page while click shift plus tab in Backward", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Cursor moved only outside Login Page while click shift plus tab in Backward", driver);
            throw e;
        }
    }

    @And("Click Session ok button")
    public void clickSessionOkButton() throws Throwable {
        try {
            register.sessionexpiryokbutton();
            ExtentTestManager.logInfo("Session Expiry Ok button Clicked");
        } catch (Exception e2) {
            e2.getMessage();
            e2.printStackTrace();
            ExtentTestManager.logFail("Session Expiry Ok button not Clicked", driver);
            throw e2;
        }
    }

    @And("Enter Blocked username -Login {string} for {string}")
    public void enterBlockedUsernameLoginFor(String username, String tenant) throws Throwable{
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);

            if (!stakeHeroesData.has(username)) {
                throw new IllegalArgumentException("username '" + username + "' not found in StakeHeroes config.");
            }


            // Get site URL dynamically
            String actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("blockedUsername");

            while (actualValidUsernameLogin == null) {
                actualValidUsernameLogin = stakeHeroesData.getJSONObject(username).getString("validUsername");
            }
            Thread.sleep(1000);
            register.enter_username_login(actualValidUsernameLogin);
            ExtentTestManager.logInfo("Enter Blocked  username");
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Blocked  username", driver);
            throw e6;
        }
    }

    @And("Enter Valid password -Login {string} for {string}")
    public void enterValidPasswordLoginFor(String password, String tenant) throws Throwable{
        try {
            // Load JSON data
            JSONObject testData = JsonDataReader.loadTestData();

            JSONObject stakeHeroesData = testData.getJSONObject(tenant);


            if (!stakeHeroesData.has(password)) {
                throw new IllegalArgumentException("password '" + password + "' not found in StakeHeroes config.");
            }

            // Get site URL dynamically
            String actualValidPasswordLogin = stakeHeroesData.getJSONObject(password).getString("validPassword");

            while (actualValidPasswordLogin == null) {
                actualValidPasswordLogin = stakeHeroesData.getJSONObject(password).getString("validPassword");
            }
            Thread.sleep(1000);
            register.enter_password_login(actualValidPasswordLogin);
            ExtentTestManager.logPass("Enter Valid password", driver);
        } catch (Exception e6) {
            e6.getMessage();
            e6.printStackTrace();
            ExtentTestManager.logFail("Failed to Enter Valid  password", driver);
            throw e6;
        }
    }

    @Then("Verify if  User login is not successful for block User-Login {string}")
    public void verifyIfUserLoginIsNotSuccessfulForBlockUserLogin(String tenant) throws Throwable{
        try {
            JSONObject testData = JsonDataReader.loadTestData();
            JSONObject stakeHeroesData = testData.getJSONObject(tenant);
            String type = stakeHeroesData.getJSONObject("Type").getString("blockVerify");
            register.verifyLoginUnsuccess(type);
            if (TestResultStore.isblockuserstatus) {
                ExtentTestManager.logPass("Blocked User Not Logged in", driver);
            } else {
                ExtentTestManager.logFail("Blocked User was able to logged in", driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ExtentTestManager.logFail("Blocked User was able to logged in", driver);
            throw e;
        }
    }



}

