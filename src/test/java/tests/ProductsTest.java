
package tests;

import com.selenium.pages.LoginPage;
import com.selenium.pages.ProductsPage;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductsTest extends BaseTest {

    LoginPage login;
    ProductsPage products;

    @BeforeMethod
    public void loginToApplication() {

        login = new LoginPage(driver);

        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLoginButton();

        products = new ProductsPage(driver);

        Assert.assertTrue(
                products.productTitle("Products"),
                "Products page is not displayed"
        );
    }

    // PR-01: Verify Products page title
    @Test
    public void verifyProductsTitle() {

        Assert.assertTrue(
                products.productTitle("Products")
        );
    }

    // PR-02: Verify product count
    @Test
    public void verifyProductCount() {

        List<String> names = products.getProductNames();

        Assert.assertEquals(names.size(), 6);
    }

    // PR-03: Verify product price and description
    @Test
    public void verifyProductDetails() {

        String productName = "Sauce Labs Backpack";

        String price = products.productPrice(productName);
        String description = products.productDescription(productName);

        Assert.assertNotEquals(price, "Product not found");
        Assert.assertTrue(price.startsWith("$"));

        Assert.assertNotEquals(description, "Product not found");
        Assert.assertFalse(description.isEmpty());
    }

    // PR-04: Verify A to Z sorting
    @Test
    public void verifySortingAtoZ() {

        products.productsSort("Name(a to z)");

        List<String> actualNames = products.getProductNames();

        List<String> expectedNames = new ArrayList<>(actualNames);

        Collections.sort(expectedNames);

        Assert.assertEquals(actualNames, expectedNames);
    }

    // PR-05: Verify price sorting
    @Test
    public void verifySortingLowToHigh() {

        products.productsSort("price(low to high)");

        List<Double> actualPrices = products.getProductPrices();

        List<Double> expectedPrices = new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices);

        Assert.assertEquals(actualPrices, expectedPrices);
    }

    // PR-06: Verify add and remove cart functionality
    @Test
    public void verifyAddAndRemoveProduct() {

        String productName = "Sauce Labs Backpack";

        products.addtoCart(productName);

        Assert.assertTrue(products.isCartBadgeDisplayed());

        Assert.assertEquals(products.cartBadge("cart"), "1");

        String result = products.remove(productName);

        Assert.assertEquals(result, "Successfully removed");

        Assert.assertFalse(products.isCartBadgeDisplayed());
    }

    // PR-07: Verify product details navigation
    @Test
    public void verifyProductDetailsNavigation() {

        products.getProductDetails("Sauce Labs Backpack");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory-item.html"),
                "Product details page was not opened"
        );
    }
}
