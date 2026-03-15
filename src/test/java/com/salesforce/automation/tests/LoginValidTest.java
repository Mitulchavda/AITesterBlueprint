package com.salesforce.automation.tests;

import com.salesforce.automation.base.BaseTest;
import com.salesforce.automation.pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginValidTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        driver.get(properties.getProperty("baseUrl"));
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void testValidLogin() {
        try {
            String username = properties.getProperty("validUsername");
            String password = properties.getProperty("validPassword");
            loginPage.doLogin(username, password);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(
                    Integer.parseInt(properties.getProperty("explicitWaitSeconds", "15"))));
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("login.salesforce.com")));
            Assert.assertFalse(driver.getCurrentUrl().contains("login.salesforce.com"),
                    "Login failed — still on the login page after valid credentials");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Valid login test failed unexpectedly: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void testValidLoginWithRememberMe() {
        try {
            String username = properties.getProperty("validUsername");
            String password = properties.getProperty("validPassword");
            loginPage.doLoginWithRememberMe(username, password);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(
                    Integer.parseInt(properties.getProperty("explicitWaitSeconds", "15"))));
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("login.salesforce.com")));
            Assert.assertFalse(driver.getCurrentUrl().contains("login.salesforce.com"),
                    "Login with Remember Me failed — still on the login page");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Valid login with Remember Me test failed unexpectedly: " + e.getMessage());
        }
    }
}
