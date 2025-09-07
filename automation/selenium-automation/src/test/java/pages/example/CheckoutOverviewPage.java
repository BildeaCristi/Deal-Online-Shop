package pages.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutOverviewPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    private final By cartItem = By.cssSelector(".cart_item");
    private final By subtotal = By.cssSelector(".summary_subtotal_label");
    private final By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isCartItemDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem)).isDisplayed();
    }

    public String getSubtotal() {
        WebElement subtotalElement = wait.until(ExpectedConditions.visibilityOfElementLocated(subtotal));
        return subtotalElement.getText();
    }

    public void finishCheckout() {
        WebElement finishElement = wait.until(ExpectedConditions.elementToBeClickable(finishButton));
        finishElement.click();
    }
} 