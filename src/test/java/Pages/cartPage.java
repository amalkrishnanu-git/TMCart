package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class cartPage {
    WebDriver driver;
    private final By cartLink = By.cssSelector(".header-middle a.mini-cart-icon[href='https://ecom.gotechmasters.com/cart']");
    private final By cartHeading = By.xpath("//h1[normalize-space()='Your Cart']");
    private final By emptyCartMessage = By.xpath("//*[normalize-space()='Your cart is empty!']");
    private final By appleLink = By.cssSelector(".section--shopping-cart a[href='https://ecom.gotechmasters.com/products/apple']");

    public cartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCart() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.presenceOfElementLocated(cartLink));
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelector(arguments[0]).click();",
                ".header-middle a.mini-cart-icon[href='https://ecom.gotechmasters.com/cart']"
        );
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(cartHeading));h
    }

    public boolean containsApple() {
        return driver.findElements(appleLink).stream().anyMatch(element -> element.isDisplayed());
    }

    public boolean isEmpty() {
        return !driver.findElements(emptyCartMessage).isEmpty();
    }
}
