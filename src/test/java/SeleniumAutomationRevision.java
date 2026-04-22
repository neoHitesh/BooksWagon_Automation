import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class SeleniumAutomationRevision {
	public static void main(String args[]) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://testautomationpractice.blogspot.com/");
		 WebElement name = driver.findElement(By.xpath("//*[@id=\'name\']"));
		 name.sendKeys("Hitesh Paighan");
		 WebElement email = driver.findElement(By.xpath("//*[@id=\'email\']"));
		 email.sendKeys("Email@gmail.com");
		 WebElement phNo = driver.findElement(By.xpath("//*[@id='phone']"));
		 phNo.sendKeys("8888888888");
		 WebElement Address = driver.findElement(By.xpath("//*[@id='textarea']"));
		 Address.sendKeys("3rd Street KumarSwamy Nagar ");
		 WebElement gender = driver.findElement(By.xpath("//*[@id=\'post-body-1307673142697428135\']/div[3]/div[1]/label"));
		 gender.click();
		 WebElement day = driver.findElement(By.xpath("//*[@id=\'post-body-1307673142697428135\']/div[4]/div[2]"));
		 day.click();
		 WebElement country = driver.findElement(By.id("country"));
		 Select countrySelect = new Select(country);
		 countrySelect.selectByIndex(2);
		 WebElement colors = driver.findElement(By.id("colors"));
		 Select colorSelect = new Select(colors);
		 colorSelect.selectByIndex(4);
		 WebElement animals = driver.findElement(By.id("animals"));
		 Select animalSelect = new Select(animals);
		 animalSelect.selectByIndex(2);
		 System.out.println("Done");
		 Thread.sleep(20000);
		 driver.close();
	}

}
