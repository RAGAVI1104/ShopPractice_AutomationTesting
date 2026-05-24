package pages;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CartPage extends BasePage {

    private By cartItems = By.cssSelector(".cartSection h3");
    private By cartPrices = By.cssSelector(".prodTotal p");
    private By deleteButtons = By.cssSelector(".cartSection button");
    private By checkoutButton = By.xpath("//button[contains(text(),'Checkout')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductPresent(String productName) {
        try {
            List<WebElement> items = waitForElements(cartItems);

            for (WebElement item : items) {
                if (item.getText().trim().equalsIgnoreCase(productName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public String getFirstCartProductName() {
        return waitForElements(cartItems).get(0).getText().trim();
    }

    public void deleteFirstProduct() {
        try {
            waitForSpinnerToDisappear();

            List<WebElement> buttons = driver.findElements(deleteButtons);

            if (buttons.isEmpty()) {
                throw new RuntimeException("Delete button not found in cart");
            }

            WebElement deleteBtn = buttons.get(0);

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", deleteBtn);
            wait.until(ExpectedConditions.elementToBeClickable(deleteBtn));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", deleteBtn);

            wait.until(ExpectedConditions.stalenessOf(deleteBtn));

        } catch (Exception e) {
            throw new RuntimeException("Unable to delete product: " + e.getMessage());
        }
    }

    public boolean isProductRemoved(String productName) {
        return !isProductPresent(productName);
    }

    public double getTotalPriceFromCart() {
        try {
            List<WebElement> prices = waitForElements(cartPrices);
            double total = 0;

            for (WebElement price : prices) {
                String value = price.getText().replaceAll("[^0-9.]", "");
                if (!value.isEmpty()) {
                    total += Double.parseDouble(value);
                }
            }

            return total;
        } catch (Exception e) {
            throw new RuntimeException("Unable to calculate total price: " + e.getMessage());
        }
    }

    public void clickCheckout() {
        click(checkoutButton);
    }
}