

package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Common
    By daburLogo = By.xpath("//img[@alt='Daburshop']");
    
    // TC1
    public boolean isPageLoaded() {
        String url = driver.getCurrentUrl();
        System.out.println("Current URL: " + url);
        return url.contains("daburshop.com");
    }

    // TC2
    By trackOrderIcon = By.xpath("//p[@class='track-icon']");
    By bootstrapLogo = By.xpath("//img[@alt='Bootstrap']");
    public void clickTrackOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(trackOrderIcon)).click();
    }
    public void clickLogoToHome() {
        wait.until(ExpectedConditions.elementToBeClickable(bootstrapLogo)).click();
    }

    // TC3
    By accountIcon = By.xpath("//div[@class='in-icon-main']//account-icon//*[name()='svg']");
    public void clickAccountIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(accountIcon)).click();
    }
    public void clickDaburLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(daburLogo)).click();
    }

    // TC4
    By cartIcon = By.xpath("//a[@id='cart-icon-bubble']//*[name()='svg']");
    By cartCloseBtn = By.xpath("//button[@class='drawer__close']//*[name()='svg']");
    public void clickCartIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }
    public void closeCartPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(cartCloseBtn)).click();
    }

    // TC5 - Menu Icon Locators
    private final Map<By, String> menuItems = new LinkedHashMap<By,String>() {{
        put(By.xpath("//img[@alt='Sale']"), "SALE section");
        put(By.xpath("//img[@alt='Combo Bundle']"), "COMBO BUNDLE section");
        put(By.xpath("//img[@alt='Ayurvedic Wellness']"), "AYURVEDIC WELLNESS section");
        put(By.xpath("//div[@id='shopify-section-template--17816896667779__mega_menu_ekXVWP']//div[4]//div[1]"), "Health Food & Drinks");
        put(By.xpath("//div[@id='shopify-section-template--17816896667779__mega_menu_ekXVWP']//div[5]//div[1]"), "Personal Care");
        put(By.xpath("//a[@class='menu-card-content']//img[@alt='Home Care']"), "Home Care");
        put(By.xpath("//div[@id='shopify-section-template--17816896667779__mega_menu_ekXVWP']//div[7]//div[1]"), "Culinary & Beverages");
        put(By.xpath("//a[@class='menu-card-content']//img[@alt='Baby Care']"), "BABY CARE");
        put(By.xpath("//div[@id='shopify-section-template--17816896667779__mega_menu_ekXVWP']//div[9]//div[1]"), "All Products");
    }};


    public void clickAllMenuItems() throws InterruptedException {
        for (Map.Entry<By, String> item : menuItems.entrySet()) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(item.getKey())).click();
                System.out.println("[INFO] Menu item clicked: " + item.getValue());
                Thread.sleep(1000);
                clickDaburLogo();
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("[WARN] Menu item not clickable: " + item.getValue());
            }
        }
    }


    // TC6
    By searchBox = By.xpath("//input[@class='_input_z49kb_35 rps-csb-input']");
    By searchButton = By.xpath("//button[@title='Search']//*[name()='svg']");
    By suggestionBox = By.xpath("//ul[contains(@class,'rps-csb-dropdown')]//li");

    public void searchProduct(String query) throws InterruptedException {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        input.click();
        input.sendKeys(query);
        Thread.sleep(2000);
    }

    public boolean isSuggestionVisible() {
        try {
            return driver.findElements(suggestionBox).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void clearSearchBox() {
        driver.findElement(searchBox).clear();
    }

    public void clickSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
}
