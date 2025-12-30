package testdetails;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import environmentDetails.DemoYo;
import pagedetails.CartPage;
import pagedetails.Category;
import pagedetails.Homepage;
import pagedetails.LoginPage;
import pagedetails.RegistrationPage;
import utilites.ExcelUtles;
import utilites.ScreenshortUtles;

public class YoFruitsFullTest extends DemoYo {

    private RegistrationPage registrationPage;
    private LoginPage loginPage;
    private Homepage homePage;

    @BeforeClass
    public void initPages() {
        registrationPage = new RegistrationPage(driver);
        loginPage = new LoginPage(driver);
        homePage = new Homepage(driver);
    }// ================= REGISTRATION TEST =================
    @Test(priority = 1)
    public void customerRegistrationTest() {

        System.out.println("🚀 Starting Customer Registration Test");

        driver.get("https://yofruits.com/");
        System.out.println("🌐 Website opened");

        String email = "annu" + "@gmail.com";

        registrationPage.registerCustomer(
                "Annu",
                "S",
                "2026-12-28",
                email,
                "8113018213",
                "sari@13"
        );

        System.out.println("📝 Registration form submitted");
        System.out.println("📧 Email used: " + email);

        // ✅ PASS / FAIL OUTPUT
        if (registrationPage.isRegistrationSuccess()) {
            System.out.println("✅ TEST PASS – Registration successful");
        } 
        else if (registrationPage.isRegistrationFailed()) {
            System.out.println("❌ TEST FAIL – Registration error / already exists");
        } 
        else {
            System.out.println("⚠ TEST INCONCLUSIVE – No confirmation message found");
        }

        System.out.println("🏁 Registration Test Completed");
    }
    
    
    

    // ================= LOGIN TEST =================
    @Test(priority = 2)
    public void verifyLogin() throws InterruptedException {
        String xl = "C:\\Users\\Admin\\Downloads\\data3.xlsx";
        String sheet = "Sheet1";
        int rowCount = ExcelUtles.getRowCount(xl, sheet);

        for (int i = 1; i <= rowCount; i++) {
            String username = ExcelUtles.getCellValue(xl, sheet, i, 0);
            String password = ExcelUtles.getCellValue(xl, sheet, i, 1);

            System.out.println("Testing with: " + username + " / " + password);

            loginPage.openLoginPage();
            loginPage.selectCustomerLogin();
            loginPage.clearFields();
            loginPage.enterCredentials(username, password);
            loginPage.clickLogin();

            Thread.sleep(3000); // replace with explicit wait

            if (loginPage.isLoginSuccess()) {
                System.out.println("❌ LOGIN FAIL"); 
                loginPage.logout();
            } else {
                System.out.println("✅ LOGIN PASS");
            }

            driver.navigate().refresh();
        }
    }
    
    
    
    // ================= BROKEN LINKS =================
    @Test(priority = 3)
    public void brokenLinksValidation() {
        driver.get("https://yofruits.com/");

        List<String> urls = new ArrayList<>();
        for (WebElement link : homePage.getAllLinks()) {
            String href = link.getAttribute("href");
            if (href == null || href.trim().isEmpty()) continue;
            urls.add(href);
        }

        System.out.println("🔗 Total Links to Check = " + urls.size());

        for (String url : urls) {
            homePage.verifyLink(url);
        }
        
        
        
    }
    
    
 // ================= CATEGORY =================
    
    @Test(priority = 4)
    public void verifyCategoryAndAddToCartTest() {

        // Step 1: Open Home Page
        driver.get("https://yofruits.com/");
        System.out.println("🌐 Opened YoFruits Home Page");

        // Step 2: Verify Category Dropdown
        Category home = new Category(driver);
        home.printAllCategories();
        System.out.println("✅ Category dropdown verified");

        // Step 3: Click Fruits category
        home.clickFruits();
        System.out.println("✅ Navigated to Fruits category");

        // Step 4: Add product to cart
        Category categoryPage = new Category(driver);
        boolean result = categoryPage.addFirstProductToCart();

        // Step 5: Validation & Output
        if (result) {
            String count = categoryPage.getCartItemCount();
            System.out.println("✅ TEST PASSED: Item added to cart");
            System.out.println("🛒 Cart Count: " + count);
        } else {
            System.out.println("❌ TEST FAILED: Item not added to cart");
        }
    }

    
 // ================= CARTPAGE =================
    
    
   
    @Test(priority = 5)
    public void testCartActions() {

        CartPage cart = new CartPage(driver);

        // Open cart
        cart.openCart();

        // Check if any item is in the cart
        if (cart.isItemInCart()) {

            // Go to cart page
            cart.proceedToCartPage();

            // Verify cart page loaded
            if (cart.isCartPageOpened()) {

                // Proceed to checkout (safe)
                cart.proceedToCheckout();

                // Continue shopping (safe)
                cart.continueShopping();

                // Open cart again
                cart.openCart();

                // Remove one item safely
                cart.removeOneItem();

            } else {
                System.out.println("❌ Cart page not loaded");
            }

        } else {
            System.out.println("❌ Cart is empty, skipping actions");
        }
    }

   

    // ================= PAGE SCREENSHOT =================
    @Test(priority = 6)
    public void pageScreenshotTest() throws IOException {
        ScreenshortUtles.takePageScreenshot(driver, "YoFruits_Page.png");
        System.out.println("✅ Page screenshot captured");
    }

    // ================= ELEMENT SCREENSHOT =================
    @Test(priority = 7)
    public void elementScreenshotTest() throws IOException {
        ScreenshortUtles.takeElementScreenshot(
                homePage.getLogoElement(),
                "YoFruits_Logo.png"
        );
        System.out.println("✅ Element screenshot captured");
    }

   
    
}
