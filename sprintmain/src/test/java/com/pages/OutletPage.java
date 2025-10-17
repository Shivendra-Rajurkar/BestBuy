package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OutletPage extends BasePage {

    public OutletPage(WebDriver driver) {
        super(driver);
    }

    public void openStoreDropdown() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("state-dropdown")));
        dropdown.click();
    }

    public void selectStore(String storeName) {
        WebElement dropdown = driver.findElement(By.id("state-dropdown"));
        Select select = new Select(dropdown);
        select.selectByVisibleText("Bellflower Outlet");
    }

    public void clickShopNow() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement shopNow = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[contains(text(),'Shop now')]")));
        shopNow.click();
    }
}