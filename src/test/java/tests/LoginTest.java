package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {ConfigReader.getProperty("validEmail"), ConfigReader.getProperty("validPassword"), true},
                {ConfigReader.getProperty("validEmail"), ConfigReader.getProperty("wrongPassword"), false}
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLoginWithValidAndInvalidCredentials(String email, String password, boolean expectedResult) {
        try {
            LoginPage login = new LoginPage(driver);
            login.login(email, password);

            if (expectedResult) {
                DashboardPage dashboard = new DashboardPage(driver);
                Assert.assertTrue(dashboard.isDashboardLoaded(), "Valid login failed");
            } else {
                Assert.assertTrue(login.getLoginErrorMessage().length() > 0, "Error message not shown for invalid login");
            }

        } catch (Exception e) {
            Assert.fail("Login test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyLogoutRedirectsToLoginPage() {
        try {
            LoginPage login = new LoginPage(driver);
            login.login(ConfigReader.getProperty("validEmail"), ConfigReader.getProperty("validPassword"));

            DashboardPage dashboard = new DashboardPage(driver);
            Assert.assertTrue(dashboard.isDashboardLoaded(), "Dashboard not loaded");

            dashboard.logout();

            LoginPage loginAfterLogout = new LoginPage(driver);
            Assert.assertTrue(loginAfterLogout.isLoginPageDisplayed(), "Logout did not redirect to login page");

        } catch (Exception e) {
            Assert.fail("Logout test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyEmptyUsernameAndPasswordValidation() {
        try {
            LoginPage login = new LoginPage(driver);
            login.clickLoginWithoutData();

            Assert.assertTrue(login.isEmailValidationDisplayed(), "Email validation not displayed");
            Assert.assertTrue(login.isPasswordValidationDisplayed(), "Password validation not displayed");

        } catch (Exception e) {
            Assert.fail("Empty login validation test failed: " + e.getMessage());
        }
    }
}