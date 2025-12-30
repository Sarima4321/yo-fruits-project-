package pagedetails;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

    private WebDriver driver;

    // Logo element for screenshot
    @FindBy(xpath = "//div[@class='logo']//a")
    private WebElement logoElement;

    // All links on the page
    @FindBy(tagName = "a")
    private List<WebElement> allLinks;
    
    
    public String PageTitle() {
        return driver.getTitle();
    }

    public Homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public WebElement getLogoElement() {
        return logoElement;
    }

    public List<WebElement> getAllLinks() {
        return allLinks;
    }

    public void verifyLink(String linkUrl) {
        try {
            URL url = new URL(linkUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setConnectTimeout(3000);
            con.connect();

            int code = con.getResponseCode();
            if (code >= 400) {
                System.out.println("❌ Broken Link: " + linkUrl + " --> " + code);
            } else {
                System.out.println("✅ Valid Link: " + linkUrl + " --> " + code);
            }

        } catch (Exception e) {
            System.out.println("⚠ Exception for URL: " + linkUrl);
        }
    }
}
