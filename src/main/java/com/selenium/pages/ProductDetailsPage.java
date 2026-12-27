
package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage {

    private final WebDriver driver;

    private final By blProductName =
            By.cssSelector(".inventory_details_name.large_size");

    private final By blProductDescription =
                By.className("inventory_details_desc");

    private final By blProductPrice =
            By.className("inventory_details_price");

    private final By btnAddToCart = By.id("add-to-cart");

    private final By btnBackToProducts = By.id("back-to-products");

    private final By btnRemove = By.id("remove");

    private final By alterTheButtonRemoveAndAdd =
            By.xpath("//button[@id='remove' or @id='add-to-cart']");

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductName() {

        return driver.findElement(blProductName).getText();
    }

    public String getProductDescription(String item_des) {

        String name = driver.findElement(blProductName).getText();

        if (name.equals(item_des)) {
            return driver.findElement(blProductDescription).getText();
        }

        return "No item found";
    }

    public String getProductPrice(String itemName) {

        String name = driver.findElement(blProductName).getText();

        if (name.equals(itemName)) {
            return driver.findElement(blProductPrice).getText();
        }

        return "No item found";
    }

    public void btnClick() {
        driver.findElement(btnAddToCart).click();
    }

    public void setBtnBackToProductsPage() {
        driver.findElement(btnBackToProducts).click();
    }

    public void clickOnRemoveBtn() {
        driver.findElement(btnRemove).click();
    }

    public boolean addToCart(String s) {

        String name = driver.findElement(blProductName).getText();

        if (name.equals(s)) {
            driver.findElement(alterTheButtonRemoveAndAdd).click();
            return true;
        }

        return false;
    }

    public boolean removeFromCart(String s) {

        String name = driver.findElement(blProductName).getText();

        if (name.equals(s) &&
                driver.findElements(btnRemove).size() > 0) {

            driver.findElement(btnRemove).click();
            return true;
        }

        return false;
    }
    public boolean isAddToCartButtonDisplayed() {
        return driver.findElement(btnAddToCart).isDisplayed();
    }

    public boolean isRemoveButtonDisplayed() {
        return driver.findElement(btnRemove).isDisplayed();
    }

    public void alterTheButton() {
        driver.findElement(alterTheButtonRemoveAndAdd).click();
    }
}
