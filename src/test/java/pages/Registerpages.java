//Calvin
//Sutharson
//03-04-2025 - 07-04-2025
//Login Functionality Full Coverage - iGaming Regression Suite

package pages;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ExtentTestManager;
import utils.TestResultStore;

import java.time.Duration;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Registerpages {

    public WebDriver driver;
    public WebDriverWait wait;
    public WebDriverWait gamewait;
    public WebDriverWait waitcookie;
    public JavascriptExecutor executor;

    public Registerpages(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

        //Wait Declaration

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        this.waitcookie = new WebDriverWait(driver, Duration.ofSeconds(20));

        this.gamewait = new WebDriverWait(driver, Duration.ofSeconds(20));

        //Js Declaration

        this.executor = (JavascriptExecutor) driver;

    }


    //StakeHeroes Login Locators

    @FindBy(xpath = "(//*[text()='Login'])[1]")
    WebElement btn_login;

    @FindBy(xpath = "//*[@id='username' and @name='username']")
    WebElement txt_username_login;

    @FindBy(xpath = "//*[@id='password' and @name='password']")
    WebElement txt_password_login;

    @FindBy(xpath = "//*[@data-slot='icon']")
    WebElement btn_eye_pass_login;

    @FindBy(xpath = "// *[@class = \" common-btn login-btn tw-w-[80%] \"]")
    WebElement btn_submit_login;

    @FindBy(xpath = "//*[@class='balance_val']//span[@id='bal_hide_show']")
    WebElement ver_wallet;

    @FindBy(xpath = "//*[@class='common-btn login-btn menu-logout-btn']")
    WebElement btn_logout_one;

    @FindBy(xpath = "(//*[text()='Logout'])[3]")
    WebElement btn_logout_two;

    @FindBy(xpath = "//*[text()='Ok']")
    WebElement btn_logout_three;

    @FindBy(xpath = "//*[@class='modal-error-top tw-visible' and text()='Username does not exist']")
    WebElement ver_loginunsuccess;

    @FindBy(xpath = "//*[@class='modal-error-top tw-visible' and text()='Invalid password']")
    WebElement ver_loginpassunsuccess;

    @FindBy(xpath = "//*[@class='tw-text-red-600 tw-my-0 tw-text-xs tw-h-4 tw-visible tw-visible  tw-h-[15px]' and text()='Enter a password']")
    WebElement ver_emptypass;

    @FindBy(xpath = "//*[@class='tw-text-red-600 tw-my-0 tw-text-xs tw-h-4 tw-visible tw-visible  tw-h-[15px]' and text()='Enter a username']")
    WebElement ver_emptyusername;

    @FindBy(xpath = "//*[@class='tw-text-red-600 tw-my-0 tw-text-xs tw-h-4 tw-visible tw-visible  tw-h-[15px]' and text()='Username must contain at least 6 characters']")
    WebElement ver_min_value_username;

    @FindBy(xpath = "//*[@class='tw-text-red-600 tw-my-0 tw-text-xs tw-h-4 tw-visible tw-visible  tw-h-[15px]' and text()='Password must contain at least 6 characters']")
    WebElement ver_min_value_Password;

    @FindBy(xpath = "//*[@class='tw-text-red-600 tw-my-0 tw-text-xs tw-h-4 tw-visible tw-visible  tw-h-[15px]' and text()='Enter a valid username']")
    WebElement ver_valid_username;

    @FindBy(xpath = "//*[@class='modal-title' and text()='Login'] ")
    WebElement ver_login_text;

    @FindBy(xpath = "//*[@class='forget_login' and text()='Forgot Password?']")
    WebElement hlnk_frgt_pass;

    @FindBy(xpath = "//*[@class='authModal tw-font-bold tw-text-xl tw-text-center tw-mb-2' and text()='Forgot Password']")
    WebElement ver_frgt_pass;

    @FindBy(xpath = "//div[@class='modalBg']//div[@class='modal-header']//*[name()='svg']")
    WebElement btn_frgt_pass_close;

    @FindBy(xpath = "//div[@class='modal-bg-area']//button[@class='common-btn signup-btn']")
    WebElement btn_signup_login;

    @FindBy(xpath = "//*[@class='modal-title desktop-reg-title'and text()='Registration']")
    WebElement ver_sign_up_login;

    @FindBy(xpath = "(//*[@Class='btn-close'])[2]")
    WebElement btn_signup_close;

    @FindBy(xpath = "//*[text()='Hello, Friend!']")
    WebElement txt_wel1;

    @FindBy(xpath = "//*[text()=' Get start exciting gaming experience with us. ']")
    WebElement txt_wel2;

    @FindBy(xpath = "//*[@class='tw-w-8 tw-h-8 tw-text-white tw-cursor-pointer tw-absolute tw-right-0 tw-top-1 tw-z-10 close_icon']")
    WebElement btn_close_login;

    @FindBy(xpath = "//*[text()='Session expired , please login again']")
    WebElement txt_sessionexpiry;

    @FindBy(xpath = "//*[@class=' common-btn login-btn' and text()='Ok']")
    WebElement btn_ok_session;

    @FindBy(xpath = "//*[text()='Account is blocked']")
    WebElement ver_block;

    @FindBy(xpath = "//*[text()='Enter a Valid Password']")
    WebElement ver_valid_password;

    //StakeHeroes Registration Locators

    @FindBy(xpath = "//*[@id='signup_btn']//img[@alt='signup']")
    WebElement btn_signup_reg;

    @FindBy(xpath = "//*[@id='username' and @name='username']")
    WebElement txt_username_reg;

    @FindBy(xpath = "//*[@class='modal-title desktop-reg-title' and text()='Registration']")
    WebElement ver_Signup_text;

    @FindBy(xpath = "//*[@class='  tw-mt-1 common-btn common-submit-btn ' and text()='Sign Up']")
    WebElement btn_Signup;

    @FindBy(xpath = "//*[text()='Please confirm your age 18 years above']")
    WebElement ver_18plus_error;

    @FindBy(xpath = "//*[text()='Enter a mobile number']")
    WebElement ver_mobile_error_sign;

    @FindBy(xpath = "//*[@id='username' and @name='username']")
    WebElement txt_username_signup;

    @FindBy(xpath = "//*[@id='code' and @name='code']")
    WebElement drp_country_code;

    @FindBy(xpath = "//*[@id='mobileNo' and @name='mobileNo']")
    WebElement txt_mobile_signup;

    @FindBy(xpath = "//*[@id='country' and @name='country']")
    WebElement drp_country_signup;

    @FindBy(xpath = "//*[@id='state' and @name='state']")
    WebElement drp_state_signup;

    @FindBy(xpath = "//*[@id='currency' and @name='currency']")
    WebElement drp_currency_signup;

    @FindBy(xpath = "//*[@id='email' and @name='email']")
    WebElement txt_email_signup;

    @FindBy(xpath = "//*[@id='password' and @name='password']")
    WebElement txt_password_signup;

    @FindBy(xpath = "(//*[@data-slot='icon'])[3]")
    WebElement btn_eye_pass_signup;

    @FindBy(xpath = "//*[text()=\"I'm over 18 years old\"]")
    WebElement ver_18plus_text;

    @FindBy(xpath = "//input[@id='above18']")
    WebElement chk_18_signup;

    @FindBy(xpath = "//*[text()=\"I agree to the\"]")
    WebElement ver_tc_text;

    @FindBy(xpath = "//*[@id='agree' and @name='agree']")
    WebElement chk_tc_signup;

    @FindBy(xpath = "(//*[text()='Terms & Conditions'])[2]")
    WebElement link_terms_and_conditions;

    @FindBy(xpath = "//*[@class='content_area']//span[text()='Terms and Conditions']")
    WebElement tc_page_verify;

    @FindBy(xpath = "//*[@class='common-btn signup-btn' and text()=' Login ']")
    WebElement btn_login_sign;

    @FindBy(xpath = "//*[@class='common-btn signup-btn' and text()=' Login ']")
    WebElement txt_well_sign1;

    @FindBy(xpath = "//*[text()=' To keep connected with us Please login with your personal info ']")
    WebElement txt_well_sign2;

    @FindBy(xpath = "(//*[@id='tooltip'])[1]")
    WebElement btn_info_username;

    @FindBy(xpath = "(//*[@id='tooltip'])[2]")
    WebElement btn_info_mobile;

    @FindBy(xpath = "(//*[@id='tooltip'])[3]")
    WebElement btn_info_password;

    @FindBy(xpath = "(//*[@class='btn-close'])[2]")
    WebElement btn_close_sign;

    @FindBy(xpath = "//*[@type='submit' and text()='Sign Up']")
    WebElement btn_submit_signup;

    @FindBy(xpath = "//*[text()='Congratulations, your account has been successfully created.']")
    WebElement signup_verify;

    @FindBy(xpath = "//*[@class=' common-btn login-btn' and text()='Ok']")
    WebElement btn_ok_signup;


    //StakeHeroes Login Methods

    public void click_login() {
        wait.until(driver -> btn_login.isDisplayed() && btn_login.isEnabled()); // Ensure it's visible & enabled
        executor.executeScript("arguments[0].click();", btn_login);// Wait until clickable
    }


    public void enter_username_login(String username) throws Throwable {
        wait.until(driver -> txt_username_login.isDisplayed() && txt_username_login.isEnabled());
        txt_username_login.sendKeys(username);
    }

    public void enter_password_login(String password) {
        // Wait until the password field is displayed and enter the password
        wait.until(driver -> txt_password_login.isDisplayed() && txt_password_login.isEnabled());
        txt_password_login.sendKeys(password);

        // Wait until the eye button is displayed
        wait.until(driver -> btn_eye_pass_login.isDisplayed() && btn_eye_pass_login.isEnabled());

        try {
            // Click the eye button
            btn_eye_pass_login.click();
        } catch (ElementClickInterceptedException e) {
            executor.executeScript("arguments[0].click();", btn_eye_pass_login);
        }
    }

    public void click_Submit_login() {
        wait.until(driver -> btn_submit_login.isDisplayed() && btn_submit_login.isEnabled()); // Ensure it's visible & enabled
        wait.until(ExpectedConditions.elementToBeClickable(btn_submit_login)).click(); // Wait until clickable
    }

    public void verify_login_success() {
        wait.until(driver -> ver_wallet.isDisplayed());
        Assert.assertTrue(ver_wallet.isDisplayed());
    }

    public void click_logout_one() {
        wait.until(driver -> btn_logout_one.isDisplayed() && btn_logout_one.isEnabled());
        executor.executeScript("arguments[0].scrollIntoView(true);", btn_logout_one);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(btn_logout_one)).click();
        } catch (ElementClickInterceptedException e) {
            executor.executeScript("arguments[0].click();", btn_logout_one);
        }
    }

    public void click_logout_two() {
        wait.until(driver -> btn_logout_two.isDisplayed() && btn_logout_two.isEnabled()); // Ensure it's visible & enabled
        wait.until(ExpectedConditions.elementToBeClickable(btn_logout_two)).click(); // Wait until clickable
    }

    public void click_logout_three() {
        wait.until(driver -> btn_logout_three.isDisplayed() && btn_logout_three.isEnabled()); // Ensure it's visible & enabled
        wait.until(ExpectedConditions.elementToBeClickable(btn_logout_three)).click(); // Wait until clickable
    }

    public void verify_logout_success() {
        wait.until(driver -> btn_login.isDisplayed());
        Assert.assertTrue(btn_login.isDisplayed());
    }

    public void verifyLoginUnsuccess(String type) throws Throwable {
        switch (type.toLowerCase()) {
            case "invalidusernamecheck":
                wait.until(driver -> ver_loginunsuccess.isDisplayed());
                Assert.assertTrue(ver_loginunsuccess.isDisplayed());
                TestResultStore.isInvalidUsernameCheckPassed = true;
                break;

            case "invalidpasswordcheck":
                wait.until(driver -> ver_loginpassunsuccess.isDisplayed());
                Assert.assertTrue(ver_loginpassunsuccess.isDisplayed());
                TestResultStore.isInvalidPasswordCheckPassed = true;
                break;

            case "invaliduserandpasswordcheck":
                wait.until(driver -> ver_loginunsuccess.isDisplayed());
                Assert.assertTrue(ver_loginunsuccess.isDisplayed());
                TestResultStore.isinvaliduserandpasswordcheckpassed = true;
                break;

            case "emptypasswordcheck":
                wait.until(driver -> ver_emptypass.isDisplayed());
                Assert.assertTrue(ver_emptypass.isDisplayed());
                TestResultStore.isemptypasswordcheckstatus = true;
                break;

            case "emptyusernamecheck":
                wait.until(driver -> ver_emptyusername.isDisplayed());
                Assert.assertTrue(ver_emptyusername.isDisplayed());
                TestResultStore.isemptyusernamecheckstatus = true;
                break;

            case "emptyuserandpasscheck":
                wait.until(driver -> ver_emptyusername.isDisplayed());
                Assert.assertTrue(ver_emptyusername.isDisplayed());
                wait.until(driver -> ver_emptypass.isDisplayed());
                Assert.assertTrue(ver_emptypass.isDisplayed());
                TestResultStore.isemptyuserandpasscheckstatus = true;
                break;

            case "minvalueusername":
                try {
                    wait.until(driver -> ver_min_value_username.isDisplayed());
                    if (ver_min_value_username.isDisplayed()) {
                        TestResultStore.isminvalueusernamestatus = true;
                    } else {
                        TestResultStore.isminvalueusernamestatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isminvalueusernamestatus = false;
                }
                break;

            case "minvaluepassword":
                try {
                    wait.until(driver -> ver_min_value_Password.isDisplayed());
                    if (ver_min_value_Password.isDisplayed()) {
                        TestResultStore.isminvalpasswordstatus = true;
                    } else {
                        TestResultStore.isminvalpasswordstatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isminvalpasswordstatus = false;
                }
                break;


            case "maxvalueusername":
                String enteredUsername = txt_username_login.getAttribute("value");
                if (enteredUsername.length() == 25) {
                    TestResultStore.ismaxvalueusernamestatus = true;
                }
                break;

            case "maxvaluepassword":
                String enteredPassword = txt_password_login.getAttribute("value");
                if (enteredPassword.length() == 20) {
                    TestResultStore.ismaxvaluepasswordstatus = true;
                }
                break;

            case "exactsix":
                boolean usernameErrorDisplayed = false;
                boolean passwordErrorDisplayed = false;
                try {
                    usernameErrorDisplayed = ver_min_value_username.isDisplayed();
                } catch (NoSuchElementException | StaleElementReferenceException e) {
                    usernameErrorDisplayed = false;
                }
                try {
                    passwordErrorDisplayed = ver_min_value_Password.isDisplayed();
                } catch (NoSuchElementException | StaleElementReferenceException e) {
                    passwordErrorDisplayed = false;
                }
                // Final assertion
                if (!usernameErrorDisplayed && !passwordErrorDisplayed) {
                    TestResultStore.isexactsixstatus = true;
                } else {
                    if (usernameErrorDisplayed) {
                        TestResultStore.isexactsixstatus = false;
                    }
                    if (passwordErrorDisplayed) {
                        TestResultStore.isexactsixstatus = false;
                    }
                }
                break;

            case "errormessagenotdisplayed":
                boolean usernameErrorDisplayed1 = false;
                try {
                    usernameErrorDisplayed1 = ver_emptyusername.isDisplayed();
                } catch (NoSuchElementException | StaleElementReferenceException e) {
                    usernameErrorDisplayed1 = false;
                }
                // Final assertion
                if (!usernameErrorDisplayed1) {
                    TestResultStore.iserrormessagenotdisplayedstatus = true;
                }
                break;

            case "enteravalidusername":
                try {
                    wait.until(driver -> ver_valid_username.isDisplayed());
                    if (ver_valid_username.isDisplayed()) {
                        TestResultStore.isenteravalidusernamestatus = true;
                    } else {
                        TestResultStore.isenteravalidusernamestatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isenteravalidusernamestatus = false;
                }
                break;


            case "emptyverify":
                try {
                    String usernamevalue = txt_username_login.getAttribute("value");
                    if (usernamevalue == null || usernamevalue.trim().isEmpty()) {
                        wait.until(driver -> ver_emptyusername.isDisplayed());
                        if (ver_emptyusername.isDisplayed()) {
                            TestResultStore.isemptyverifystatus = true;
                        } else {
                            TestResultStore.isemptyverifystatus = false;
                        }
                    } else {
                        TestResultStore.isemptyverifystatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isemptyverifystatus = false;
                }
                break;


            case "alphanumericverify":
                String usernameValue = txt_username_login.getAttribute("value");
                if (usernameValue != null && usernameValue.matches("^[a-zA-Z0-9]+$")) {
                    TestResultStore.isalphanumericVerifystatus = true;
                }
                break;

            case "alphanumericverifypass":
                try {
                    String passValue = txt_password_login.getAttribute("value");
                    if (passValue != null && passValue.matches("^[a-zA-Z0-9]+$")) {
                        if (ver_valid_password.isDisplayed()) {
                            TestResultStore.isalphanumericVerifyPassstatus = true;
                        } else {
                            TestResultStore.isalphanumericVerifyPassstatus = false;
                        }
                    } else {
                        TestResultStore.isalphanumericVerifyPassstatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isalphanumericVerifyPassstatus = false;
                }
                break;

            case "numericverifypass":
                try {
                    String numericValue = txt_password_login.getAttribute("value");
                    if (numericValue != null && numericValue.matches("^\\d+$")) {
                        if (ver_valid_password.isDisplayed()) {
                            TestResultStore.isnumericVerifyPassstatus = true;
                        } else {
                            TestResultStore.isnumericVerifyPassstatus = false;
                        }
                    } else {
                        TestResultStore.isnumericVerifyPassstatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isnumericVerifyPassstatus = false;
                }
                break;

            case "alphabetverifypass":
                try {
                    String alphaValue = txt_password_login.getAttribute("value");
                    if (alphaValue != null && alphaValue.matches("^[a-zA-Z]+$")) {
                        if (ver_valid_password.isDisplayed()) {
                            TestResultStore.isalphabetVerifyPassstatus = true;
                        } else {
                            TestResultStore.isalphabetVerifyPassstatus = false;
                        }
                    } else {
                        TestResultStore.isalphabetVerifyPassstatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isalphabetVerifyPassstatus = false;
                }
                break;


            case "specialcharverifypass":
                try {
                    String specialCharValue = txt_password_login.getAttribute("value");
                    if (specialCharValue != null && specialCharValue.matches("^[^a-zA-Z0-9]+$")) {
                        if (ver_valid_password.isDisplayed()) {
                            TestResultStore.isspecialcharVerifyPassstatus = true;
                        } else {
                            TestResultStore.isspecialcharVerifyPassstatus = false;
                        }
                    } else {
                        TestResultStore.isspecialcharVerifyPassstatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isspecialcharVerifyPassstatus = false;
                }
                break;


            case "nospaceverifypass":
                try {
                    String value = txt_password_login.getAttribute("value");
                    if (value != null && !value.contains(" ")) {
                        TestResultStore.isnospaceVerifyPassstatus = true;
                    } else {
                        TestResultStore.isnospaceVerifyPassstatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isnospaceVerifyPassstatus = false;
                }
                break;


            case "emojiverifypass":
                try {
                    String value1 = txt_password_login.getAttribute("value");
                    // Enhanced Regex: detects most emojis and symbol ranges
                    if (value1 == null) {
                        // No emoji found
                        TestResultStore.isemojiVerifyPassstatus = true;
                    } else {
                        // Emoji found or value is null
                        TestResultStore.isemojiVerifyPassstatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isemojiVerifyPassstatus = false;
                }
                break;


            case "tamilverifypass":
                try {
                    String value2 = txt_password_login.getAttribute("value");
                    // Enhanced Regex: detects most emojis and symbol ranges
                    if (value2 == null) {
                        // No emoji found
                        TestResultStore.istamilVerifyPassstatus = true;
                    } else {
                        // Emoji found or value is null
                        TestResultStore.istamilVerifyPassstatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.istamilVerifyPassstatus = false;
                }
                break;

            case "blockverify":
                wait.until(driver -> ver_block.isDisplayed());
                Assert.assertTrue(ver_block.isDisplayed());
                TestResultStore.isblockuserstatus = true;

                break;

            case "validpassverify":
                try {
                    String value = txt_password_login.getAttribute("value");
                    // Define allowed special characters (ASCII printable symbols)
                    String allowedCharsRegex = "^[a-zA-Z0-9!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?`~]+$";
                    if (value != null &&
                            value.length() >= 6 &&                              // minimum 6 characters
                            value.matches(".*[a-z].*") &&                       // has lowercase
                            value.matches(".*[A-Z].*") &&                       // has uppercase
                            value.matches(".*\\d.*") &&                         // has digit
                            value.matches(".*[^a-zA-Z0-9].*") &&                // has special char
                            value.matches(allowedCharsRegex)                    // no emojis or invalid chars
                    ) {
                        TestResultStore.isvalidpassstatus = true;
                    } else {
                        TestResultStore.isvalidpassstatus = false;
                    }
                } catch (Exception e) {
                    TestResultStore.isvalidpassstatus = false;
                }
                break;

            default:
                throw new IllegalArgumentException("Invalid type passed");
        }
    }

    public void clear_and_enter_exactsix(String exactver) throws Throwable {
        // Clear and enter username
        wait.until(driver -> txt_username_login.isDisplayed());
        txt_username_login.click(); // Bring focus
        txt_username_login.sendKeys(Keys.CONTROL + "a");
        txt_username_login.sendKeys(Keys.DELETE);
        Thread.sleep(500); // Give time to clear
        txt_username_login.sendKeys(exactver);

        // Clear and enter password
        wait.until(driver -> txt_password_login.isDisplayed());
        txt_password_login.click();
        txt_password_login.sendKeys(Keys.CONTROL + "a");
        txt_password_login.sendKeys(Keys.DELETE);
        Thread.sleep(500);
        txt_password_login.sendKeys(exactver);
    }

    public void enter_exactsix(String exactver) throws Throwable {
        // Clear and enter username
        wait.until(driver -> txt_username_login.isDisplayed());
        txt_username_login.sendKeys(exactver);
        // Clear and enter password
        wait.until(driver -> txt_password_login.isDisplayed());
        txt_password_login.sendKeys(exactver);
        // Wait until the eye button is displayed
        wait.until(driver -> btn_eye_pass_login.isDisplayed() && btn_eye_pass_login.isEnabled());

        try {
            // Click the eye button
            btn_eye_pass_login.click();
        } catch (ElementClickInterceptedException e) {
            executor.executeScript("arguments[0].click();", btn_eye_pass_login);
        }
    }

    public void clear_username() throws Throwable {
        // Clear and enter username
        wait.until(driver -> txt_username_login.isDisplayed());
        txt_username_login.click(); // Bring focus
        txt_username_login.sendKeys(Keys.CONTROL + "a");
        txt_username_login.sendKeys(Keys.DELETE);
    }

    public void click_password() throws Throwable {
        // Wait until the eye button is displayed
        wait.until(driver -> btn_eye_pass_login.isDisplayed() && btn_eye_pass_login.isEnabled());

        try {
            // Click the eye button
            btn_eye_pass_login.click();
        } catch (ElementClickInterceptedException e) {
            executor.executeScript("arguments[0].click();", btn_eye_pass_login);
        }
    }

    public void clear_password() throws Throwable {
        // Clear and enter username
        wait.until(driver -> txt_password_login.isDisplayed());
        txt_password_login.click();
        txt_password_login.sendKeys(Keys.CONTROL + "a");
        txt_password_login.sendKeys(Keys.DELETE);


    }

    public void click_username() throws Throwable {
        // Wait until the eye button is displayed
        wait.until(driver -> txt_username_login.isDisplayed() && txt_username_login.isEnabled());

        try {
            // Click the eye button
            txt_username_login.click();
        } catch (ElementClickInterceptedException e) {
            executor.executeScript("arguments[0].click();", txt_username_login);
        }
    }

    public void verify_login_text_in_login_page() {
        wait.until(driver -> ver_login_text.isDisplayed());
        Assert.assertTrue(ver_login_text.isDisplayed());
    }

    public void verify_username_textbox_is_displayed_and_has_value(String username) throws Throwable {
        wait.until(driver -> txt_username_login.isDisplayed());
        txt_username_login.sendKeys(username);
        if (txt_username_login.isDisplayed()) {
            String usernameValue = txt_username_login.getAttribute("value");
            if (usernameValue != null && !usernameValue.trim().isEmpty()) {
                TestResultStore.isuservisiblestatus = true;
            }
        }
    }


    public void verify_password_textbox_is_displayed_and_has_value(String password) throws Throwable {
        wait.until(driver -> txt_password_login.isDisplayed());
        txt_password_login.sendKeys(password);
        wait.until(driver -> btn_eye_pass_login.isDisplayed() && btn_eye_pass_login.isEnabled());
        try {
            btn_eye_pass_login.click();
        } catch (ElementClickInterceptedException e) {
            executor.executeScript("arguments[0].click();", btn_eye_pass_login);
        }
        if (txt_password_login.isDisplayed()) {
            String passwordValue = txt_password_login.getAttribute("value");
            if (passwordValue != null && !passwordValue.trim().isEmpty()) {
                TestResultStore.ispassvisiblestatus = true;
            }
        }
    }

    public void verify_login_button_displayed_and_clickable() throws Throwable {
        wait.until(driver -> btn_submit_login.isDisplayed());
        btn_submit_login.click();
        wait.until(driver -> ver_emptyusername.isDisplayed());
        Assert.assertTrue(ver_emptyusername.isDisplayed());
        wait.until(driver -> ver_emptypass.isDisplayed());
        Assert.assertTrue(ver_emptypass.isDisplayed());
    }

    public void verify_forget_password_button_displayed_and_navigate_to_forgot_password_page_upon_click() throws Throwable {
        wait.until(driver -> hlnk_frgt_pass.isDisplayed());
        hlnk_frgt_pass.click();
        wait.until(driver -> ver_frgt_pass.isDisplayed());
        Assert.assertTrue(ver_frgt_pass.isDisplayed());
        btn_frgt_pass_close.click();
        btn_login.click();
    }

    public void verify_Signup_button_displayed_and_navigate_to_signup_password_page_upon_click_in_LoginPage() throws Throwable {
        wait.until(driver -> btn_signup_login.isDisplayed());
        btn_signup_login.click();
        wait.until(driver -> ver_sign_up_login.isDisplayed());
        Assert.assertTrue(ver_sign_up_login.isDisplayed());
        wait.until(driver -> btn_signup_close.isDisplayed());
        btn_signup_close.click();
        wait.until(driver -> btn_login.isDisplayed());
        btn_login.click();
    }

    public void verify_Welcome_Message_in_LoginPage() throws Throwable {
        wait.until(driver -> txt_wel1.isDisplayed());
        Assert.assertTrue(txt_wel1.isDisplayed());
        wait.until(driver -> txt_wel2.isDisplayed());
        Assert.assertTrue(txt_wel2.isDisplayed());
    }

    public void verify_close_button_in_login_displayed_and_close_login_upon_click() throws Throwable {
        wait.until(driver -> btn_close_login.isDisplayed());
        Assert.assertTrue(btn_close_login.isDisplayed());
        btn_close_login.click();
        wait.until(driver -> btn_login.isDisplayed());
        Assert.assertTrue(btn_login.isDisplayed());
    }

    public void switchToNewTabWithSameSession(String tenantUrl) throws Throwable {
        String originalTab = driver.getWindowHandle();
        ((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");
        Thread.sleep(1000);
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        for (String tab : tabs) {
            if (!tab.equals(originalTab)) {
                driver.switchTo().window(tab);
                break;
            }
        }
        driver.get(tenantUrl);
    }

    public void switchToOriginalTabAndRefresh() throws Throwable {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        if (tabs.size() < 2) {
            ExtentTestManager.logFail("Not enough tabs open to switch and close", driver);
            return;
        }
        String originalTab = tabs.get(0);
        String newTab = tabs.get(1);
        // Switch to the original tab and refresh it
        driver.switchTo().window(originalTab);
        driver.navigate().refresh();
        driver.switchTo().window(newTab);
        driver.close();
        driver.switchTo().window(originalTab);
    }


    public void verifysessionexpiryerrormessageontabs() throws Throwable {
        wait.until(driver -> txt_sessionexpiry.isDisplayed());
        Assert.assertTrue(txt_sessionexpiry.isDisplayed());
    }

    public void switchToNewWindowWithSameSession(String tenantUrl) throws Throwable {
        // Store the original window handle
        String originalWindow = driver.getWindowHandle();
        // Open a new blank window using JavaScript (this opens a new detached window)
        ((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank','noopener,noreferrer,width=800,height=600');");
        // Wait briefly to ensure the window opens
        Thread.sleep(1000);
        // Get all window handles
        ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());
        // Switch to the new window
        for (String window : windows) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        // Navigate to the tenant URL in the new window (same session)
        driver.get(tenantUrl);
    }

    public void switchToOriginalWindowAndRefresh() throws Throwable {
        ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());
        if (windows.size() < 2) {
            ExtentTestManager.logFail("Not enough windows open to switch and close", driver);
            return;
        }
        String originalWindow = windows.get(0);
        String newWindow = windows.get(1);
        driver.switchTo().window(originalWindow);
        driver.navigate().refresh();
        // Close the new window
        driver.switchTo().window(newWindow);
        driver.close();
        // Switch back to the original window again after closing the new one
        driver.switchTo().window(originalWindow);
    }

    public void verifysessionexpiryerrormessageonwindow() throws Throwable {
        wait.until(driver -> txt_sessionexpiry.isDisplayed());
        Assert.assertTrue(txt_sessionexpiry.isDisplayed());
    }

    public void sessionexpiryokbutton() {
        wait.until(driver -> btn_ok_session.isDisplayed());
        btn_ok_session.click();
    }

    public void perform_tab() throws Throwable {
        Registerpages registerPages = new Registerpages(driver);
        Actions actions = new Actions(driver);
        List<WebElement> loginFormElements = registerPages.getLoginFormElementsInTabOrder();
        loginFormElements.get(0).click();
        boolean allTabFocusesCorrect = true;
        for (int i = 1; i < loginFormElements.size(); i++) {
            Thread.sleep(1000);
            actions.sendKeys(Keys.TAB).perform();
            Thread.sleep(1000);
            WebElement activeElement = driver.switchTo().activeElement();
            if (activeElement.equals(loginFormElements.get(i))) {
                allTabFocusesCorrect = true;
            } else {
                allTabFocusesCorrect = false;
                break;
            }
        }
        System.out.println(allTabFocusesCorrect);
        if (allTabFocusesCorrect) {
            TestResultStore.isTabStatus = true;
        } else {
            TestResultStore.isTabStatus = false;
        }
    }

    public void perform_shift_tab() throws Throwable {
        Registerpages registerPages = new Registerpages(driver);
        Actions actions = new Actions(driver);
        List<WebElement> loginFormElements = registerPages.getLoginFormElementsInShiftTabOrder();
        loginFormElements.get(0).click();
        boolean allTabFocusesCorrect = true;
        for (int i = 1; i < loginFormElements.size(); i++) {
            Thread.sleep(1000);
            actions.keyDown(Keys.SHIFT).sendKeys(Keys.TAB).keyUp(Keys.SHIFT).perform();

            Thread.sleep(1000);
            WebElement activeElement = driver.switchTo().activeElement();
            if (activeElement.equals(loginFormElements.get(i))) {
                allTabFocusesCorrect = true;
            } else {
                allTabFocusesCorrect = false;
                break;
            }
        }
        System.out.println(allTabFocusesCorrect);
        if (allTabFocusesCorrect) {
            TestResultStore.isshiftTabStatus = true;
        } else {
            TestResultStore.isshiftTabStatus = false;
        }
    }


    public List<WebElement> getLoginFormElementsInTabOrder() {
        return Arrays.asList(
                txt_username_login,
                txt_password_login,
                btn_eye_pass_login,
                btn_submit_login,
                hlnk_frgt_pass,
                btn_signup_login,
                btn_close_login
        );
    }

    public List<WebElement> getLoginFormElementsInShiftTabOrder() {
        return Arrays.asList(
                txt_username_login,
                btn_signup_login,
                hlnk_frgt_pass,
                btn_submit_login,
                btn_eye_pass_login,
                txt_password_login,
                txt_username_login
        );
    }

    //StakeHeroes Registration Methods

    public void click_Signup() {
        wait.until(driver -> btn_signup_reg.isDisplayed() && btn_signup_reg.isEnabled()); // Ensure it's visible & enabled
        wait.until(ExpectedConditions.elementToBeClickable(btn_signup_reg)).click(); // Wait until clickable
    }

    public void enter_username_SignUp(String username) throws Throwable {
        wait.until(driver -> txt_username_reg.isDisplayed() && txt_username_reg.isEnabled());
        txt_username_reg.sendKeys(username);
    }

    public void verify_Signup_text_in_Signup_page() {
        wait.until(driver -> ver_Signup_text.isDisplayed());
        Assert.assertTrue(ver_Signup_text.isDisplayed());
    }

    public void verify_Registration_button_displayed_and_clickable() throws Throwable {
        wait.until(driver -> btn_Signup.isDisplayed());
        btn_Signup.click();
        wait.until(driver -> ver_18plus_error.isDisplayed());
        Assert.assertTrue(ver_18plus_error.isDisplayed());
        wait.until(driver -> ver_mobile_error_sign.isDisplayed());
        Assert.assertTrue(ver_mobile_error_sign.isDisplayed());
    }

    public void verify_username_textbox_is_displayed_and_has_value_in_signup(String username) throws Throwable {
        wait.until(driver -> txt_username_signup.isDisplayed());
        txt_username_signup.sendKeys(username);
        if (txt_username_signup.isDisplayed()) {
            String usernameValue = txt_username_signup.getAttribute("value");
            if (usernameValue != null && !usernameValue.trim().isEmpty()) {
                TestResultStore.isuservisiblesignupstatus = true;
            }
        }
    }

    public void verify_and_select_middle_dropdown_value_in_country_drp() throws Throwable {
        wait.until(driver -> drp_country_code.isDisplayed());

        if (drp_country_code.isDisplayed()) {
            Select select = new Select(drp_country_code);
            List<WebElement> options = select.getOptions();
            if (options.size() > 1) {
                int middleIndex = options.size() / 2;
                WebElement middleOption = options.get(middleIndex);
                String middleText = middleOption.getText().trim();
                select.selectByVisibleText(middleText);
                // Confirm selection
                String selected = select.getFirstSelectedOption().getText().trim();
                if (selected.equals(middleText)) {
                    TestResultStore.iscodedrpselectstatus = true;
                }
            }
        }
    }

    public void verify_mobile_textbox_is_displayed_and_has_value_in_signup(String mobile) throws Throwable {
        wait.until(driver -> txt_mobile_signup.isDisplayed());
        txt_mobile_signup.sendKeys(mobile);
        if (txt_mobile_signup.isDisplayed()) {
            String mobilevalue = txt_mobile_signup.getAttribute("value");
            if (mobilevalue != null && !mobilevalue.trim().isEmpty()) {
                TestResultStore.issignupmobileinrstatus = true;
            }
        }
    }

    public void enter_mobile_in_registration(String mobile) throws Throwable {
        wait.until(driver -> txt_mobile_signup.isDisplayed() && txt_mobile_signup.isEnabled());
        txt_mobile_signup.sendKeys(mobile);
    }

    public void verify_and_select_country_in_drp(String countryName) throws Throwable {
        wait.until(driver -> drp_country_signup.isDisplayed());
        if (drp_country_signup.isDisplayed()) {
            Select select = new Select(drp_country_signup);
            List<WebElement> options = select.getOptions();

            // Loop through the options and select the country matching the dynamic input
            for (WebElement option : options) {
                String optionText = option.getText().trim();
                if (optionText.equals(countryName)) {
                    select.selectByVisibleText(optionText);
                    // Confirm selection
                    String selected = select.getFirstSelectedOption().getText().trim();
                    if (selected.equals(optionText)) {
                        TestResultStore.iscountrydrpselectstatus = true;
                    }
                    break;  // Exit the loop once the country is selected
                }
            }
        }
    }

    public void verify_and_select_middle_dropdown_value_in_state_drp() throws Throwable {
        wait.until(driver -> drp_state_signup.isDisplayed());

        if (drp_state_signup.isDisplayed()) {
            Select select = new Select(drp_state_signup);
            List<WebElement> options = select.getOptions();
            if (options.size() > 1) {
                int middleIndex = options.size() / 2;
                WebElement middleOption = options.get(middleIndex);
                String middleText = middleOption.getText().trim();
                select.selectByVisibleText(middleText);
                // Confirm selection
                String selected = select.getFirstSelectedOption().getText().trim();
                if (selected.equals(middleText)) {
                    TestResultStore.isstatedrpselectstatus = true;
                }
            }
        }
    }

    public void verify_and_select_middle_dropdown_value_in_currency_drp() throws Throwable {
        wait.until(driver -> drp_currency_signup.isDisplayed());

        if (drp_currency_signup.isDisplayed()) {
            Select select = new Select(drp_currency_signup);
            List<WebElement> options = select.getOptions();
            if (options.size() > 1) {
                int middleIndex = options.size() / 2;
                WebElement middleOption = options.get(middleIndex);
                String middleText = middleOption.getText().trim();
                select.selectByVisibleText(middleText);
                // Confirm selection
                String selected = select.getFirstSelectedOption().getText().trim();
                if (selected.equals(middleText)) {
                    TestResultStore.iscurrencydrpselectstatus = true;
                }
            }
        }
    }

    public void verify_email_textbox_is_displayed_and_has_value_in_signup(String email) throws Throwable {
        wait.until(driver -> txt_email_signup.isDisplayed());
        txt_email_signup.sendKeys(email);
        if (txt_email_signup.isDisplayed()) {
            String usernameValue = txt_email_signup.getAttribute("value");
            if (usernameValue != null && !usernameValue.trim().isEmpty()) {
                TestResultStore.isemailselectstatus = true;
            }
        }
    }

    public void verify_password_textbox__in_signup_is_displayed_and_has_value(String password) throws Throwable {
        wait.until(driver -> txt_password_signup.isDisplayed());
        txt_password_signup.sendKeys(password);
        wait.until(driver -> btn_eye_pass_signup.isDisplayed() && btn_eye_pass_signup.isEnabled());
        try {
            btn_eye_pass_signup.click();
        } catch (ElementClickInterceptedException e) {
            executor.executeScript("arguments[0].click();", btn_eye_pass_signup);
        }
        if (txt_password_signup.isDisplayed()) {
            String passwordValue = txt_password_signup.getAttribute("value");
            if (passwordValue != null && !passwordValue.trim().isEmpty()) {
                TestResultStore.ispassvisiblesignupstatus = true;
            }
        }
    }

    public void verify_18plus_message_is_displayed_and_checkbox_is_checked() throws Throwable {
        // Wait for the 18+ label/text to be visible
        wait.until(driver -> ver_18plus_text.isDisplayed());
        wait.until(driver -> chk_18_signup.isDisplayed());
        if (ver_18plus_text.isDisplayed() && chk_18_signup.isDisplayed()) {
            // Click the checkbox
            chk_18_signup.click();

            // Confirm if checkbox is now selected
            if (chk_18_signup.isSelected()) {
                TestResultStore.is18pluscheckboxstatus = true;
            }
        }
    }

    public void verify_tc_message_is_displayed_and_checkbox_is_checked_and_terms_and_Condition_Page_displayed_upon_click() throws Throwable {

        wait.until(driver -> ver_tc_text.isDisplayed());
        wait.until(driver -> chk_tc_signup.isDisplayed());

        if (ver_tc_text.isDisplayed() && chk_tc_signup.isDisplayed()) {
            // Click the checkbox
            chk_tc_signup.click();

            // Confirm if checkbox is now selected
            if (chk_18_signup.isSelected()) {
                wait.until(driver -> link_terms_and_conditions.isDisplayed());
                if (link_terms_and_conditions.isDisplayed()) {
                    link_terms_and_conditions.click();
                    wait.until(driver -> tc_page_verify.isDisplayed());
                    if (tc_page_verify.isDisplayed()) {
                        TestResultStore.istcpageverifystatus = true;
                    }
                }

            }
        }
    }

    public void verify_Login_button_displayed_and_navigate_to_Login_password_page_upon_click_in_signup() throws Throwable {
        driver.navigate().back();
        wait.until(driver -> btn_signup_reg.isDisplayed());
        btn_signup_reg.click();
        wait.until(driver -> btn_login_sign.isDisplayed());
        btn_login_sign.click();
        wait.until(driver -> ver_login_text.isDisplayed());
        Assert.assertTrue(ver_login_text.isDisplayed());
        wait.until(driver -> btn_close_login.isDisplayed());
        btn_close_login.click();
        wait.until(driver -> btn_signup_reg.isDisplayed());
        btn_signup_reg.click();
    }

    public void verify_Welcome_Message_in_SignUpPage() throws Throwable {
        wait.until(driver -> txt_well_sign1.isDisplayed());
        Assert.assertTrue(txt_well_sign1.isDisplayed());
        wait.until(driver -> txt_well_sign2.isDisplayed());
        Assert.assertTrue(txt_well_sign2.isDisplayed());
    }

    public void verify_Info_Button_in_SignUpPage() throws Throwable {
        wait.until(driver -> btn_info_username.isDisplayed());
        Assert.assertTrue(btn_info_username.isDisplayed());
        wait.until(driver -> btn_info_mobile.isDisplayed());
        Assert.assertTrue(btn_info_mobile.isDisplayed());
        wait.until(driver -> btn_info_password.isDisplayed());
        Assert.assertTrue(btn_info_password.isDisplayed());
    }

    public void verify_close_button_in_signup_displayed_and_close_signup_upon_click() throws Throwable {
        wait.until(driver -> btn_close_sign.isDisplayed());
        Assert.assertTrue(btn_close_sign.isDisplayed());
        btn_close_sign.click();
        wait.until(driver -> btn_signup_reg.isDisplayed());
        Assert.assertTrue(btn_signup_reg.isDisplayed());
    }

    public void select_country_code_for_registration(String countrycode) throws Throwable {
        wait.until(driver -> drp_country_code.isDisplayed());
        Select countrycodeactual = new Select(drp_country_code);
        countrycodeactual.selectByVisibleText(countrycode);
    }

    public void select_country_for_registration(String country) throws Throwable {
        wait.until(driver -> drp_country_signup.isDisplayed());
        Select countryactual = new Select(drp_country_signup);
        countryactual.selectByVisibleText(country);
    }

    public void select_state_for_registration(String state) throws Throwable {
        wait.until(driver -> drp_state_signup.isDisplayed());
        Select stateactual = new Select(drp_state_signup);
        stateactual.selectByVisibleText(state);
    }

    public void fetch_the_states_and_compare_with_original() throws Throwable {
        wait.until(driver -> drp_state_signup.isDisplayed());
        Select stateactual = new Select(drp_state_signup);
        List<WebElement> stateOptions = stateactual.getOptions();
        List<String> actualStates = new ArrayList<>();
        for (WebElement option : stateOptions) {
            actualStates.add(option.getText().trim());
        }

        Set<String> expectedSet = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        Set<String> actualSet = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        expectedSet.addAll(TestResultStore.expectedStatesAndUTs);
        actualSet.addAll(actualStates);

        // 6. Find missing and extra entries
        Set<String> missingStates = new TreeSet<>(expectedSet);
        missingStates.removeAll(actualSet);

        Set<String> extraStates = new TreeSet<>(actualSet);
        extraStates.removeAll(expectedSet);

        // 7. Results
        if (missingStates.isEmpty() && extraStates.isEmpty()) {
            System.out.println("✅ All Indian States and Union Territories are correctly listed.");
            TestResultStore.isstatecomparisonstatus=true;
        } else {
            System.out.println("❌ Discrepancies found:");
            TestResultStore.isstatecomparisonstatus=false;

            if (!missingStates.isEmpty()) {
                System.out.println("Missing states/UTs:");
                for (String state : missingStates) {
                    System.out.println(" - " + state);
                }
                TestResultStore.isstatecomparisonstatus=false;
            }

            if (!extraStates.isEmpty()) {
                System.out.println("Unexpected states/UTs in dropdown:");
                for (String state : extraStates) {
                    System.out.println(" - " + state);
                }
                TestResultStore.isstatecomparisonstatus=false;
            }
        }
    }

    public void select_currency_for_registration(String currency) throws Throwable {
        wait.until(driver -> drp_currency_signup.isDisplayed());
        Select currencyactual = new Select(drp_currency_signup);
        currencyactual.selectByVisibleText(currency);
    }

    public void enter_email_in_registration(String email) throws Throwable {
        wait.until(driver -> txt_email_signup.isDisplayed() && txt_email_signup.isEnabled());
        txt_email_signup.sendKeys(email);
    }

    public void enter_password_Signup(String password) {
        // Wait until the password field is displayed and enter the password
        wait.until(driver -> txt_password_signup.isDisplayed() && txt_password_signup.isEnabled());
        txt_password_signup.sendKeys(password);

        // Wait until the eye button is displayed
        wait.until(driver -> btn_eye_pass_signup.isDisplayed() && btn_eye_pass_signup.isEnabled());

        try {
            // Click the eye button
            btn_eye_pass_signup.click();
        } catch (ElementClickInterceptedException e) {
            executor.executeScript("arguments[0].click();", btn_eye_pass_signup);
        }
    }

    public void click_18plus_And_tc() {
        wait.until(driver -> chk_18_signup.isDisplayed());
        chk_18_signup.click();
        wait.until(driver -> chk_tc_signup.isDisplayed());
        chk_tc_signup.click();

    }

    public void signup_submit() {
        wait.until(driver -> btn_submit_signup.isDisplayed());
        btn_submit_signup.click();
    }

    public void verify_signup_success() {
        wait.until(driver -> signup_verify.isDisplayed());
        Assert.assertTrue(signup_verify.isDisplayed());
    }

    public void click_ok_in_signup_success() {
        wait.until(driver -> btn_ok_signup.isDisplayed());
        btn_ok_signup.click();
    }


}