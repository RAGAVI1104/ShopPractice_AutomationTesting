package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class CartTest extends BaseTest {

    DashboardPage dashboard;

    @BeforeMethod
    public void loginAndAddProduct() {
        try {
            LoginPage login = new LoginPage(driver);
            login.login(
                    ConfigReader.getProperty("validEmail"),
                    ConfigReader.getProperty("validPassword")
            );

            dashboard = new DashboardPage(driver);
            Assert.assertTrue(dashboard.isDashboardLoaded(), "Dashboard not loaded after login");

            dashboard.addFirstProductToCart();

        } catch (Exception e) {
            Assert.fail("Cart test setup failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyAddedProductAppearsInCart() {
        try {
            String productName = dashboard.getFirstProductName();

            dashboard.goToCart();

            CartPage cart = new CartPage(driver);

            Assert.assertTrue(cart.isProductPresent(productName), "Added product not found in cart");

        } catch (Exception e) {
            Assert.fail("Cart product verification failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyDeleteProductFromCart() {
        try {
            dashboard.goToCart();

            CartPage cart = new CartPage(driver);
            String productName = cart.getFirstCartProductName();

            cart.deleteFirstProduct();

            Assert.assertTrue(cart.isProductRemoved(productName), "Product still visible after delete");

        } catch (Exception e) {
            Assert.fail("Delete cart product test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyCartTotalPriceIsCalculated() {
        try {
            dashboard.goToCart();

            CartPage cart = new CartPage(driver);

            double total = cart.getTotalPriceFromCart();

            Assert.assertTrue(total > 0, "Cart total price is not valid");

        } catch (Exception e) {
            Assert.fail("Cart total price test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyOrderPlacedSuccessfully() {
        try {
            dashboard.goToCart();

            CartPage cart = new CartPage(driver);
            cart.clickCheckout();

            CheckoutPage checkout = new CheckoutPage(driver);
            checkout.selectCountry(ConfigReader.getProperty("country"));
            checkout.placeOrder();

            Assert.assertTrue(checkout.isOrderPlacedSuccessfully(), "Order not placed successfully");
            Assert.assertTrue(checkout.getOrderId().length() > 0, "Order ID not displayed");

        } catch (Exception e) {
            Assert.fail("Order placement test failed: " + e.getMessage());
        }
    }
}