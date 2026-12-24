package tests;

import com.selenium.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{
    @Test
    public void validLoginTest(){
        LoginPage login=new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLoginButton();
        Assert.assertTrue(
                driver.getCurrentUrl() != null &&
                        driver.getCurrentUrl().contains("inventory.html"),
                "Login was unsuccessful"
        );    }
    @Test
    public void invalidUserTest(){
        LoginPage login=new LoginPage(driver);
        login.enterUsername("hcl");
        login.enterPassword("secret_sauce");
        login.clickLoginButton();
        Assert.assertEquals(login.errorMessage(),"Epic sadface: Username and password do not match any user in this service");
    }
    @Test
    public void invalidPasswordTest(){
        LoginPage login=new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("hcl");
        login.clickLoginButton();
        Assert.assertEquals(login.errorMessage(),"Epic sadface: Username and password do not match any user in this service");
    }
    @Test
    public void emptyUsernameTest(){

        LoginPage login=new LoginPage(driver);
        login.enterUsername("");
        login.enterPassword("secret_sauce");
        login.clickLoginButton();
        Assert.assertEquals(login.errorMessage(),"Epic sadface: Username is required");

    }
    @Test
    public void emptyPasswordTest(){
        LoginPage login=new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("");
        login.clickLoginButton();
        Assert.assertEquals(login.errorMessage(),"Epic sadface: Password is required");
    }
    @Test
    public void emptyUsernamePasswordTest(){
        LoginPage login=new LoginPage(driver);
        login.enterUsername("");
        login.enterPassword("");
        login.clickLoginButton();
        Assert.assertEquals(login.errorMessage(),"Epic sadface: Username is required");

    }
}
