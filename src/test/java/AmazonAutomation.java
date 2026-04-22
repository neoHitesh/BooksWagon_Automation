import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonAutomation {
public static void main(String args[]) throws InterruptedException {
	
//setup
	WebDriver driver = new ChromeDriver();
	driver.get("https://demo.nopcommerce.com/");
	WebElement search = driver.findElement(By.xpath("//*[@id=\'small-searchterms\']"));
	search.sendKeys("Samsung Galaxy S24 256GB" + Keys.ENTER);
	WebElement obj1 = driver.findElement(By.xpath("//*[@id=\'main\']/div/section/div/div[2]/div[3]/div/div[2]/div/div/div/article/div[2]/h2/a"));
	obj1.click();
	driver.findElement(By.xpath("//*[@id=\'add-to-cart-button-22\']")).click();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	
	driver.findElement(By.xpath("//*[@id=\'small-searchterms\']")).sendKeys("Apple iPhone 16 128GB" +Keys.ENTER);
	driver.findElement(By.xpath("//*[@id=\'main\']/div/section/div/div[2]/div[3]/div/div[2]/div/div/div/article/div[2]/h2/a")).click();
	driver.findElement(By.xpath("//*[@id='add-to-cart-button-21']")).click();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	
	driver.findElement(By.xpath("//*[@id=\'small-searchterms\']")).sendKeys("HTC smartphone" +Keys.ENTER);
	driver.findElement(By.xpath("//*[@id=\'main\']/div/section/div/div[2]/div[3]/div/div[2]/div/div/div/article/div[2]/h2/a")).click();
	driver.findElement(By.xpath("//*[@id=\'add-to-cart-button-18\']")).click();
	driver.findElement(By.xpath("//*[@id='add-to-cart-button-18']")).click();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	driver.findElement(By.xpath("//*[@id=\'topcartlink\']/a/span[1]")).click();
	
	

	driver.findElement(By.id("open-estimate-shipping-popup")).click();

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	WebElement popup = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("estimate-shipping-popup"))
			);

	WebElement countrySelect = popup.findElement(By.id("CountryId"));
	Select country = new Select(countrySelect);
	country.selectByVisibleText("United States of America");
	
	WebElement stateSelect = popup.findElement(By.id("StateProvinceId"));
	Select state = new Select(stateSelect);
	state.selectByVisibleText("Arizona");
	

	driver.findElement(By.xpath("//*[@id=\'ZipPostalCode\']")).sendKeys("85001");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	
	popup.findElement(By.className("button-2 apply-shipping-button")).click();
	
	
	
	
	
	
	
	
	
	
	
	
	


}

}
