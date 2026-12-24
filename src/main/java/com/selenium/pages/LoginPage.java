package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private final By txtUsername = By.id("user-name");
    private final By txtPassword = By.id("password");
    private final By btnLogin = By.id("login-button");
    private final By lblErrorMessage = By.cssSelector("[data-test='error']");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
     public void enterUsername(String username){
        driver.findElement(txtUsername).sendKeys(username);
    }

     public void enterPassword(String password){
        driver.findElement(txtPassword).sendKeys(password);
   }
     public void clickLoginButton(){
        driver.findElement(btnLogin).click();
   }
     public String errorMessage(){
       return driver.findElement(lblErrorMessage).getText();
   }


}
