
package stepDefintions;

import Pages.cartPage;
import Pages.productDetails;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.hooks;

public class cartSteps {

    cartPage cartPage;
    productDetails productDetails;

    @Given("User is on the Product details page")
    public void userIsOnTheProductDetailsPage() {
        hooks.driver.get("https://ecom.gotechmasters.com/products/apple");
        hooks.acceptCookiesIfPresent();
        productDetails = new productDetails(hooks.driver);
        if (!"Apple".equalsIgnoreCase(productDetails.getProductName().trim())) {
            throw new AssertionError("Apple product details page did not load.");
        }
    }

    @When("User clicks on Add to Cart button")
    public void userClicksOnAddToCartButton() {
        productDetails = new productDetails(hooks.driver);
        productDetails.clickAddToCart();
    }

    @When("User clicks on the Cart")
    public void userClicksOnTheCart() {
        cartPage = new cartPage(hooks.driver);
        cartPage.clickCart();
    }

    @Then("Cart page is displayed")
    public void cartPageIsDisplayed() {
        if (cartPage == null || !cartPage.containsApple()) {
            throw new AssertionError("Cart page did not contain the added Apple product.");
        }
    }

    @Then("Cart page is displayed with the added product")
    public void cartPageIsDisplayedWithTheAddedProduct() {
        if (cartPage == null || !cartPage.containsApple()) {
            throw new AssertionError("Apple was not found in the cart. Cart contents: "
                    + hooks.driver.findElement(org.openqa.selenium.By.cssSelector(".section--shopping-cart")).getText());
        }
    }
}
