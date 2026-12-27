package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import java.time.Duration;

public class LoginPage {

    private static WebDriver driver;


    static private By txtUsername = By.id("user-name");
    static private By txtPassword = By.id("password");
    static private By btnLogin = By.id("login-button");
    static private By lblErrorMessage = By.cssSelector("h3[data-test='error']");
    static private By btnErrorClose = By.className("error-button");


    public LoginPage(WebDriver driver) {
        LoginPage.driver = driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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

    public boolean errorMessage(String error) {
        try {
            String actualError = driver.findElement(lblErrorMessage).getText();
            return actualError.contains(error);
        } catch (Exception e) {
            return false;
        }
    }

    public void closeErrorMessage(String close_error) {
        driver.findElement(btnErrorClose).click();
    }

}
