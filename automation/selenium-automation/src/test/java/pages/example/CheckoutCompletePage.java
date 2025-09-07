package pages.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompletePage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    private final By completeHeader = By.cssSelector(".complete-header");
    private final By backToProductsButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getCompleteHeader() {
        WebElement headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader));
        return headerElement.getText();
    }

    public void backToProducts() {
        WebElement backButton = wait.until(ExpectedConditions.elementToBeClickable(backToProductsButton));
        backButton.click();
    }
} 