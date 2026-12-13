package stepDefintions;

import Pages.LoginPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.hooks;

import java.util.Map;

public class loginSteps {
    WebDriver driver;
    LoginPage loginPage;

    @Given("User is in the login page")
    public void userIsInTheLoginPage() {
        driver = hooks.driver;
        driver.get("https://ecom.gotechmasters.com/login");
        hooks.acceptCookiesIfPresent();
        loginPage = new LoginPage(driver);
    }

    @When("User enters the valid credentials")
    public void userEntersValidCredentials(DataTable dataTable) {

        Map<String, String> credentials = dataTable.asMaps().get(0);

        String username = credentials.get("username");
        String password = credentials.get("password");

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Then("User is logged in successfully")
    public void userIsLoggedInSuccessfully() {

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page title: " + driver.getTitle());
    }
    }
