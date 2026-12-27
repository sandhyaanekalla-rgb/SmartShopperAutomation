
package tests;

import com.selenium.pages.LoginPage;
import com.selenium.pages.ProductsPage;
import com.selenium.pages.ProductDetailsPage;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductDetailsTest extends BaseTest {

    LoginPage login;
    ProductsPage products;
    ProductDetailsPage productDetails;

    @BeforeMethod
    public void setupProductDetails() {

        login = new LoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLoginButton();

        products = new ProductsPage(driver);

        products.getProductDetails("Sauce Labs Backpack");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".inventory_details_name.large_size")
        ));

        productDetails = new ProductDetailsPage(driver);
    }

    @Test
    public void verifyProductName() {

        String expectedName = "Sauce Labs Backpack";

        Assert.assertEquals(
                productDetails.getProductDescription(expectedName)
                        .equals("No item found"),
                false,
                "Product was not found"
        );
    }

    @Test
    public void verifyProductDescription() {

        String description =
                productDetails.getProductDescription("Sauce Labs Backpack");

        Assert.assertNotEquals(description, "No item found");
        Assert.assertFalse(description.isEmpty());
    }

    @Test
    public void verifyProductPrice() {

        String price =
                productDetails.getProductPrice("Sauce Labs Backpack");

        Assert.assertTrue(
                price.startsWith("$"),
                "Product price is invalid"
        );
    }

    @Test
    public void addProductToCart() {

        productDetails.btnClick();

        Assert.assertTrue(
                driver.findElement(
                        By.className("shopping_cart_badge")
                ).isDisplayed(),
                "Product was not added to cart"
        );
    }

    @Test
    public void removeProductFromCart() {

        productDetails.btnClick();

        productDetails.clickOnRemoveBtn();

        Assert.assertTrue(
                driver.findElements(
                        By.className("shopping_cart_badge")
                ).isEmpty(),
                "Product was not removed from cart"
        );
    }

    @Test
    public void backToProducts() {

        productDetails.setBtnBackToProductsPage();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Navigation to Products page failed"
        );
    }
}
