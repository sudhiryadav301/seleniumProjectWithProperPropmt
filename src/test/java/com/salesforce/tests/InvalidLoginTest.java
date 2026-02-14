package com.salesforce.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.salesforce.pages.LoginPage;

public class InvalidLoginTest extends BaseTest {

    private LoginPage loginPage;

    @Test(priority = 1, description = "Verify login with empty username and password")
    public void testLoginWithEmptyCredentials() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            loginPage.enterUsername("");
            loginPage.enterPassword("");
            loginPage.clickLoginButton();

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for empty credentials");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 2, description = "Verify login with empty username")
    public void testLoginWithEmptyUsername() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            loginPage.enterUsername("");
            loginPage.enterPassword("TestPassword123@");
            loginPage.clickLoginButton();

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for empty username");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 3, description = "Verify login with empty password")
    public void testLoginWithEmptyPassword() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            loginPage.enterUsername("test.user@salesforce.com");
            loginPage.enterPassword("");
            loginPage.clickLoginButton();

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for empty password");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 4, description = "Verify login with invalid email format")
    public void testLoginWithInvalidEmailFormat() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            loginPage.enterUsername("invalidemail");
            loginPage.enterPassword("TestPassword123@");
            loginPage.clickLoginButton();

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for invalid email format");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 5, description = "Verify login with incorrect password")
    public void testLoginWithIncorrectPassword() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            loginPage.enterUsername("test.user@salesforce.com");
            loginPage.enterPassword("WrongPassword123");
            loginPage.clickLoginButton();

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for incorrect password");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 6, description = "Verify login with special characters in username")
    public void testLoginWithSpecialCharactersInUsername() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            loginPage.enterUsername("test@#$%^&*");
            loginPage.enterPassword("TestPassword123@");
            loginPage.clickLoginButton();

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for invalid characters in username");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 7, description = "Verify login with whitespace in credentials")
    public void testLoginWithWhitespaceInCredentials() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            loginPage.enterUsername("   ");
            loginPage.enterPassword("   ");
            loginPage.clickLoginButton();

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for whitespace only credentials");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 8, description = "Verify login with very long username")
    public void testLoginWithVeryLongUsername() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            String longUsername = "a".repeat(300) + "@salesforce.com";
            loginPage.enterUsername(longUsername);
            loginPage.enterPassword("TestPassword123@");
            loginPage.clickLoginButton();

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for extremely long username");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 9, description = "Verify login with SQL injection attempt")
    public void testLoginWithSqlInjectionAttempt() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            loginPage.enterUsername("' OR '1'='1");
            loginPage.enterPassword("' OR '1'='1");
            loginPage.clickLoginButton();

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for SQL injection attempt");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 10, description = "Verify login page returns to login page on invalid credentials")
    public void testLoginPageStaysOnLoginPageWithInvalidCredentials() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            String urlBeforeLogin = loginPage.getCurrentUrl();

            loginPage.enterUsername("invalid@email.com");
            loginPage.enterPassword("InvalidPassword");
            loginPage.clickLoginButton();

            String urlAfterLogin = loginPage.getCurrentUrl();

            Assert.assertTrue(urlAfterLogin.contains("login.salesforce.com"), 
                "User should remain on login page after invalid login attempt");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }
}
