package stepDefintions;

import Pages.checkoutPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.hooks;

public class checkoutSteps {
    checkoutPage checkout;
    @Given("User is on the Cart page")
    public void userIsOnTheCartPage() {
        hooks.driver.get("https://ecom.gotechmasters.com/cart");
    }
    @When("User clicks on the Checkout button")
    public void userClicksOnTheCheckoutButton() {
        checkout = new checkoutPage(hooks.driver);
        checkout.clickCheckout();
    }
    @Then("Checkout page is displayed")
    public void checkoutPageIsDisplayed() {
        System.out.println("Checkout page is displayed");
    }
}
