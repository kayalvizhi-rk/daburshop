
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class ProductPage {

	private WebDriver driver;
	private WebDriverWait wait;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
	}

	// Locators
	private By sortDropdown = By.xpath("//*[@id='SortBy']");
	private By sortLowToHighOption = By.xpath("//*[@id='SortBy']/option[2]");
	private By babyCareCategory = By.xpath("//label[@for='Filter-filter.p.t.category-1']//*[name()='svg']");
	private By firstProduct = By.xpath("//a[@id='CardLink-template--17816896864387__main-8597972254851']");
	private By addToCartButton = By.xpath("//span[normalize-space()='Add to cart']");
	private By closeDrawerButton = By.xpath("//button[@class='drawer__close']//*[name()='svg']");
	private By cartIcon = By.xpath("//a[@id='cart-icon-bubble']//*[name()='svg']");
	// private By viewCartButton = By.xpath("//a[@id='CartDrawer-viewcart']");
	private By cartCancelBtn = By
			.xpath("//button[@aria-label='Close']//*[name()='svg']//*[name()='path' and contains(@d,'M.865 15.9')]");
	private By addButtonAfterSort = By
			.xpath("//div[@id='variant-form-8489465905283']//button[@type='submit'][normalize-space()='ADD']");
	private By cartDrawerCloseBtn = By.xpath("//button[@aria-label='Close']//*[name()='svg']");

	// Detail Tabs
	private By tabProductDetails = By
			.xpath("//*[@id='shopify-section-template--17816896831619__detail_tab_xm3k6A']/div[1]/ul/li[1]/h6");
	private By viewMoreButton = By
			.xpath("//*[@id='content--tab_kaArmM--template--17816896831619__detail_tab_xm3k6A']/div/div[1]/div[2]");

	private By tabImportantInfo = By
			.xpath("//*[@id='shopify-section-template--17816896831619__detail_tab_xm3k6A']/div[1]/ul/li[2]/h6");
	private By tabRatings = By
			.xpath("//*[@id='shopify-section-template--17816896831619__detail_tab_xm3k6A']/div[1]/ul/li[3]/h6");
	private By tabFAQ = By
			.xpath("//*[@id='shopify-section-template--17816896831619__detail_tab_xm3k6A']/div[1]/ul/li[4]/h6");
	private By faqQuestion1 = By
			.xpath("//*[@id='content--tab_jV4NV6--template--17816896831619__detail_tab_xm3k6A']/div/div[1]/h3");
	private By faqQuestion2 = By
			.xpath("//*[@id='content--tab_jV4NV6--template--17816896831619__detail_tab_xm3k6A']/div/div[2]/h3");
	private By tabAdditionalInfo = By
			.xpath("//*[@id='shopify-section-template--17816896831619__detail_tab_xm3k6A']/div[1]/ul/li[5]/h6");

	// Methods

	

	public void selectSortByLowToHigh() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(sortDropdown)).click();
		Thread.sleep(300);
		wait.until(ExpectedConditions.elementToBeClickable(sortLowToHighOption)).click();
		Thread.sleep(1500);
	}

	public void applyBabyCareFilter() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(babyCareCategory)).click();
		Thread.sleep(1800); // Wait for filtering to complete
	}

	public void clickFirstProduct() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
		Thread.sleep(2000); // Wait for product page load
	}

	public void addToCartAndCloseDrawer() throws InterruptedException {
		// 1. Wait and click "Add to cart"
		WebElement addToCart = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Add to cart']")));
		addToCart.click();
		System.out.println(":heavy_check_mark: 'Add to cart' button clicked");
		// Optional: wait for drawer to open
		Thread.sleep(2000);
		// 2. Wait and click drawer close button (X icon)
		WebElement closeDrawer = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='drawer__close']//*[name()='svg']")));
		closeDrawer.click();
		System.out.println(":heavy_check_mark: Drawer closed successfully");

	}

	public void verifyProductDetailTabs() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(tabProductDetails)).click();
		Thread.sleep(800);
		wait.until(ExpectedConditions.elementToBeClickable(viewMoreButton)).click();
		Thread.sleep(900);

		wait.until(ExpectedConditions.elementToBeClickable(tabImportantInfo)).click();
		Thread.sleep(800);

		wait.until(ExpectedConditions.elementToBeClickable(tabRatings)).click();
		Thread.sleep(800);

		wait.until(ExpectedConditions.elementToBeClickable(tabFAQ)).click();
		Thread.sleep(1200);
		scrollBy(70);
		wait.until(ExpectedConditions.elementToBeClickable(faqQuestion1)).click();
		Thread.sleep(600);
		wait.until(ExpectedConditions.elementToBeClickable(faqQuestion2)).click();
		Thread.sleep(600);

		wait.until(ExpectedConditions.elementToBeClickable(tabAdditionalInfo)).click();
		Thread.sleep(800);
	}

	public void openCartDrawer() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
		Thread.sleep(1000);
	}

	public void scrollBy(int pixels) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0," + pixels + ")");
	}

	public void selectSortByLowToHighAndAddProduct() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


		// Click the dropdown
		WebElement sortDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("SortBy")));
		sortDropdown.click();
		Thread.sleep(2000);

		// Click the "Price, low to high" option
		WebElement lowToHighOption = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//select[@id='SortBy']/option[@value='price-ascending']")));
		lowToHighOption.click();

		System.out.println("✅ Price Low to High selected");
		Thread.sleep(2000);

//		// Step 1: Click the product link
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement productLink = wait.until(ExpectedConditions
//				.elementToBeClickable(By.xpath("//a[@id='CardLink-template--17816896864387__main-8489465905283']")));
//		productLink.click();
//		System.out.println("→ Clicked product to go to detail page");
//		// Step 2: Wait f;or Add button and click
//		WebElement addButton = wait.until(ExpectedConditions
//				.elementToBeClickable(By.xpath("//button[@id='ProductSubmitButton-template--17816896831619__main']")));
//		addButton.click();
//		System.out.println("→ Clicked ADD on product detail page");
//		// Step 3: Wait for 3 seconds for cart drawer to open
//		Thread.sleep(3000);
//		// Step 4: Close the drawer using the close button
//		WebElement closeDrawerBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
//				"//button[@class='drawer__close']//*[name()='svg']//*[name()='path' and contains(@d,'M.865 15.9')]")));
//		closeDrawerBtn.click();
//		System.out.println("→ Closed cart drawer");
//		// Step 5: Navigate back to previous page
//		driver.navigate().back();
//		System.out.println("→ Navigated back to product listing page");
//		
//		// Click Sort By dropdown
//		WebElement sortDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='SortBy']")));
//		sortDropdown.click();
//		Thread.sleep(300); // minor wait before selecting option
//
//		// Select Price: Low to High option
//		WebElement lowToHigh = wait
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='SortBy']/option[2]")));
//		lowToHigh.click();
//		System.out.println("→ Selected: Price Low to High");
//		Thread.sleep(3000); // wait for products to load

	}

	public void scrollToTop() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, 0);");
	}

	private By viewCartButton = By.xpath("//a[@id='CartDrawer-viewcart']");

	public void openCartPage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement cartBtn = wait.until(ExpectedConditions.elementToBeClickable(viewCartButton));
		cartBtn.click();
		System.out.println("→ Clicked 'View Cart' button from cart drawer.");
	}
}