package pagedetails;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Category {
	private WebDriver driver;
    private WebDriverWait wait;

    // ===== Constructor =====
    public Category(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Elements =====

    // Category menu (hover / click)
    @FindBy(xpath = "//a[normalize-space()='Category']")
    private WebElement categoryMenu;

    // Category dropdown options
    @FindBy(xpath = "//li[@class='dropdown']//li[1]")
    private List<WebElement> categoryOptions;

    // Individual categories
    @FindBy(xpath = "//a[contains(text(),'Dry Fruits')]")
    private WebElement dryFruits;

    @FindBy(xpath = "//li[@class='dropdown-submenu']//a[normalize-space()='Fruits']")
    private WebElement fruits;

    @FindBy(xpath = "//a[contains(text(),'Ice Cream')]")
    private WebElement iceCream;

    @FindBy(xpath = "//a[contains(text(),'Beverages')]")
    private WebElement beverages;

    @FindBy(xpath = "//li[@class='dropdown-submenu']//a[normalize-space()='Spice']")
    private WebElement spice;
    
    
 // ===== Product Cards =====
    @FindBy(xpath = "//div[@id='shop_page_product_card']//div[2]//div[1]//div[2]//img[1]")
    private List<WebElement> productCards;

    // Add button inside product card
    @FindBy(xpath = "//button[@class='add-to-cart btn-sm fw-btn d-none d-md-inline btn-show117']")
    private List<WebElement> addButtons;

    // Cart icon count
    @FindBy(xpath = "//span[@id='cart_qty']")
    private WebElement cartCount;


    // ===== Actions =====

    // Open Category dropdown
    public void openCategoryMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(categoryMenu)).click();
    }

    // Click specific category
    public void clickDryFruits() {
        openCategoryMenu();
        wait.until(ExpectedConditions.elementToBeClickable(dryFruits)).click();
    }

    public void clickFruits() {
        openCategoryMenu();
        wait.until(ExpectedConditions.elementToBeClickable(fruits)).click();
    }

    public void clickIceCream() {
        openCategoryMenu();
        wait.until(ExpectedConditions.elementToBeClickable(iceCream)).click();
    }

    public void clickBeverages() {
        openCategoryMenu();
        wait.until(ExpectedConditions.elementToBeClickable(beverages)).click();
    }

    public void clickSpice() {
        openCategoryMenu();
        wait.until(ExpectedConditions.elementToBeClickable(spice)).click();
    }

    // Get all category names
    public void printAllCategories() {
        openCategoryMenu();
        System.out.println("📂 Available Categories:");
        for (WebElement option : categoryOptions) {
            System.out.println("➡ " + option.getText());
        }
    }
    
    
    
    
   

    // ===== Add First Available Product to Cart =====
    public boolean addFirstProductToCart() {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(addButtons));

            if (addButtons.size() > 0) {
                addButtons.get(0).click();
                System.out.println("🛒 Product added to cart");
                return true;
            } else {
                System.out.println("❌ No Add button found");
                return false;
            }
        } catch (Exception e) {
            System.out.println("❌ Failed to add product to cart: " + e.getMessage());
            return false;
        }
    }

    // ===== Get Cart Count =====
    public String getCartItemCount() {
        try {
            wait.until(ExpectedConditions.visibilityOf(cartCount));
            return cartCount.getText();
        } catch (Exception e) {
            return "0";
        }
    }

}
