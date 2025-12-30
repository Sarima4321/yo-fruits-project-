package pagedetails;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Login icon to open login form
    @FindBy(xpath = "//a[@title='Login']")
    private WebElement loginIcon;

    // Customer login tab
    @FindBy(xpath = "//div[@id='tab1']//label[2]")
    private WebElement customerLogin;

    // Error message for invalid login
    @FindBy(xpath = "//p[contains(text(),'Invalid') or contains(text(),'incorrect')]")
    private WebElement loginError;

    // Success indicator: Logout / My Account
    @FindBy(xpath = "//a[contains(text(),'Logout') or contains(text(),'My Account')]")
    private WebElement logoutOrAccount;

    @FindBy(id = "loginEmail")
    private WebElement emailField;

    @FindBy(id = "loginPassword")
    private WebElement passwordField;

    @FindBy(id = "loginAccount")
    private WebElement loginButton;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // increased timeout for stability
    }

    // Open login page
    public void openLoginPage() {
        wait.until(ExpectedConditions.elementToBeClickable(loginIcon)).click();
    }

    // Select customer login tab
    public void selectCustomerLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(customerLogin)).click();
    }

    // Clear input fields
    public void clearFields() {
        emailField.clear();
        passwordField.clear();
    }

    // Enter email and password
    public void enterCredentials(String email, String password) {
        emailField.sendKeys(email);
        passwordField.sendKeys(password);
    }

    // Click login button
    public void clickLogin() {
        loginButton.click();
    }

    // Check if login failed
    public boolean isLoginFailed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(loginError));
            return loginError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Check if login succeeded
    public boolean isLoginSuccess() { 
        try {
            wait.until(ExpectedConditions.visibilityOf(logoutOrAccount));
            return logoutOrAccount.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Logout
    public void logout() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(logoutOrAccount)).click();
        } catch (Exception e) {
            // ignore if logout not available
        }
    }
}
