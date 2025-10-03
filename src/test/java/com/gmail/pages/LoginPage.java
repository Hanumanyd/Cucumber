package com.pages;

import com.UI.DriverElement;
import com.UI.DriverElementLocator;
import com.pages.BasePage;

import java.util.logging.LogManager;

// child class
public class LoginPage extends BasePage {
    private DriverElement email = new DriverElement(DriverElementLocator.ID, "identifierId");
    private DriverElement password = new DriverElement(DriverElementLocator.ID, "Passwd");
    private DriverElement signIn = new DriverElement(DriverElementLocator.XPATH, "//span[contains(text(),'Next')]");
    private DriverElement invalidCredOrPassword = new DriverElement(DriverElementLocator.ID, "error msg_0_Passwd");
    private DriverElement enterEmail = new DriverElement(DriverElementLocator.ID, "errormsg_0_Email");

    public void enterInvalidCredentials() {
        log = LogManager.getLogger("LoginPage");
        UIDriver.type(email, "invalid");
        //UIDriver.type(password, "invalid");
        UIDriver.click(signIn);
        log.info("InvalidCredentials");
    }

    public String getMessageText(String element) {
        log = LogManager.getLogger("LoginPage");
        switch (element.replaceAll(" ", "").toLowerCase()) {
            case ("invalidcredentials"):
            case ("enterpassword"):
                System.out.println(UIDriver.getText(invalidCredOrPassword));
                return UIDriver.getText(invalidCredOrPassword);

            case ("enteremail"):
                System.out.println(UIDriver.getText(enterEmail));
                return UIDriver.getText(enterEmail);

            default:
                throw new IllegalStateException("Message does not exist in Page");
        }
        log.info("getMessageText");
    }

    public void leaveCredentialBlank(String credential) {
        log = LogManager.getLogger("LoginPage");
        switch (credential.replaceAll(" ", "").toLowerCase()) {
            case "emailaddress":
                UIDriver.type(email, "");
                UIDriver.type(password, "a");
                break;

            case "password":
                UIDriver.type(email, "a");
                UIDriver.type(password, "");
                break;

            default:
                throw new IllegalStateException("Invalid case passed");
        }

        UIDriver.click(signIn);
        log.info("leaveCredentialBlank");

    }
}
