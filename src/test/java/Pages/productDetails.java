package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class productDetails {

    WebDriver driver;

    By productName = By.xpath("//*[self::h1 or self::h2][normalize-space()='Apple']");
    By productPrice = By.cssSelector("span.current-price.text-brand");
    By addToCartButton = By.cssSelector("button.button-add-to-cart");
    private final By cartCount = By.cssSelector("a.mini-cart-icon .pro-count");

    public productDetails(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductName() {
        return new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(productName))
                .getText();
    }

    public String getProductPrice() {
        return driver.findElement(productPrice).getText();
    }
    public boolean isAddToCartButtonDisplayed() {
        return new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(addToCartButton))
                .isDisplayed();
    }
    public void clickAddToCart() {
        String initialCount = driver.findElement(cartCount).getText().trim();
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.presenceOfElementLocated(addToCartButton));
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelector(arguments[0]).click();",
                "button.button-add-to-cart"
        );
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(currentDriver -> !currentDriver.findElement(cartCount).getText().trim().equals(initialCount));
    }
}