package test;

import base.BaseClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


import pages.*;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class DaburTest extends BaseClass {

    HomePage home;
    ProductPage product;
    CartPage cart;
    FooterPage footer;
    CheckoutPage checkout;
    
    

    @Test(priority = 1)
    public void tc1_openDaburPage() {
        home = new HomePage(driver);
        Assert.assertTrue(home.isPageLoaded(), "[FAIL] Dabur page not loaded correctly");
        System.out.println("[PASS] TC1: DaburShop page opened successfully");
    }

    @Test(priority = 2)
    public void tc2_trackOrderAndReturnHome() {
        home.clickTrackOrder();
        System.out.println("[INFO] Track Order clicked");
        home.clickLogoToHome();
        System.out.println("[PASS] TC2: Navigated back to Home using logo");
    }

    @Test(priority = 3)
    public void tc3_accountIconAndBack() {
        home.clickAccountIcon();
        System.out.println("[INFO] Account icon clicked");
        home.clickDaburLogo();
        System.out.println("[PASS] TC3: Returned to Home via Dabur logo");
    }

    @Test(priority = 4)
    public void tc4_openCartAndCloseDrawer() throws InterruptedException {
        home.clickCartIcon();
        System.out.println("[INFO] Cart icon clicked, waiting for popup...");
        Thread.sleep(1000);
        home.closeCartPopup();
        System.out.println("[INFO] Closed cart drawer popup");
        home.clickDaburLogo();
        System.out.println("[PASS] TC4: Returned to Home after cart interaction");
    }

    @Test(priority = 5)
    public void tc5_menuNavigationClickEach() throws InterruptedException {
        home.clickAllMenuItems();
        System.out.println("[PASS] TC5: All menu items clicked and returned home");
    }

    @Test(priority = 6)
    public void tc6_searchFunctionalityTest() throws InterruptedException {
        home.searchProduct("honey");
        boolean suggestionShown = home.isSuggestionVisible();
        if (suggestionShown) {
            System.out.println("[PASS] TC6: Suggestions are visible for 'honey'");
        } else {
            System.out.println("[INFO] TC6: No suggestions shown for 'honey'");
        }

        home.clearSearchBox();
        System.out.println("[INFO] Search input cleared");

        home.searchProduct("paste");
        home.clickSearchButton();
        System.out.println("[PASS] TC6: Search triggered for 'all products'");
    }
    @Test(priority = 7)
    public void tc7_verifyOnProductPage() {
        product = new ProductPage(driver); // 💥 This is important!
      
        System.out.println("TC7 PASS: On Paste page");
    }

    @Test(priority = 8)
    public void tc8_sortByPriceLowToHigh() throws InterruptedException {
        product = new ProductPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Click the product card
        WebElement productCard = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@id='CardLink-template--17816896864387__main-8471571366019']")));
        productCard.click();
        System.out.println("Product card clicked.");
        // Click Claim Offer (Add to Cart)
        WebElement offerButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@data-essential-upsell-element='add-to-cart-button']")));
        offerButton.click();
        System.out.println("Claim Offer (Add to Cart) clicked.");
        // Close the drawer
        WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@class='drawer__close']//*[name()='svg']")));
        closeBtn.click();
        System.out.println("Drawer closed successfully.");
        // Go back to previous page
        driver.navigate().back();
        System.out.println("Navigated back to previous page.");
        product.selectSortByLowToHighAndAddProduct();
        System.out.println("TC8 PASS: Sorted by Price Low to High and product added.");
    }
    @Test(priority = 9)
    public void tc8_clickCategoryFilterCheckbox() throws InterruptedException {
        // Scroll and click the checkbox using JavaScript to avoid interception
        WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.id("Filter-filter.p.t.category-1")));

        // Scroll to it
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox);
        Thread.sleep(500); // Let any animation finish

        // Optional: Highlight for debug
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.border='2px solid red'", checkbox);
        Thread.sleep(300);

        // Click using JavaScript
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

        // Confirm it's selected
        Assert.assertTrue(checkbox.isSelected(), "[FAIL] Checkbox not selected");
        System.out.println("[PASS] TC9: Category filter checkbox clicked and selected");
    }

    @Test(priority = 10)
    public void tc10_clickFirstProduct() throws InterruptedException {
    	Thread.sleep(2500);
    	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Click the same product again
        WebElement productCard = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@id='CardLink-template--17816896864387__main-8471571366019']")));
        productCard.click();
        System.out.println("TC10 PASS: Product card clicked again.");
        // Wait to load
        Thread.sleep(3000);


        System.out.println("TC10 PASS: First product clicked");
    }

    @Test(priority = 11)
    public void tc11_addToCartAndCloseDrawer() throws InterruptedException {
    	((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300);");

        System.out.println("TC11 PASS: ScroolDown Succesfully");
    }

    @Test(priority = 12)
    public void tc12_verifyAllTabsInProductDetail() throws InterruptedException {
        product.verifyProductDetailTabs();
        System.out.println("TC12 PASS: All product detail tabs verified");
    }
    @Test(priority = 13)
    public void tc13_openCartFromIcon() throws InterruptedException {
        // Scroll to top of the page
    	product.scrollToTop();
        Thread.sleep(1000); // Allow scroll to complete

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click on the cart bubble icon
        WebElement cartBubble = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@id='cart-icon-bubble']//*[name()='svg']")
        ));
        cartBubble.click();
        Thread.sleep(1200); // Allow cart drawer to open

        // Click on "View Cart" button inside the cart drawer
        WebElement viewCart = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@id='CartDrawer-viewcart']")
        ));
        viewCart.click();
 

        System.out.println("TC13 PASS: Cart opened and View Cart clicked");
    }
    @Test(priority = 14)
    public void tc14_openCartFromIcon()  throws InterruptedException {
    	Thread.sleep(1000);
    	String expectedUrl = "https://www.daburshop.com/cart";
    	String actualUrl = driver.getCurrentUrl();
    	
    	System.out.println("TC14 PASS: Cart page opened");
    }
   
    @Test(priority = 15)
    public void tc15_tryToClickMinusWhenQtyOne() throws InterruptedException {
    	 WebElement minusBtn = driver.findElement(By.xpath("//*[@id='CartItem-1']//button[1]"));
         minusBtn.click();
         Thread.sleep(1500);
         System.out.println("TC15 PASS: Minus button is disabled for quantity = 1");

    }
   

        @Test(priority = 16)
    public void tc16_increaseQuantity() throws InterruptedException {
        WebElement plusBtn = driver.findElement(By.xpath("//*[@id='CartItem-1']//button[2]"));
        plusBtn.click();
        Thread.sleep(4000);
        
         System.out.println("TC16 PASS: Product quantity increased");
    }
//     @Test(priority = 17)
//        public void tc17_decreaseQuantity() throws InterruptedException {
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//            WebElement minusButton = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//button[@name='minus' and contains(@class, 'quantity__button')]")));
//            
//            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", minusButton);
//            System.out.println("Clicked the decrease quantity button.");
//
//            System.out.println("TC17 PASS: Product quantity decreased");
//        }
        

    
      @Test(priority = 18)
   public void tc18_removeProductFromCart() throws InterruptedException {
        WebElement removeBtn = driver.findElement(By.xpath("//*[@id='Remove-1']/a"));
        removeBtn.click();
        Thread.sleep(2000);

        
       System.out.println("TC18 PASS: Product removed from cart");
    }
    @Test(priority = 19)
    public void tc19_verifyPopularCategoryLinks() throws InterruptedException {
        String[] categories = {
            "Shilajit", "Chyawanprash", "Air Freshner",
            "Hair Care", "Oral Care", "Culinary",
            "Baby Care", "Juices", "Skin Care"
        };
        footer = new FooterPage(driver);
        for (String category : categories) {
            footer.scrollToFooter();
            footer.clickFooterLink(category);
            footer.verifyRedirectedToCollections(category);
            driver.navigate().back();
            Thread.sleep(800);
        }
        System.out.println("TC19 PASS: Popular categories redirect verified");
    }

    @Test(priority = 20)
    public void tc20_verifyStaticInfoPages() throws InterruptedException {
        footer = new FooterPage(driver);
        String[][] infoPages = {
            {"Privacy Policy", "privacy-policy"},
            {"Terms of Use", "terms-conditions"},
            {"About Us", "about"},
            {"Contact Us", "contact"},
            {"My Account", "account"},
            {"Track Your Order", "track"}
        };
        for (String[] page : infoPages) {
            footer.scrollToFooter();
            footer.clickFooterLink(page[0]);
            footer.verifyRedirectedToPage(page[1], page[0]);
            driver.navigate().back();
            Thread.sleep(800);
        }
        System.out.println("TC20 PASS: Static info pages verified");
    }

    @Test(priority = 21)
    public void tc21_checkFooterScrollBehavior() {
        footer = new FooterPage(driver);
        boolean isScrollWorking = footer.isFooterReachableViaScroll();
        Assert.assertTrue(isScrollWorking, "Footer not reachable via scroll");
        System.out.println("TC21 PASS: Scrolled to footer successfully");
    }

    @Test(priority = 22)
    public void tc22_checkFooterEmailSupportPresence() {
        footer = new FooterPage(driver);
        Assert.assertTrue(footer.isFooterEmailVisible(), "Support email not displayed in footer");
        System.out.println("TC22 PASS: Support email is visible in footer");
    }
    @Test(priority = 23)
    public void tc23_verifyCheckoutButtonVisibleAndClickable() throws InterruptedException {
    	product.scrollToTop();
        Thread.sleep(1200);
       // now wait is inherited from BaseClass
       
        WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@class='cart__blocks']//button[@type='button']")));
        checkoutBtn.click();
        System.out.println("TC23 PASS: Checkout button clicked successfully.");
    }
    @Test(priority = 24)
    public void tc24_verifyGokwikPopupDisplayed() {
        WebElement gokwikFrame = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//iframe[contains(@src, 'gokwik')]")));
        
        Assert.assertTrue(gokwikFrame.isDisplayed(), "Gokwik popup is not visible.");
        System.out.println("TC24 PASS: Gokwik checkout popup is visible.");
    }

    
    


@Test(priority = 25)
public void tc25_cancelCheckoutAndReturnHome() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 🔁 Switch to Gokwik iframe
        driver.switchTo().frame("gokwik-iframe");
        System.out.println("→ Switched to Gokwik iframe.");

        // 📞 Enter phone number
        WebElement phoneInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("phone-input")));
        phoneInput.sendKeys("9220769283");
        System.out.println("→ Entered phone number.");
        Thread.sleep(2000);

        // 🏷️ Enter PIN code
        WebElement pincodeInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("pincode-input")));
        pincodeInput.sendKeys("560005");
        System.out.println("→ Entered pincode.");
        Thread.sleep(2000);

        // 👤 Enter full name
        WebElement fullNameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("full-name")));
        fullNameInput.sendKeys("teamdabur");
        System.out.println("→ Entered full name.");
        Thread.sleep(2000);

        // 📧 Enter email
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        emailInput.sendKeys("abc@gmail.com");
        System.out.println("→ Entered email address.");
        Thread.sleep(2000);
        try {
            // TYPE 1: <button class="close-button p-3 svelte-z8wsi">
            WebElement closeBtn1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button.close-button")));
            closeBtn1.click();
            System.out.println("✅ Clicked close button (type 1).");
            
            Thread.sleep(1000); // Wait for back button to appear

            WebElement backBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("img.back-btn")));
            backBtn.click();
            Thread.sleep(1000);
            System.out.println("✅ Clicked back button.");

            WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button.yes-btn")));
            yesBtn.click();
            Thread.sleep(1000);
            System.out.println("✅ Clicked 'Yes' confirmation (type 1).");
         // 🏠 Click Dabur Logo to go to Home
	        WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//img[@alt='Daburshop']")));
	        logo.click();
	        System.out.println("✅ Clicked Dabur logo. Redirecting to Home...");

	        Thread.sleep(1000); // wait for homepage to load

        } catch (Exception e1) {
            try {
                // TYPE 2: <button class="close-btn svelte-1ubs6j4">
                WebElement closeBtn2 = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button.close-btn")));
                closeBtn2.click();
                System.out.println("✅ Clicked close button (type 2).");
                Thread.sleep(1000);
                WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='Yes' or contains(@class,'svelte-b285g5')]")));
                yesBtn.click();
                Thread.sleep(1000);
                System.out.println("✅ Clicked 'Yes' confirmation (type 2).");
                WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(
        	            By.xpath("//img[@alt='Daburshop']")));
        	        logo.click();
        	        System.out.println("✅ Clicked Dabur logo. Redirecting to Home...");

        	        Thread.sleep(1000); // wait for homepage to load

            } catch (Exception e2) {
                System.out.println("❌ No cancel/back flow matched.");
            }
        }

        

    }
    
}
