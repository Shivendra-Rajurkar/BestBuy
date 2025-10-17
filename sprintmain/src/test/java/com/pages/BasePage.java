package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {   // Constructor initializes the BasePage with a WebDriver instance.

        this.driver = driver;                       
    }

    public void openBestBuyHomePage() {
        driver.get("https://www.bestbuy.com/");     //gets the website
    }

    public void selectUSSite() {
        WebElement usMap = driver.findElement(By.xpath("//img[contains(@src, 'maps/usa.svg')]"));  
        usMap.click();                              //locates the required image and clicks
    }
}