package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class checkoutPage {
    WebDriver driver;
    By checkoutButton = By.xpath("//button[@name='checkout']");
    public checkoutPage(WebDriver driver) {
        this.driver = driver;By checkoutButton = By.xpath("//button[@name='checkout']");
        By checkoutForm = By.id("checkout-form");
        By nameField = By.id("address_name");
        By emailField = By.id("address_email");
        By phoneField = By.id("address_phone");
        By stateField = By.id("address_state");
        By cityField = By.id("address_city");
        By addressField = By.id("address_address");
        By zipField = By.id("address_zip_code");
        By codOption = By.cssSelector("label[for='payment_cod']");
        By placeOrderButton = By.cssSelector("button.payment-checkout-btn[type='submit']");
    }
    public void clickCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.presenceOfElementLocated(checkoutButton));
        ((JavascriptExecutor) driver).executeScript(
                "let button = document.querySelector(\"button[name='checkout']\");" +
                        "button.scrollIntoView({block: 'center'});" +
                        "button.click();"
        );
        wait.until(ExpectedConditions.urlContains("/checkout"));
        By checkoutForm = By.id("checkout-form");
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutForm));
    }

    public boolean isCheckoutPageDisplayed() {
        return driver.getCurrentUrl().contains("checkout");
    }

    public void fillAddressesIfNeeded(String name, String email, String phone, String state, String city, String address, String zip) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        if (driver.findElements(By.id("shipping_name")).size() > 0) {
            WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(By.id("shipping_name")));
            nameField.clear();
            nameField.sendKeys(name);

            WebElement emailField = driver.findElement(By.id("shipping_email"));
            emailField.clear();
            emailField.sendKeys(email);

            WebElement phoneField = driver.findElement(By.id("shipping_phone"));
            phoneField.clear();
            phoneField.sendKeys(phone);

            WebElement stateField = driver.findElement(By.id("shipping_state"));
            stateField.clear();
            stateField.sendKeys(state);

            WebElement cityField = driver.findElement(By.id("shipping_city"));
            cityField.clear();
            cityField.sendKeys(city);

            WebElement addressField = driver.findElement(By.id("shipping_address"));
            addressField.clear();
            addressField.sendKeys(address);

            WebElement zipField = driver.findElement(By.id("shipping_zip"));
            zipField.clear();
            zipField.sendKeys(zip);
        }
    }

    public void selectCashOnDelivery() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        By codOption = By.cssSelector("label[for='payment_cod']");
        WebElement cod = wait.until(ExpectedConditions.presenceOfElementLocated(codOption));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();",
                cod
        );
    }

    public boolean isPlaceOrderButtonDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        By placeOrderButton = By.cssSelector("button.payment-checkout-btn[type='submit']");
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(placeOrderButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
        return button.isDisplayed();
    }
}
