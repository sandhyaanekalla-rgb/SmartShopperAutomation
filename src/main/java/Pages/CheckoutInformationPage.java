package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInformationPage {
	
	private static WebDriver driver;
	
	public CheckoutInformationPage(WebDriver driver) {
		this.driver = driver;
	}
	
	private By txtFirstName = By.xpath("//input[@id='first-name']");
	private By txtLastName = By.xpath("//input[@id='last-name']");
	private By txtPostalCode = By.xpath("//input[@id='postal-code']");
	private By btnContinue = By.xpath("//input[@id='continue']");
	private By btnCancel = By.xpath("//button[@id='cancel']");
	private By lblErrorMessage = By.xpath("//h3[normalize-space()='Error: First Name is required']");
	

	
	//Opens the CheckoutInformationPage 
 	public void checkoutButton() {
		driver.findElement(By.xpath("//button[@id='checkout']")).click();
	}
 	
 	//FirstName method
 	public void firstName(String text) {
 		driver.findElement(txtFirstName).sendKeys(text);
 	}
 	
 	//LastName method 
 	public void lastName(String text) {
 		driver.findElement(txtLastName).sendKeys(text);
 	}
 	
 	//Zip or Postal code
 	public void postalCode(String pin) {
 		driver.findElement(txtPostalCode).sendKeys(pin);
 	}
 	
 	//continue button method
 	public void continueMethod() {
 		driver.findElement(btnContinue).click();
 	}
 	
 	//cancel button method
 	public void cancelMethod() {
 		driver.findElement(btnCancel).click();
 	}
 	
 	//ErrormessageDisplay
 	public void errorMessageDisplay() {
 		driver.findElement(lblErrorMessage).getText();
 	}
	
}
