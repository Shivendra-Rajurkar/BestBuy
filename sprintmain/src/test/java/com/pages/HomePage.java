package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage { 

    public HomePage(WebDriver driver) {
        super(driver);                  // calls the constructor of basepage
    }

    public void clickOutletLink() {
        driver.findElement(By.xpath("//a[text()='Best Buy Outlet']")).click();
    }
}