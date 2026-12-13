package stepDefintions;

import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import org.openqa.selenium.WebDriver;
import utilities.hooks;

import java.util.Map;

public class loginSteps {
    WebDriver driver;
    LoginPage loginPage;

    @Given("User is in the login page")
    public void userIsInTheLoginPage() {
        driver= hooks.driver;
        driver.get("https://ecom.gotechmasters.com/login");
        loginPage = new LoginPage(driver);

    }
    @When("User enters the valid credentials")
    public void userEntersValidCredentials(DataTable credentialsTable) {
        Map<String, String> credentials = credentialsTable.asMaps(String.class, String.class).get(0);
        loginPage.enterUsername(credentials.get("username"));
        loginPage.enterPassword(credentials.get("password"));
        loginPage.clickSubmit();
    }
    @Then("User is logged in successfully")
    public void userIsLoggedInSuccessfully() {
        System.out.println("User logged in successfully");
    }
}
