






package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class FooterPage {
    WebDriver driver;
    WebDriverWait wait;

    public FooterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void scrollToFooter() {
        WebElement footer = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("footer")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'end'});", footer);
    }

    public boolean isFooterVisible() {
        WebElement footer = driver.findElement(By.tagName("footer"));
        return footer.isDisplayed();
    }

    public boolean isPopularCategoriesTitleVisible() {
        WebElement title = driver.findElement(By.xpath("//footer//*[contains(text(),'Popular Categories')]"));
        return title.isDisplayed();
    }

    public boolean isFooterEmailVisible() {
        WebElement email = driver.findElement(By.xpath("//footer//*[contains(text(),'cares@daburshop.com')]"));
        return email.isDisplayed();
    }

    public boolean isSocialIconsVisible() {
        WebElement insta = driver.findElement(By.xpath("//footer//a[contains(@href,'instagram')]"));
        WebElement facebook = driver.findElement(By.xpath("//footer//a[contains(@href,'facebook')]"));
        return insta.isDisplayed() && facebook.isDisplayed();
    }

    public boolean isFooterReachableViaScroll() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        WebElement footer = driver.findElement(By.tagName("footer"));
        return footer.isDisplayed();
    }

    public void clickFooterLink(String linkText) throws InterruptedException {
        By locator = By.xpath("//footer//a[normalize-space(text())='" + linkText + "']");
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.border='2px solid red'", link);
        Thread.sleep(800);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
    }

    public void verifyRedirectedToCollections(String category) {
        wait.until(ExpectedConditions.urlContains("collections"));
        String url = driver.getCurrentUrl();
        System.out.println("Clicked: " + category + " | URL: " + url);
        if (!url.contains("collections")) {
            throw new AssertionError("Redirect failed for: " + category);
        }
    }

    public void verifyRedirectedToPage(String expectedPartialUrl, String pageName) {
        wait.until(ExpectedConditions.urlContains(expectedPartialUrl));
        String url = driver.getCurrentUrl();
        System.out.println("Clicked: " + pageName + " | URL: " + url);
        if (!url.contains(expectedPartialUrl)) {
            throw new AssertionError("Redirect failed for: " + pageName);
        }
    }
}