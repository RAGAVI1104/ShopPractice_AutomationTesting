package pages;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CheckoutPage extends BasePage {

    private By countryInput = By.xpath("//input[@placeholder='Select Country']");
    private By countryOptions = By.cssSelector(".ta-results button");
    private By placeOrderButton = By.xpath("//a[contains(text(),'Place Order')]");
    private By confirmationMessage = By.cssSelector(".hero-primary");
    private By orderId = By.cssSelector("label.ng-star-inserted");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void selectCountry(String countryName) {
        try {
            type(countryInput, countryName);

            List<WebElement> options = waitForElements(countryOptions);

            for (WebElement option : options) {
                if (option.getText().trim().equalsIgnoreCase(countryName)) {
                    option.click();
                    waitForSpinnerToDisappear();
                    return;
                }
            }

            throw new RuntimeException("Country not found: " + countryName);

        } catch (Exception e) {
            throw new RuntimeException("Unable to select country: " + e.getMessage());
        }
    }

    public void placeOrder() {
        try {
            waitForSpinnerToDisappear();

            WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(placeOrderButton));

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", button
            );

            wait.until(ExpectedConditions.elementToBeClickable(button));

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

        } catch (Exception e) {
            throw new RuntimeException("Unable to place order: " + e.getMessage());
        }
    }

    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

    public String getOrderId() {
        return getText(orderId);
    }

    public boolean isOrderPlacedSuccessfully() {
        return getConfirmationMessage().toLowerCase().contains("thankyou");
    }
}