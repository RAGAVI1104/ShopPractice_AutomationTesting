package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class ProductTest extends BaseTest {

    @BeforeMethod
    public void loginBeforeProductTest() {
        LoginPage login = new LoginPage(driver);
        login.login(ConfigReader.getProperty("validEmail"), ConfigReader.getProperty("validPassword"));
    }

    @Test
    public void verifyProductDashboardLoads() {
        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.getProductCount() > 0, "No products displayed");
    }

    @Test
    public void verifyEachProductHasNameAndPrice() {
        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.areProductNamesAndPricesDisplayed(), "Product name or price missing");
    }

    @Test
    public void verifyAddProductToCartUpdatesCartBadge() {
        DashboardPage dashboard = new DashboardPage(driver);

        dashboard.addFirstProductToCart();

        Assert.assertTrue(dashboard.getCartBadgeCountAsNumber() >= 1, "Cart badge not updated");
    }

    @Test
    public void verifyMultipleProductsCanBeAddedWithoutNavigation() {
        DashboardPage dashboard = new DashboardPage(driver);

        dashboard.addMultipleProductsToCart(2);

        Assert.assertTrue(dashboard.getCartBadgeCountAsNumber() >= 2, "Multiple products not added");
    }
}