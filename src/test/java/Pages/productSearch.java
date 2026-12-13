
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class productSearch {

    WebDriver driver;

    By searchBar = By.cssSelector(".header-middle input.input-search-product[name='q']");
    By productName = By.cssSelector("h2 a[href='https://ecom.gotechmasters.com/products/apple']");

    public productSearch(WebDriver driver) {
        this.driver = driver;
    }

    public void enterSearchTerm(String searchTerm) {
        var field = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(searchBar));
        field.clear();
        field.sendKeys(searchTerm);
    }

    public void clickSearchButton() {
        driver.findElement(searchBar).submit();
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.urlContains("q="));
    }

    public void clickProductName() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.presenceOfElementLocated(productName));
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelector(arguments[0]).click();",
                "h2 a[href='https://ecom.gotechmasters.com/products/apple']"
        );
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.urlContains("/products/apple"));
    }
}
