package pagedetails;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ===== Open Login / Register Popup =====
    @FindBy(xpath = "//a[@title='Login']")
    private WebElement loginIcon;

    @FindBy(xpath = "//h4[normalize-space()='Create an Account']")
    private WebElement createAccountLink;

    // Hidden radio → click label
    @FindBy(xpath = "//div[@id='tab2']//label[2]")
    private WebElement customerLoginLabel;

    // ===== Registration Fields =====
    @FindBy(id = "registerFirstName")
    private WebElement firstName;

    @FindBy(id = "registerLastName")
    private WebElement lastName;

    @FindBy(id = "bday")
    private WebElement dob;

    @FindBy(id = "registerEmail")
    private WebElement email;

    @FindBy(id = "phoneNumber")
    private WebElement phone;

    @FindBy(id = "registerPassword")
    private WebElement password;

    @FindBy(id = "registerConfirmPassword")
    private WebElement confirmPassword;

    @FindBy(id = "createAccount")
    private WebElement createAccountButton;

    // ===== Constructor =====
    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
 // ===== Result Messages =====
    @FindBy(xpath = "//p[contains(text(),'success') or contains(text(),'registered')]")
    private WebElement successMsg;

    @FindBy(xpath = "//p[contains(text(),'already') or contains(text(),'error')]")
    private WebElement errorMsg;


    // ===== Actions =====

    public void openRegistrationForm() {
        wait.until(ExpectedConditions.elementToBeClickable(loginIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(createAccountLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(customerLoginLabel)).click();
    }

    public void fillRegistrationForm(String fn, String ln, String dobValue,
                                     String emailValue, String phoneValue, String pwd) {

        wait.until(ExpectedConditions.visibilityOf(firstName)).clear();
        firstName.sendKeys(fn);

        lastName.clear();
        lastName.sendKeys(ln);

        // ✅ Date must be yyyy-MM-dd
        dob.clear();
        dob.sendKeys(dobValue);

        email.clear();
        email.sendKeys(emailValue);

        phone.clear();
        phone.sendKeys(phoneValue);

        password.clear();
        password.sendKeys(pwd);

        confirmPassword.clear();
        confirmPassword.sendKeys(pwd);
    }

    public void submitRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(createAccountButton)).click();
    }
    
    
    public boolean isRegistrationSuccess() {
        try {
            wait.until(ExpectedConditions.visibilityOf(successMsg));
            return successMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRegistrationFailed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMsg));
            return errorMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    // ===== Full Flow =====
    public void registerCustomer(String fn, String ln, String dobValue,
                                 String emailValue, String phoneValue, String pwd) {

        openRegistrationForm();
        fillRegistrationForm(fn, ln, dobValue, emailValue, phoneValue, pwd);
        submitRegistration();
    }
}
