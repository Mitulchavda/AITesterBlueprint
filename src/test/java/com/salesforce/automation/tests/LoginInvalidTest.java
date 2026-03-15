package com.salesforce.automation.tests;

import com.salesforce.automation.base.BaseTest;
import com.salesforce.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginInvalidTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        driver.get(properties.getProperty("baseUrl"));
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void testEmptyUsernameAndEmptyPassword() {
        try {
            loginPage.doLogin("", "");
            Assert.assertTrue(loginPage.isErrorDisplayed(),
                    "Error message not displayed for empty username and empty password");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Empty credentials test failed unexpectedly: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void testValidUsernameAndEmptyPassword() {
        try {
            loginPage.doLogin(properties.getProperty("validUsername"), "");
            Assert.assertTrue(loginPage.isErrorDisplayed(),
                    "Error message not displayed for valid username with empty password");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Valid username with empty password test failed unexpectedly: " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void testEmptyUsernameAndValidPassword() {
        try {
            loginPage.doLogin("", properties.getProperty("validPassword"));
            Assert.assertTrue(loginPage.isErrorDisplayed(),
                    "Error message not displayed for empty username with valid password");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Empty username with valid password test failed unexpectedly: " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void testInvalidUsernameAndInvalidPassword() {
        try {
            loginPage.doLogin("invalid_user@test.com", "InvalidPass123!");
            Assert.assertTrue(loginPage.isErrorDisplayed(),
                    "Error message not displayed for invalid credentials");
            String errorText = loginPage.getErrorMessage();
            Assert.assertFalse(errorText.isEmpty(),
                    "Error message text is empty for invalid credentials");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Invalid credentials test failed unexpectedly: " + e.getMessage());
        }
    }

    @Test(priority = 5)
    public void testSqlInjectionInUsername() {
        try {
            loginPage.doLogin("' OR '1'='1' --", "anypassword");
            Assert.assertTrue(loginPage.isErrorDisplayed(),
                    "Error message not displayed for SQL injection attempt in username");
            Assert.assertTrue(driver.getCurrentUrl().contains("salesforce.com"),
                    "SQL injection bypassed login — security vulnerability detected");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("SQL injection test failed unexpectedly: " + e.getMessage());
        }
    }

    @Test(priority = 6)
    public void testSpecialCharactersInPassword() {
        try {
            loginPage.doLogin("testuser@salesforce.com", "!@#$%^&*()_+{}|:<>?");
            Assert.assertTrue(loginPage.isErrorDisplayed(),
                    "Error message not displayed for special characters in password");
        } catch (AssertionError e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Special characters in password test failed unexpectedly: " + e.getMessage());
        }
    }
}
