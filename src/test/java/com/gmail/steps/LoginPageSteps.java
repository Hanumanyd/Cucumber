


package com.gmail.steps;

import com.pages.LoginPage;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

import java.util.logging.LogManager;

import static org.junit.Assert.assertEquals;

public class LoginPageSteps {
    final private LoginPage loginPage;

    public static Logger log;

    public ReadConfig readConfig;

    @Before
    public void setup1()
    {
        readConfig = new ReadConfig();

        System.out.println("Setup-Sanity method executed..");

        String browser = readConfig.getBrowser();

        //launch browser
        switch(browser.toLowerCase())
        {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;

            case "msedge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            default:
                driver = null;
                break;

        }


        log.fatal("Setup1 executed...");


    }


    public LoginPageSteps()
    {
        loginPage = new LoginPage();
    }

    @Given("^I am on Gmail homepage$")
    public void I_am_on_Gmail_homepage(){
        log = LogManager.getLogger("LoginPageSteps");
        loginPage.goToURL();
        throw new io.cucumber.java.PendingException();
        log.info("Gmail HomePage");
    }

    @When("^I enter incorrect login credentials$")
    public void I_enter_incorrect_login_credentials()  {
        log = LogManager.getLogger("LoginPageSteps");
        loginPage.enterInvalidCredentials();
        throw new io.cucumber.java.PendingException();
        log.info("enter incorrect login credentials");
    }

    @Then("^I should see message for incorrect credentials$")
    public void I_should_see_message_for_incorrect_credentials() {
        assertEquals("Message for incorrect email/password did not appear", "the email or password you entered is incorrect. ?".toLowerCase(), loginPage.getMessageText("invalidCredentials").toLowerCase());
        throw new io.cucumber.java.PendingException();
        log.info("message for incorrect credentials");
    }


    @When("^I leave \"([^\"]*)\" blank and continue$")
    public void I_leave_blank_and_continue(String credential) {
        loginPage.leaveCredentialBlank(credential);
        log.info("Leave credentials blank");
        throw new io.cucumber.java.PendingException();
    }


    @Then("^I should see message to enter email address$")
    public void I_should_see_message_to_enter_email_address() {
        assertEquals("Message to enter email address did not appear", "Enter your email address.".toLowerCase(), loginPage.getMessageText("enterEmail").toLowerCase());
        throw new io.cucumber.java.PendingException();
    }


    @Then("^I should see message enter  password$")
    public void I_should_see_message_enter_password() {
        assertEquals("Message to enter password did not appear", "Enter your password.".toLowerCase(), loginPage.getMessageText("enterPassword").toLowerCase());
        throw new io.cucumber.java.PendingException();
    }

}
