package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class ProductsPage {

    static WebDriver driver;

    By lblProductsTitle = By.className("title");
    By ddlProductSort = By.className("product_sort_container");
    By lblProductNames = By.className("inventory_item_name");
    By lblProductPrices = By.className("inventory_item_price");
    By lblProductDescription = By.className("inventory_item_desc");
    By btnAddToCart = By.cssSelector(".btn.btn_primary.btn_small.btn_inventory");
    By btnRemove = By.cssSelector(".btn.btn_secondary.btn_small.btn_inventory");
    By lnkShoppingCart = By.className("shopping_cart_link");
    By lblCartBadge = By.className("shopping_cart_badge");
    By btnMenu = By.id("react-burger-menu-btn");

    public ProductsPage(WebDriver driver) {
        ProductsPage.driver = driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // Moved here
    }

    public boolean productTitle(String pagefound) {
        List<WebElement> items = driver.findElements(lblProductsTitle);

        for (WebElement item : items) {
            if (pagefound.equals(item.getText())) {
                return true;
            }
        }
        return false;
    }

    public void productsSort(String products_sort) {
        Select select = new Select(driver.findElement(ddlProductSort));

        if (products_sort.equals("Name(a to z)")) {
            select.selectByIndex(0);
        } else if (products_sort.equals("Name(z to a)")) {
            select.selectByIndex(1);
        } else if (products_sort.equals("price(low to high)")) {
            select.selectByIndex(2);
        } else {
            select.selectByIndex(3);
        }
    }

    public void productName(String product_Name) {
        List<WebElement> items = driver.findElements(lblProductNames);

        System.out.println("Items correctly Available");
        System.out.println("---------------------------");

        for (WebElement item : items) {
            System.out.println(item.getText());
        }
    }

    public String productPrice(String product_Name) {
        List<WebElement> items = driver.findElements(lblProductNames);
        List<WebElement> prices = driver.findElements(lblProductPrices);

        for (int i = 0; i < items.size(); i++) {
            if (product_Name.equals(items.get(i).getText())) {
                return prices.get(i).getText();
            }
        }
        return "Product not found";
    }

    public String productDescription(String product_Name) {
        List<WebElement> descriptions = driver.findElements(lblProductDescription);
        List<WebElement> items = driver.findElements(lblProductNames);

        for (int i = 0; i < items.size(); i++) {
            if (product_Name.equals(items.get(i).getText())) {
                return descriptions.get(i).getText();
            }
        }
        return "Product not found";
    }

    public void addtoCart(String addto_Cart) {
        // Targets the specific button inside the matching product's card
        By itemAddBtn = By.xpath("//div[text()='" + addto_Cart + "']/ancestor::div[@class='inventory_item']//button[text()='Add to cart']");
        driver.findElement(itemAddBtn).click();
    }

    public String remove(String removeItem) {
        By itemRemoveBtn = By.xpath("//div[text()='" + removeItem + "']/ancestor::div[@class='inventory_item']//button[text()='Remove']");
        List<WebElement> removeBtn = driver.findElements(itemRemoveBtn);

        if (!removeBtn.isEmpty()) {
            removeBtn.get(0).click();
            return "Successfully removed";
        }
        return "CANNOT REMOVE: PRODUCT NOT FOUND";
    }

    public void shoppingCart(String shopping_Cart) {
        driver.findElement(lnkShoppingCart).click();
    }

    public String cartBadge(String cart_Badge) {
        return driver.findElement(lblCartBadge).getText();
    }

    public void menu(String menu) {
        driver.findElement(btnMenu).click();
    }

    public static void getProductDetails(String product_name)  {
        List<WebElement> items = driver.findElements(By.className("inventory_item_name"));
        for (WebElement item : items) {
            if (item.getText().equals(product_name)) {
                System.out.println(item.getText());
                item.click();

                return; // Prevents StaleElementReferenceException
            }
        }
    }

    public List<String> getProductNames() {

        List<String> names = new java.util.ArrayList<>();

        List<WebElement> items = driver.findElements(lblProductNames);

        for (WebElement item : items) {
            names.add(item.getText());
        }

        return names;
    }

    public List<Double> getProductPrices() {

        List<Double> prices = new java.util.ArrayList<>();

        List<WebElement> items = driver.findElements(lblProductPrices);

        for (WebElement item : items) {
            String price = item.getText().replace("$", "");
            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(lblCartBadge).isEmpty();
    }
}
