import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;
import java.util.*;
import java.io.FileOutputStream;
import java.io.File;
import org.apache.commons.io.FileUtils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class BooksWagonAutomation {
    private WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://www.bookswagon.com");
    }

    @Test
    public void BookTest() throws Exception {
        WebElement inputSearchBox = driver.findElement(By.id("inputbar"));
        inputSearchBox.sendKeys("Selenium Webdriver");
        WebElement searchButton = driver.findElement(By.xpath("//*[@id='btnTopSearch']"));
        searchButton.click();

        // Get number of results
        WebElement noOfResultsFound = driver.findElement(By.xpath("//div[@class='preferences-show']/b"));
        String Number = noOfResultsFound.getText();
        System.out.println("Results found: " + Number);

        int check = Integer.parseInt(Number.replace(",", "")); 
        if (check < 10) {
            System.out.println("Number is less than 10");
        } else {
            System.out.println("Number is greater than 10");
        }

        // Select sort by ascending price
        WebElement dropDown = driver.findElement(By.id("ddlSort"));
        Select select = new Select(dropDown);
        select.selectByValue("Product_ActualPrice asc");
        
        // Print product names
        List<WebElement> sortElements = driver.findElements(By.xpath("//*[@class='title']/a"));
        List<String> productNames = new ArrayList<>();
        for (WebElement sortElement : sortElements) {
            String name = sortElement.getText();
            productNames.add(name);
            System.out.println(name);
        }

        // Collect product prices
        List<WebElement> sortElementPrices = driver.findElements(By.xpath("//*[@class='sell']"));
        List<Integer> prices = new ArrayList<>();

        for (WebElement sortElementPrice : sortElementPrices) {
            String getPrice = sortElementPrice.getText();          
            String getPrice2 = getPrice.substring(1);      //to remove $ sign        
            int price = Integer.parseInt(getPrice2.replace(",", ""));
            prices.add(price);
            System.out.println(price);
        }

        // Compare with a sorted copy
        List<Integer> sortedPrices = new ArrayList<>(prices);
        Collections.sort(sortedPrices);

        if (prices.equals(sortedPrices)) {
            System.out.println("Prices are in ascending order ");
        } else {
            System.out.println("Prices are NOT in ascending order ");
        }

        // TestNG assertion
        Assert.assertEquals(prices, sortedPrices, "Prices are not in ascending order!");

        // Write to excel
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Books Data");

        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Product Name");
        headerRow.createCell(1).setCellValue("Price");

        for (int i = 0; i < productNames.size(); i++) {
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(productNames.get(i));
            if (i < prices.size()) {
                row.createCell(1).setCellValue(prices.get(i));
            }
        }

        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);

        FileOutputStream fileOut = new FileOutputStream("BooksData.xlsx");
        workbook.write(fileOut);
        fileOut.close();
        workbook.close();

        System.out.println("Excel file 'BooksData.xlsx' written successfully!");


        //Screenshot 
       
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Correct path with "Screenshot" folder on Desktop
        File destFile = new File("C:\\Users\\2457211\\OneDrive - Cognizant\\Desktop\\Scrrenshot\\BooksWagonScreenshot.png");

        FileUtils.copyFile(screenshot, destFile);

        System.out.println("Screenshot saved at: " + destFile.getAbsolutePath());
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
