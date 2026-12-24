package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckoutOverviewPage {
	
	private WebDriver driver;
	
	public CheckoutOverviewPage(WebDriver driver) {
		this.driver = driver;
	}
	
	private By lblOverviewTitle = By.xpath("//span[@class='title']");
	private By lblItemNames = By.xpath("//div[@class='cart_list']//div[@class='cart_item']//div[@data-test='inventory-item-name']");
	private By lblItemPrices = By.xpath("//div[@class='inventory_item_price']");
	private By lblPaymentInformation = By.xpath("//div[normalize-space()='Payment Information:']");
	private By lblShippingInformation = By.xpath("//div[normalize-space()='Shipping Information:']");
	private By lblItemTotal = By.xpath("");
	private By lblTax = By.xpath("");
	private By lblTotalPrice = By.xpath("");
	private By btnFinish = By.xpath("");
	private By btnCancel = By.xpath("");
	
	//Names of products
	public void productNames() {
		List<WebElement> names = driver.findElements(lblItemNames);
		for(WebElement nm:names) {
			System.out.println("Names of each product "+nm.getText());
		}
	}
	
	//prices
	public void productPrices() {
		List<WebElement> prices = driver.findElements(lblItemPrices);
		for(WebElement pr:prices) {
			System.out.println("Prices of each product "+pr.getText());
		}
	}
	
	//paymentInformation
	public void paymentInformation() {
		System.out.println(driver.findElement(lblPaymentInformation).getText());
		System.out.println(driver.findElement(By.xpath("//div[normalize-space()='SauceCard #31337']")));
	}
	
	//Shipping information
	public void  shippingInformation() {
		
	}
	
	
	
	
}
