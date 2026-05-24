package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private By emailInput = By.id("userEmail");
    private By passwordInput = By.id("userPassword");
    private By loginButton = By.id("login");
    private By errorToast = By.cssSelector("#toast-container");
    private By emailValidation = By.xpath("//input[@id='userEmail']/following-sibling::div");
    private By passwordValidation = By.xpath("//input[@id='userPassword']/following-sibling::div");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
    }

    public void clickLoginWithoutData() {
        click(loginButton);
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(loginButton);
    }

    public String getLoginErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorToast)).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isLoginErrorDisplayed() {
        return getLoginErrorMessage().length() > 0;
    }

    public boolean isEmailValidationDisplayed() {
        return isDisplayed(emailValidation);
    }

    public boolean isPasswordValidationDisplayed() {
        return isDisplayed(passwordValidation);
    }
}