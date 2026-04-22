import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AutomationTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    @Test
    public void addPhonesAndCheckout() throws InterruptedException, EncryptedDocumentException, IOException {

        driver.get("https://demo.nopcommerce.com/");

        
        driver.findElement(By.id("small-searchterms")).sendKeys("Samsung Galaxy S24 256GB" + Keys.ENTER);
        driver.findElement(By.xpath("//*[@id='main']/div/section/div/div[2]/div[3]/div/div[2]/div/div/div/article/div[2]/h2/a")).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button-22"))).click();

        
        WebElement search = driver.findElement(By.id("small-searchterms"));
        search.clear();
        search.sendKeys("Apple iPhone 16 128GB" + Keys.ENTER);
        driver.findElement(By.xpath("//*[@id='main']/div/section/div/div[2]/div[3]/div/div[2]/div/div/div/article/div[2]/h2/a")).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button-21"))).click();

        
        search = driver.findElement(By.id("small-searchterms"));
        search.clear();
        search.sendKeys("HTC smartphone" + Keys.ENTER);
        driver.findElement(By.xpath("//*[@id='main']/div/section/div/div[2]/div[3]/div/div[2]/div/div/div/article/div[2]/h2/a")).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button-18"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button-18"))).click();

        
        driver.findElement(By.xpath("//*[@id='topcartlink']/a/span[1]")).click();

        
        driver.findElement(By.id("open-estimate-shipping-popup")).click();

       

        WebElement popup = driver.findElement(By.id("estimate-shipping-popup"));

       
        WebElement countrySelect = popup.findElement(By.id("CountryId"));
        Select country = new Select(countrySelect);
        country.selectByVisibleText("United States of America");

      
        WebElement stateSelect = popup.findElement(By.id("StateProvinceId"));
        Select state = new Select(stateSelect);
        state.selectByVisibleText("Arizona");

       
        popup.findElement(By.id("ZipPostalCode")).sendKeys("85001");

       
        WebElement closeBtn = driver.findElement(By.cssSelector(".mfp-close"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        closeBtn.click();
        
        driver.findElement(By.xpath("//*[@id='termsofservice']")).click();
        driver.findElement(By.xpath("//*[@id='checkout']")).click();
        driver.findElement(By.xpath("//*[@id='main']/div/section/div/div[2]/div[1]/div[1]/div[2]/button[1]")).click();
        driver.findElement(By.xpath("//*[@id='BillingNewAddress_FirstName']")).sendKeys("Hitesh");
        driver.findElement(By.xpath("//*[@id='BillingNewAddress_LastName']")).sendKeys("Paighan");
        driver.findElement(By.xpath("//*[@id='BillingNewAddress_Email']")).sendKeys("email@gmail.com");
        driver.findElement(By.xpath("//*[@id='BillingNewAddress_City']")).sendKeys("Arizona");
        driver.findElement(By.xpath("//*[@id='BillingNewAddress_Address1']")).sendKeys("BludHaven ST");
        driver.findElement(By.xpath("//*[@id='BillingNewAddress_ZipPostalCode']")).sendKeys("431001");
        driver.findElement(By.xpath("//*[@id='BillingNewAddress_PhoneNumber']")).sendKeys("9999999999");
        
        WebElement state1 = driver.findElement(By.xpath("//*[@id='BillingNewAddress_CountryId']"));
        Select state11 = new Select(state1);
        state11.selectByIndex(4);
        
        driver.findElement(By.xpath("//*[@id='billing-buttons-container']/button[2]")).click();
        driver.findElement(By.xpath("//*[@id='shipping-method-buttons-container']/button")).click();
        driver.findElement(By.xpath("//*[@id='payment-method-buttons-container']/button")).click();
        driver.findElement(By.xpath("//*[@id='payment-info-buttons-container']/button")).click();
        driver.findElement(By.xpath("//*[@id='confirm-order-buttons-container']/button")).click();
       
        System.out.println("Apply clicked");
        
           
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
