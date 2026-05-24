package pages;

import base.BasePage;
import org.openqa.selenium.*;
import java.util.List;

public class OrdersPage extends BasePage {

    private By orderRows = By.cssSelector("tbody tr");
    private By orderIds = By.cssSelector("tbody tr th");
    private By productNames = By.cssSelector("tbody tr td:nth-child(3)");
    private By viewButtons = By.xpath("//button[contains(text(),'View')]");
    private By orderDetailProductName = By.cssSelector(".title");

    public OrdersPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOrderHistoryDisplayed() {
        try {
            return waitForElements(orderRows).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public String getLatestOrderId() {
        try {
            return waitForElements(orderIds).get(0).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String getLatestProductName() {
        try {
            return waitForElements(productNames).get(0).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isOrderIdDisplayedForEachOrder() {
        try {
            List<WebElement> ids = waitForElements(orderIds);

            for (WebElement id : ids) {
                if (id.getText().trim().isEmpty()) {
                    return false;
                }
            }

            return ids.size() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    public void openLatestOrderDetails() {
        try {
            waitForElements(viewButtons).get(0).click();
        } catch (Exception e) {
            throw new RuntimeException("Unable to open order details: " + e.getMessage());
        }
    }

    public String getOrderDetailProductName() {
        return getText(orderDetailProductName);
    }
}