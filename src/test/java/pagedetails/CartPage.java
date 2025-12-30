package pagedetails;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Increased wait
        PageFactory.initElements(driver, this);
    }

    // ================= LOCATORS =================
    @FindBy(xpath = "//button[@title='Cart']")
    private WebElement cartIcon;

    @FindBy(xpath = "//button[normalize-space()='Proceed to Cart']")
    private WebElement proceedToCart;

    @FindBy(xpath = "//button[contains(text(),'Checkout') or contains(text(),'Proceed to Checkout')]")
    private WebElement checkoutBtn;

    @FindBy(xpath = "//a[contains(text(),'Continue')]")
    private WebElement continueShopping;

    @FindBy(id = "cart_qty")
    private WebElement cartQty;

    @FindBy(xpath = "//button[contains(text(),'Remove')]")
    private List<WebElement> removeButtons;

    // ================= ACTION METHODS =================

    public void openCart() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
            System.out.println("🛒 Cart opened");
        } catch (Exception e) {
            System.out.println("⚠ Failed to open cart: " + e.getMessage());
        }
    }

    public void proceedToCartPage() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(proceedToCart)).click();
            System.out.println("➡ Proceeded to Cart page");
        } catch (Exception e) {
            System.out.println("⚠ Proceed to Cart not available: " + e.getMessage());
        }
    }

    public boolean isItemInCart() {
        try {
            String qty = wait.until(ExpectedConditions.visibilityOf(cartQty)).getText().trim();
            return !qty.equals("0") && !qty.isEmpty();
        } catch (Exception e) {
            System.out.println("⚠ Cannot determine cart quantity: " + e.getMessage());
            return false;
        }
    }

    public boolean isCartPageOpened() {
        try {
            return wait.until(ExpectedConditions.urlContains("/cart"));
        } catch (Exception e) {
            return false;
        }
    }

    public void proceedToCheckout() {
        try {
            wait.until(ExpectedConditions.visibilityOf(checkoutBtn));
            wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkoutBtn);
            checkoutBtn.click();
            System.out.println("✅ Proceeded to Checkout");
        } catch (Exception e) {
            System.out.println("⚠ Checkout button not available: " + e.getMessage());
        }
    }

    public void continueShopping() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueShopping)).click();
            System.out.println("🛒 Continue Shopping clicked");
        } catch (Exception e) {
            System.out.println("⚠ Continue Shopping not available: " + e.getMessage());
        }
    }

    public void removeOneItem() {
        try {
            if (!removeButtons.isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(removeButtons.get(0))).click();
                System.out.println("🗑 One item removed from cart");
            } else {
                System.out.println("⚠ No item to remove");
            }
        } catch (Exception e) {
            System.out.println("⚠ Failed to remove item: " + e.getMessage());
        }
    }
}
