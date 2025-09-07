package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.*;
import utils.TestData;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class CheckoutTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutCompletePage checkoutCompletePage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutCompletePage = new CheckoutCompletePage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testCompleteCheckoutFlow() {
        // 1. Login
        driver.get("https://www.saucedemo.com/");
        loginPage.login(TestData.Credentials.STANDARD_USER, TestData.Credentials.PASSWORD);
        assertTrue(inventoryPage.isInventoryDisplayed(), TestData.Messages.INVENTORY_DISPLAYED);

        // 2. Add item to cart
        inventoryPage.addItemToCart("Sauce Labs Backpack");
        wait.until(d -> inventoryPage.getCartItemCount() > 0);
        assertEquals(1, inventoryPage.getCartItemCount(), 
            String.format(TestData.Messages.CART_ITEM_COUNT, 1));

        // 3. Go to cart
        inventoryPage.goToCart();
        assertTrue(cartPage.isCartItemDisplayed(), TestData.Messages.CART_ITEM_DISPLAYED);

        // 4. Proceed to checkout
        cartPage.checkout();
        assertTrue(checkoutPage.isCheckoutFormDisplayed(), "Checkout form should be displayed");

        // 5. Fill checkout information
        checkoutPage.fillCheckoutInformation(
            TestData.CheckoutInfo.FIRST_NAME,
            TestData.CheckoutInfo.LAST_NAME,
            TestData.CheckoutInfo.POSTAL_CODE
        );

        // 6. Continue to overview
        checkoutPage.continueToOverview();
        assertTrue(checkoutOverviewPage.isCartItemDisplayed(), "Cart item should be displayed in overview");
        assertNotNull(checkoutOverviewPage.getSubtotal(), "Subtotal should be displayed");

        // 7. Complete checkout
        checkoutOverviewPage.finishCheckout();
        assertEquals(TestData.Messages.CHECKOUT_COMPLETE, checkoutCompletePage.getCompleteHeader(),
            "Checkout should be completed successfully");

        // 8. Return to inventory
        checkoutCompletePage.backToProducts();
        assertTrue(inventoryPage.isInventoryDisplayed(), "Should return to inventory page");
    }
} 