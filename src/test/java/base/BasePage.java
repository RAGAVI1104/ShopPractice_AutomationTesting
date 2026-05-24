package base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ConfigReader;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    private By spinner = By.cssSelector(".ngx-spinner-overlay");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getTimeout()));
    }

    public void waitForSpinnerToDisappear() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));
        } catch (Exception ignored) {
        }
    }

    public WebElement waitForElement(By locator) {
        waitForSpinnerToDisappear();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        waitForSpinnerToDisappear();
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public List<WebElement> waitForElements(By locator) {
        waitForSpinnerToDisappear();
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public void click(By locator) {
        try {
            waitForSpinnerToDisappear();
            WebElement element = waitForClickable(locator);
            element.click();
        } catch (ElementClickInterceptedException e) {
            jsClick(locator);
        } catch (Exception e) {
            throw new RuntimeException("Unable to click element: " + locator + " | " + e.getMessage());
        }
    }

    public void jsClick(By locator) {
        try {
            waitForSpinnerToDisappear();
            WebElement element = waitForElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            throw new RuntimeException("JavaScript click failed: " + locator + " | " + e.getMessage());
        }
    }

    public void type(By locator, String value) {
        try {
            WebElement element = waitForElement(locator);
            element.clear();
            element.sendKeys(value);
        } catch (Exception e) {
            throw new RuntimeException("Unable to type: " + locator + " | " + e.getMessage());
        }
    }

    public String getText(By locator) {
        return waitForElement(locator).getText().trim();
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitForElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}