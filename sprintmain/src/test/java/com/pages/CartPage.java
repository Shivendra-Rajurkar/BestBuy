package com.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void scrollToLoadMoreButton() {
        WebElement button = driver.findElement(By.xpath("//*[@id=\"widget-d6ef8c09-07f9-46aa-8171-e10c8b20c254\"]/div/div[3]/div/div[3]/button"));
        button.click();
    }

    public void clickViewMoreCategories() {
        WebElement categoryLink = driver.findElement(By.xpath("//*[@id=\"widget-d6ef8c09-07f9-46aa-8171-e10c8b20c254\"]/div/div[3]/div/div[2]/div/div/ul/li[11]/a"));
        categoryLink.click();
    }

    public void selectCategory(String category) {
        try {
            WebElement resultsContainer = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("main-results")));
            List<WebElement> productList = resultsContainer.findElements(By.tagName("li")); //retrive all the <li> elts

            for (WebElement product : productList) {           //goes through each product in list
                try {
                    WebElement link = product.findElement(By.cssSelector("a.product-list-item-link")); //first product
                    String href = link.getAttribute("href");     //retrives href of product link
                    if (href != null && !href.contains("open-box")) {     // Checks if the link is valid and does not contain "open-box" in the URL.
                        new Actions(driver).scrollToElement(link).perform();
                        link.click();     // Clicks the product link to navigate to its detail page.
                        break;
                    }
                } catch (Exception ignored) {}
            }
        } 
        catch (StaleElementReferenceException e) {
            List<WebElement> productList = driver.findElement(By.id("main-results")).findElements(By.tagName("li")); //Re-fetches the product list directly without waiting, assuming the page has reloaded or updated.
            if (!productList.isEmpty()) {
                WebElement firstProductLink = productList.get(0).findElement(By.cssSelector("a.product-list-item-link"));  //Gets the first product's link

                new Actions(driver).scrollToElement(firstProductLink).perform();  //Scrolls to the first product link
                firstProductLink.click();
            }
        }
            
    }

    public void addToCart() {
        WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@data-test-id='add-to-cart']")));
        addToCartButton.click();
    }

    public void navigateBackToOutlet() {
        driver.navigate().back();
    }
}