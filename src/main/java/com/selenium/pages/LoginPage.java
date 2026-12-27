package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private static WebDriver driver;


    static private By txtUsername = By.id("user-name");
    static private By txtPassword = By.id("password");
    static private By btnLogin = By.id("login-button");
    static private By lblErrorMessage = By.cssSelector("h3[data-test='error']");



    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        driver.findElement(txtUsername).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(txtPassword).sendKeys(password);

    }

    public void clickLoginButton() {
        driver.findElement(btnLogin).click();
    }

    public boolean errorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lblErrorMessage)).isDisplayed();
    }



}
