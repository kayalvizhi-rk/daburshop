
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // TC23
    public void clickCheckoutButton() {
        WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@class='cart__blocks']//button[@type='button']")));
        checkoutBtn.click();
        System.out.println("→ Clicked Checkout button.");
    }

    // TC25
    public void switchToIframe() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("gokwik-iframe"));
        System.out.println("→ Switched to Gokwik iframe.");
    }

    // TC26
    public void fillMandatoryFields(String phone, String pin, String name, String email) throws InterruptedException {
        WebElement phoneInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("phone-input")));
        phoneInput.sendKeys(phone);
        System.out.println("→ Phone number entered.");

        WebElement pincodeInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("pincode-input")));
        pincodeInput.sendKeys(pin);
        System.out.println("→ Pincode entered.");

        WebElement fullNameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("full-name")));
        fullNameInput.sendKeys(name);
        System.out.println("→ Full name entered.");

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        emailInput.sendKeys(email);
        System.out.println("→ Email entered.");

        Thread.sleep(2000);
    }

    // TC27
    public void cancelAndReturnToHome() throws InterruptedException {
        try {
            WebElement closeBtn1 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.close-button")));
            closeBtn1.click();
            Thread.sleep(1000);

            WebElement backBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("img.back-btn")));
            backBtn.click();
            Thread.sleep(1000);

            WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.yes-btn")));
            yesBtn.click();
            Thread.sleep(1000);

            WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Daburshop']")));
            logo.click();
            System.out.println("→ Checkout cancelled (type 1) and returned to home.");
        } catch (Exception e1) {
            try {
                WebElement closeBtn2 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.close-btn")));
                closeBtn2.click();
                Thread.sleep(1000);

                WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='Yes' or contains(@class,'svelte-b285g5')]")));
                yesBtn.click();
                Thread.sleep(1000);

                WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Daburshop']")));
                logo.click();
                System.out.println("→ Checkout cancelled (type 2) and returned to home.");
            } catch (Exception e2) {
                System.out.println("❌ Failed to cancel checkout.");
            }
        }
    }
}