package pages.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    private final By inventoryContainer = By.id("inventory_container");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By sortDropdown = By.className("product_sort_container");
    private final By inventoryItems = By.className("inventory_item");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isInventoryDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void addItemToCart(String itemName) {
        String formattedName = itemName.toLowerCase().replace(" ", "-");
        By addButton = By.id("add-to-cart-" + formattedName);
        WebElement addToCartElement = wait.until(ExpectedConditions.elementToBeClickable(addButton));
        addToCartElement.click();
        
        // Wait for the cart badge to appear
        wait.until(ExpectedConditions.presenceOfElementLocated(cartBadge));
    }

    public void goToCart() {
        WebElement cartElement = wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
        cartElement.click();
        // Wait for URL to change to cart page
        wait.until(ExpectedConditions.urlContains("/cart.html"));
    }

    public int getCartItemCount() {
        try {
            WebElement badgeElement = wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
            return Integer.parseInt(badgeElement.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    public void sortByPriceLowToHigh() {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        dropdown.click();
        By option = By.xpath("//option[text()='Price (low to high)']");
        WebElement lowToHighOption = wait.until(ExpectedConditions.elementToBeClickable(option));
        lowToHighOption.click();
    }

    public double getItemPrice(int itemIndex) {
        By priceLocator = By.cssSelector(".inventory_item:nth-child(" + (itemIndex + 1) + ") .inventory_item_price");
        WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(priceLocator));
        String priceText = priceElement.getText().replace("$", "");
        return Double.parseDouble(priceText);
    }
} 