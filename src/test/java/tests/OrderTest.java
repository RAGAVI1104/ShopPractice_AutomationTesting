package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;
import utilities.ConfigReader;

public class OrderTest extends BaseTest {

    @BeforeMethod
    public void createOrderBeforeOrderHistoryTest() {
        try {
            LoginPage login = new LoginPage(driver);
            login.login(
                    ConfigReader.getProperty("validEmail"),
                    ConfigReader.getProperty("validPassword")
            );

            DashboardPage dashboard = new DashboardPage(driver);
            Assert.assertTrue(dashboard.isDashboardLoaded(), "Dashboard not loaded");

            dashboard.addFirstProductToCart();
            dashboard.goToCart();

            CartPage cart = new CartPage(driver);
            cart.clickCheckout();

            CheckoutPage checkout = new CheckoutPage(driver);
            checkout.selectCountry(ConfigReader.getProperty("country"));
            checkout.placeOrder();

            Assert.assertTrue(checkout.isOrderPlacedSuccessfully(), "Order was not created");

        } catch (Exception e) {
            Assert.fail("Order setup failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyOrderHistoryPageDisplaysOrders() {
        try {
            DashboardPage dashboard = new DashboardPage(driver);
            dashboard.goToOrders();

            OrdersPage orders = new OrdersPage(driver);

            Assert.assertTrue(orders.isOrderHistoryDisplayed(), "Order history is empty");

        } catch (Exception e) {
            Assert.fail("Order history test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyOrderIdDisplayedForEachOrder() {
        try {
            DashboardPage dashboard = new DashboardPage(driver);
            dashboard.goToOrders();

            OrdersPage orders = new OrdersPage(driver);

            Assert.assertTrue(orders.isOrderIdDisplayedForEachOrder(), "Order ID missing");

        } catch (Exception e) {
            Assert.fail("Order ID verification failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyOrderDetailProductNameMatches() {
        try {
            DashboardPage dashboard = new DashboardPage(driver);
            dashboard.goToOrders();

            OrdersPage orders = new OrdersPage(driver);

            Assert.assertTrue(orders.isOrderHistoryDisplayed(), "No order found in order history");

            String expectedProduct = orders.getLatestProductName();

            orders.openLatestOrderDetails();

            String actualProduct = orders.getOrderDetailProductName();

            Assert.assertTrue(
                    actualProduct.toLowerCase().contains(expectedProduct.toLowerCase()),
                    "Order detail product mismatch"
            );

        } catch (Exception e) {
            Assert.fail("Order detail test failed: " + e.getMessage());
        }
    }
}