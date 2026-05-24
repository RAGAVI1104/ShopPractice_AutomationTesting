package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.ConfigReader;

public class ValidationTest extends BaseTest {

    @Test
    public void verifyEmptyLoginFormValidation() {
        LoginPage login = new LoginPage(driver);
        login.clickLoginWithoutData();

        Assert.assertTrue(login.isEmailValidationDisplayed(), "Email validation message missing");
        Assert.assertTrue(login.isPasswordValidationDisplayed(), "Password validation message missing");
    }

    @Test
    public void verifyWrongPasswordValidation() {
        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("validEmail"),
                ConfigReader.getProperty("wrongPassword")
        );

        Assert.assertTrue(login.isLoginErrorDisplayed(), "Wrong password error not displayed");
    }
}