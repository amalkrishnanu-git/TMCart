package stepDefintions;

import Pages.checkoutPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import utilities.hooks;

import java.util.Map;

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
        Assert.assertTrue(checkout.isCheckoutPageDisplayed(), "Checkout page did not load");
        System.out.println("Checkout page is displayed");
    }

    @When("User enters shipping details if needed")
    public void userEntersShippingDetailsIfNeeded(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        checkout.fillAddressesIfNeeded(
                data.get("name"),
                data.get("email"),
                data.get("phone"),
                data.get("state"),
                data.get("city"),
                data.get("address"),
                data.get("zip")
        );
    }

    @And("User selects Cash on delivery")
    public void userSelectsCashOnDelivery() {
        checkout.selectCashOnDelivery();
    }

    @Then("Place Order button is displayed")
    public void placeOrderButtonIsDisplayed() {
        Assert.assertTrue(checkout.isPlaceOrderButtonDisplayed(), "Place Order button is not displayed");
    }
}