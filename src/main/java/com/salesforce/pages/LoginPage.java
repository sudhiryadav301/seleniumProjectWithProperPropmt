package com.salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.salesforce.utils.WaitUtils;

public class LoginPage {

    private WebDriver driver;

    @FindBy(xpath = "//input[@id='username']")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@id='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@id='rememberUn']")
    private WebElement rememberMeCheckbox;

    @FindBy(xpath = "//div[@id='error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//a[contains(@href, 'forgot')]")
    private WebElement forgotPasswordLink;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToLoginPage() {
        try {
            driver.navigate().to("https://login.salesforce.com/?locale=in");
            WaitUtils.waitForPageLoad(driver);
        } catch (Exception e) {
            throw new RuntimeException("Failed to navigate to login page: " + e.getMessage(), e);
        }
    }

    public void enterUsername(String username) {
        try {
            WaitUtils.waitForElementToBeVisible(driver, By.xpath("//input[@id='username']"));
            usernameField.clear();
            usernameField.sendKeys(username);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter username: " + e.getMessage(), e);
        }
    }

    public void enterPassword(String password) {
        try {
            WaitUtils.waitForElementToBeVisible(driver, By.xpath("//input[@id='password']"));
            passwordField.clear();
            passwordField.sendKeys(password);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter password: " + e.getMessage(), e);
        }
    }

    public void clickLoginButton() {
        try {
            WaitUtils.waitForElementToBeClickable(driver, By.xpath("//input[@id='Login']"));
            loginButton.click();
            WaitUtils.waitForPageLoad(driver);
        } catch (Exception e) {
            throw new RuntimeException("Failed to click login button: " + e.getMessage(), e);
        }
    }

    public void clickRememberMe() {
        try {
            WaitUtils.waitForElementToBeClickable(driver, By.xpath("//input[@id='rememberUn']"));
            rememberMeCheckbox.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click remember me checkbox: " + e.getMessage(), e);
        }
    }

    public String getErrorMessage() {
        try {
            WaitUtils.waitForElementToBeVisible(driver, By.xpath("//div[@id='error']"));
            return errorMessage.getText();
        } catch (Exception e) {
            throw new RuntimeException("Failed to get error message: " + e.getMessage(), e);
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void performLogin(String username, String password) {
        try {
            enterUsername(username);
            enterPassword(password);
            clickLoginButton();
        } catch (Exception e) {
            throw new RuntimeException("Failed to perform login: " + e.getMessage(), e);
        }
    }

    public String getCurrentUrl() {
        try {
            return driver.getCurrentUrl();
        } catch (Exception e) {
            throw new RuntimeException("Failed to get current URL: " + e.getMessage(), e);
        }
    }

    public String getPageTitle() {
        try {
            return driver.getTitle();
        } catch (Exception e) {
            throw new RuntimeException("Failed to get page title: " + e.getMessage(), e);
        }
    }

    public boolean isUsernameFieldDisplayed() {
        try {
            return usernameField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPasswordFieldDisplayed() {
        try {
            return passwordField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginButtonDisplayed() {
        try {
            return loginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRememberMeCheckboxDisplayed() {
        try {
            return rememberMeCheckbox.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
