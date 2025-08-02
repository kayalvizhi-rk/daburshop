// Project: DaburShop Short Automation Suite
// Structure: BaseClass + DaburShopPage + DaburShopTest

// ------------------------
// BaseClass.java
// ------------------------
package base;

import java.time.Duration;
import pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
       // driver.get("https://www.daburshop.com");
        driver.get("https://www.daburshop.com/search?q=all+products"); 
        System.out.println("[INFO] Dabur Shop website launched");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("[INFO] Browser closed");
        }
    }
}
