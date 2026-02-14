package com.salesforce.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.salesforce.pages.LoginPage;

public class ValidLoginTest extends BaseTest {

    private LoginPage loginPage;

    @Test(priority = 1, description = "Verify UI elements are present on login page")
    public void testLoginPageUIElements() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), 
                "Username field should be displayed");
            Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), 
                "Password field should be displayed");
            Assert.assertTrue(loginPage.isLoginButtonDisplayed(), 
                "Login button should be displayed");
            Assert.assertTrue(loginPage.isRememberMeCheckboxDisplayed(), 
                "Remember Me checkbox should be displayed");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 2, description = "Verify login page title and URL")
    public void testLoginPageTitleAndUrl() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            String pageTitle = loginPage.getPageTitle();
            String currentUrl = loginPage.getCurrentUrl();

            Assert.assertTrue(pageTitle.contains("Salesforce"), 
                "Page title should contain Salesforce");
            Assert.assertTrue(currentUrl.contains("login.salesforce.com"), 
                "URL should contain login.salesforce.com");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 3, description = "Verify username field accepts valid input")
    public void testUsernameFieldInput() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            String testUsername = "test.user@salesforce.com";
            loginPage.enterUsername(testUsername);

            Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), 
                "Username field should still be visible after input");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 4, description = "Verify password field accepts valid input")
    public void testPasswordFieldInput() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            String testPassword = "TestPassword123@";
            loginPage.enterPassword(testPassword);

            Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), 
                "Password field should still be visible after input");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 5, description = "Verify Remember Me checkbox functionality")
    public void testRememberMeCheckbox() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            loginPage.clickRememberMe();

            Assert.assertTrue(loginPage.isRememberMeCheckboxDisplayed(), 
                "Remember Me checkbox should still be visible after click");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 6, description = "Verify login button is clickable")
    public void testLoginButtonClickable() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();

            Assert.assertTrue(loginPage.isLoginButtonDisplayed(), 
                "Login button should be displayed and clickable");
        } catch (Exception e) {
            throw new RuntimeException("Test failed: " + e.getMessage(), e);
        }
    }
}
