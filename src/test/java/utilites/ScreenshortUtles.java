package utilites;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class ScreenshortUtles {

    public static void takePageScreenshot(WebDriver driver, String fileName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("screenshots/" + fileName);
        dest.getParentFile().mkdirs();
        FileHandler.copy(src, dest);
    }

    public static void takeElementScreenshot(WebElement element, String fileName) throws IOException {
        File src = element.getScreenshotAs(OutputType.FILE);
        File dest = new File("screenshots/" + fileName);
        dest.getParentFile().mkdirs();
        FileHandler.copy(src, dest);
    }
}
