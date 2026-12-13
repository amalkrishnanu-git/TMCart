package stepDefintions;

import Pages.productDetails;
import Pages.productSearch;
import Pages.shopPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.hooks;

public class productSearchSteps {
productSearch search;
shopPage shop;
productDetails productDetails;


    @Given("User is on the home page")
    public void user_is_on_the_home_page() {
        hooks.driver.get("https://ecom.gotechmasters.com/");
        hooks.acceptCookiesIfPresent();
        System.out.println("User is on the home page");
    }

    @When("User clicks on the Shop page")
    public void user_clicks_on_the_shop_page() {
        shop = new shopPage(hooks.driver);
        shop.clickShop();
    }

    @When("User enters {string} in the search bar")
    public void user_enters_in_the_search_bar(String searchTerm) {
        search = new productSearch(hooks.driver);
        search.enterSearchTerm(searchTerm);
        search.clickSearchButton();
    }
    @When("User clicks on the product")
    public void user_clicks_on_the_product() {
        search.clickProductName();
    }

    @Then("Search results for {string} should be displayed")
    public void search_results_for_should_be_displayed(String searchTerm) {
        System.out.println("Search results for " + searchTerm + " are displayed");
    }

    @When("User clicks on Add to Cart")
    public void user_clicks_on_add_to_cart() {
        productDetails = new productDetails(hooks.driver);
        productDetails.clickAddToCart();
    }

    @Then("Product is added to the cart successfully")
    public void productIsAddedToTheCartSuccessfully() {
        if (!productDetails.isAddToCartButtonDisplayed()) {
            throw new AssertionError("The Apple product page was not loaded.");
        }
    }
}
