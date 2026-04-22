import java.io.File;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.apache.commons.io.FileUtils;

public class ScreenShot {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");

        // Step 1: Cast driver to TakesScreenshot
        TakesScreenshot ts = (TakesScreenshot) driver;

        // Step 2: Capture screenshot
        File source = ts.getScreenshotAs(OutputType.FILE);

        // Step 3: Save screenshot
        FileUtils.copyFile(source, new File("./screenshots/example.png"));

        driver.quit();
    }
}
