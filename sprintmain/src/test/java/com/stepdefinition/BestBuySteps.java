package com.stepdefinition;

import com.pages.BasePage;
import com.pages.HomePage;
import com.pages.OutletPage;
import com.pages.SearchPage;
import com.pages.CartPage;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BestBuySteps {
    public static WebDriver driver;       
    BasePage basePage;
    HomePage homePage;
    OutletPage outletPage;                //objects for each class
    CartPage cartPage;
    SearchPage searchPage;

    /* Created by: Shivendra
     * Reviewed by: 
     * This is used to initialize chrome brower, launch new brower and maximise it 
     * before all the methods are executed and Creates instances of your page classes
       and Passes the driver to each so they can interact with the browser.

     */
    
    @Before(order = 1)
    public void init() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();     
        basePage = new BasePage(driver);
        homePage = new HomePage(driver);
        outletPage = new OutletPage(driver);
        cartPage = new CartPage(driver);
        searchPage=new SearchPage(driver);
        Thread.sleep(2000);
    }
    
    /* Created by: Shivendra
     * Reviewed by: 
     * This method is used to select the us image and basepage of the website
     */

    @Given("the user is on the Best Buy homepage")
    public void the_user_is_on_the_best_buy_homepage() {
        basePage.openBestBuyHomePage();
        basePage.selectUSSite();
    }
    
    /* Created by: Shivendra
     * Reviewed by: 
     * This method is used to select the us image and basepage of the website
     */
    
    @Given("the user is already on the Best Buy homepage")
    public void the_user_is_already_on_the_best_buy_homepage() {
    	basePage.openBestBuyHomePage();
        basePage.selectUSSite();
    }
    
    /* Created by: Shivendra
     * Reviewed by: 
     * This method is used to select the us image and homepage of the website
     */
    
    @Given("the user navigates to the Best Buy Outlet page")
    public void the_user_navigates_to_the_best_buy_outlet_page() {
        homePage.clickOutletLink();
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     Checks if the pageName equals "Best Buy Outlet".
     If it matches, it calls method homePage.clickOutletLink() from homepage to 
     perform the click action.
    */


    @When("the user clicks on {string}")
    public void the_user_clicks_on(String pageName) {
//        if (pageName.equalsIgnoreCase("Best Buy Outlet")) 
    	{
            homePage.clickOutletLink();
        }
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     Checks if the pageName equals "Best Buy Outlet".
     If it matches, it calls method homePage.clickOutletLink() from homepage to 
     perform the click action.
    */

    @When("the user clicks on next page {string}")
    public void the_user_clicks_on_next_page(String pageName) {
        homePage.clickOutletLink();
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to click the state dropdown from the outlet page
    */

    @And("the user opens the dropdown named {string}")
    public void the_user_opens_the_dropdown_named(String dropdownName) throws InterruptedException {
        outletPage.openStoreDropdown();
        Thread.sleep(3000);
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to select the location outlet i.e. Bellflower Outlet 
     untill it is visible from state dropdown from the outlet page
    */

    @And("the user selects {string} from the store list")
    public void the_user_selects_from_the_store_list(String storeName) throws InterruptedException {
        outletPage.selectStore(storeName);
        Thread.sleep(3000);
    }

//    @And("the user clicks on \"Shop now\"")
//    public void the_user_clicks_on_shop_now() {
//        outletPage.clickShopNow();
//    }
    
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to the click the shopnow button for required 
     location store in Outletpage
    */
    
    
    @And("the user clicks the {string} button")
    public void the_user_clicks_the_button(String buttonName) {
        //if (buttonName.equalsIgnoreCase("Shop now")) 
        {
            outletPage.clickShopNow();
        }
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method tells the user, that he is on bellflower outlet page
     and this line is printed "User is on Bellflower Outlet page."
    */

    @Then("the user should be on the Bellflower Outlet page")
    public void the_user_should_be_on_the_bellflower_outlet_page() throws InterruptedException {
        System.out.println("User is on Bellflower Outlet page");
        Thread.sleep(3000);
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used for navigating back to best buy outlet page
    */

    @And("the user gets back to the Best Buy Outlet page")
    public void the_user_navigates_back_to_the_best_buy_outlet_page() {
        driver.navigate().back();
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to click the arrow button on Best buy 
     outlet page with the help of cartPage instance
    */

    @When("the user scrolls to {string}")
    public void the_user_scrolls_to(String sectionName) {
        cartPage.scrollToLoadMoreButton();
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to click the "home audio and speakers" on
     Best buy after clicking the arrow button
    */

    @When("the user clicks {string} to view more categories")
    public void the_user_clicks_to_view_more_categories(String categoryName) {
        cartPage.clickViewMoreCategories();
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to select the first product and it opens
    */

    @When("the user selects the {string} category")
    public void the_user_selects_the_category(String category) {
        cartPage.selectCategory(category);
    }

    @When("the user clicks on the first product in the list")
    public void the_user_clicks_on_the_first_product_in_the_list() {
        System.out.println("Product already clicked.");
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to add the first selected product to cart
    */

    @When("the user adds the product to the cart")
    public void the_user_adds_the_product_to_the_cart() {
        cartPage.addToCart();
        
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to print the statement
    */

    @Then("the product should be successfully added to the cart")
    public void the_product_should_be_successfully_added_to_the_cart() {
        System.out.println("Product added to cart.");
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to navigate back to Best buy outlet page
    */

    @Then("the user navigates back to the Best Buy Outlet page")
    public void the_user_navigates_back_to_the_best_buy_outlet_page_again() {
        cartPage.navigateBackToOutlet();
    }
    
    /* Created by: Shivendra
     * Reviewed by:
     This method is used to get the data from the excel file and it takes from first index
    */
    
    @Then("the user searches for products from Excel")
    public void the_user_searches_for_products_from_excel() throws IOException {
        String defaultPath = "C:\\Users\\sdeepakr\\eclipse-workspace\\three\\src\\test\\resource\\Exceldata\\Book1.xlsx";
        searchPage.searchProductsFromExcel(defaultPath);
    }

//    @Then("the user searches for products from Excel file {string}")
//    public void the_user_searches_for_products_from_excel_file(String filePath) throws IOException {
//        searchPage.searchProductsFromExcel(filePath);
//    }


}
