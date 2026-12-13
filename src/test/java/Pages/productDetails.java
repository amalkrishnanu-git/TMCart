package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class productDetails {

    WebDriver driver;

    By productName = By.xpath("//*[self::h1 or self::h2][normalize-space()='Apple']");
    By productPrice = By.cssSelector("span.current-price.text-brand");
    By addToCartButton = By.cssSelector("form.add-to-cart-form button.button-add-to-cart[type='submit']");
    private final By cartCount = By.cssSelector(".header-middle a.mini-cart-icon span.pro-count.blue");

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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        String initialCount = wait.until(ExpectedConditions.visibilityOfElementLocated(cartCount)).getText().trim();
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();",
                button
        );
        wait.until(currentDriver ->
                !currentDriver.findElement(cartCount).getText().trim().equals(initialCount)
        );
    }
}