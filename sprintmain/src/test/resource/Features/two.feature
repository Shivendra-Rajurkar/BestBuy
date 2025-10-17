Feature: Best Buy Outlet navigation and functionality and Search multiple products
  
  @Selects
  Scenario: User selects Bellflower Outlet and returns to Outlet page
    Given the user is already on the Best Buy homepage
    When the user clicks on next page "Best Buy Outlet"
    And the user opens the dropdown named "store-selector"
    And the user selects "Bellflower Outlet" from the store list
    And the user clicks the "Shop now" button
    Then the user should be on the Bellflower Outlet page
    And the user gets back to the Best Buy Outlet page
   
   @Adding
  Scenario: Adding the product to cart
    Given the user is on the Best Buy homepage
    When the user clicks on "Best Buy Outlet"
    And the user scrolls to "Shop by Category"
    And the user clicks "Next" to view more categories
    And the user selects the "Headphones" category
    And the user clicks on the first product in the list
    And the user adds the product to the cart
    Then the product should be successfully added to the cart
    And the user navigates back to the Best Buy Outlet page
    

  Scenario: Search for products from Excel and return to Outlet page
    Given the user is already on the Best Buy homepage
    And the user navigates to the Best Buy Outlet page
    Then the user searches for products from Excel