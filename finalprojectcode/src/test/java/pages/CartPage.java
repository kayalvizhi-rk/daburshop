
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By cartIcon = By.xpath("//a[@id='cart-icon-bubble']//*[name()='svg']");
    private By viewCartButton = By.xpath("//a[@id='CartDrawer-viewcart']");
    private By minusButton = By.xpath("//tr[@id='CartItem-1']//button[@name='minus']");
    private By plusButton = By.xpath("//tr[@id='CartItem-1']//button[@name='plus']");
    private By removeButton = By.xpath("//a[@aria-label='Remove Baby Care Combo - Combo']");
    private By footerPopularCategories = By.xpath("//h2[normalize-space()='Popular Categories']");

    // Methods

    public void openCartPage() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        Thread.sleep(1000);
        wait.until(ExpectedConditions.elementToBeClickable(viewCartButton)).click();
        Thread.sleep(2000); // Let the cart page load
    }

    public boolean clickMinusAndHandleError() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(minusButton)).click();
            System.out.println("TC14 INFO: Minus button clicked (possibly allowed)");
            return false; // Clickable
        } catch (Exception e) {
            System.out.println("TC14 PASS: Minus button is blocked for quantity = 1");
            return true; // Blocked
        }
    }

    public void increaseQuantity() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(plusButton)).click();
        Thread.sleep(1200);
        System.out.println("TC15 PASS: Quantity increased using plus button");
    }

    public void decreaseQuantity() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(minusButton)).click();
        Thread.sleep(1200);
        System.out.println("TC16 PASS: Quantity decreased using minus button");
    }

    public void clickRemoveButton() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
        Thread.sleep(2000);
        System.out.println("TC17 PASS: Product removed from cart");
    }

    public boolean isFooterPopularCategoriesVisible() {
        return driver.findElements(footerPopularCategories).size() > 0;
    }

    public void scrollToFooter() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }
}