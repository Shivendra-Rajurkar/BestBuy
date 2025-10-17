package com.pages;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class SearchPage {
    private WebDriver driver;        // WebDriver instance to interact with the browser
         
    private WebDriverWait wait;      


    public SearchPage(WebDriver driver) {         // Constructor initializes driver and wait
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void searchProductsFromExcel(String filePath) throws IOException {
        File file = new File(filePath);
        FileInputStream fis = new FileInputStream(file);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);   // Read the first sheet


        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            String productName = sheet.getRow(i).getCell(0).getStringCellValue();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("autocomplete-search-bar"))); //// Wait for the search bar to be visible

            WebElement searchBox = driver.findElement(By.id("autocomplete-search-bar"));   // Locate the search bar and search button
            WebElement searchButton = driver.findElement(By.xpath("//*[@id=\"autocomplete-search-button\"]/div[1]"));

            searchBox.clear();
            searchBox.sendKeys(productName);
            searchButton.click();

            System.out.println("Searched for: " + productName);

            // Navigate back to Outlet page after each search
            driver.get("https://www.bestbuy.com/site/electronics/outlet-refurbished-clearance/pcmcat142300050026.c?id=pcmcat142300050026");
        }
 
        workbook.close();    // Close the workbook and input stream
        fis.close();
    }
}