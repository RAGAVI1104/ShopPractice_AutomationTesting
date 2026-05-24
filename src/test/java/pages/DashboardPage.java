package pages;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class DashboardPage extends BasePage {

    private By productCards = By.cssSelector(".card");
    private By productNames = By.cssSelector(".card-body h5 b");
    private By productPrices = By.cssSelector(".card-body .text-muted");
    private By addToCartButtons = By.xpath("//button[contains(text(),'Add To Cart')]");
    private By cartButton = By.xpath("//button[@routerlink='/dashboard/cart']");
    private By ordersButton = By.xpath("//button[@routerlink='/dashboard/myorders']");
    private By logoutButton = By.xpath("//button[contains(text(),'Sign Out')]");
    private By cartBadge = By.cssSelector("button[routerlink='/dashboard/cart'] label");
    private By toastMessage = By.cssSelector("#toast-container");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDashboardLoaded() {
        try {
            waitForSpinnerToDisappear();
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(productCards, 0));
            return driver.findElements(productCards).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public int getProductCount() {
        waitForSpinnerToDisappear();
        return driver.findElements(productCards).size();
    }

    public boolean areProductNamesAndPricesDisplayed() {
        try {
            waitForSpinnerToDisappear();

            List<WebElement> names = driver.findElements(productNames);
            List<WebElement> prices = driver.findElements(productPrices);

            return !names.isEmpty() && !prices.isEmpty();

        } catch (Exception e) {
            return false;
        }
    }

    public String getFirstProductName() {
        waitForSpinnerToDisappear();
        return driver.findElements(productNames).get(0).getText().trim();
    }

    public void addFirstProductToCart() {
        try {
            waitForSpinnerToDisappear();

            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(addToCartButtons, 0));

            WebElement button = driver.findElements(addToCartButtons).get(0);

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);
            waitForSpinnerToDisappear();
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

            wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessage));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessage));
            waitForSpinnerToDisappear();

        } catch (Exception e) {
            throw new RuntimeException("Unable to add first product to cart: " + e.getMessage());
        }
    }

    public void addMultipleProductsToCart(int count) {
        try {
            for (int i = 0; i < count; i++) {
                waitForSpinnerToDisappear();

                wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(addToCartButtons, i));

                WebElement button = driver.findElements(addToCartButtons).get(i);

                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);
                waitForSpinnerToDisappear();
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

                wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessage));
                wait.until(ExpectedConditions.invisibilityOfElementLocated(toastMessage));
                waitForSpinnerToDisappear();
            }

        } catch (Exception e) {
            throw new RuntimeException("Unable to add multiple products: " + e.getMessage());
        }
    }

    public int getCartBadgeCountAsNumber() {
        try {
            waitForSpinnerToDisappear();

            String text = wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge))
                    .getText()
                    .replaceAll("[^0-9]", "");

            if (text.isEmpty()) {
                return 0;
            }

            return Integer.parseInt(text);

        } catch (Exception e) {
            return 0;
        }
    }

    public void goToCart() {
        click(cartButton);
    }

    public void goToOrders() {
        click(ordersButton);
    }

    public void logout() {
        click(logoutButton);
        waitForSpinnerToDisappear();
    }
}