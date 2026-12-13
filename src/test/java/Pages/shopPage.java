package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class shopPage {

    WebDriver driver;

    By shopButton = By.xpath("//a[@href='https://ecom.gotechmasters.com/products' and normalize-space()='Shop']");

    public shopPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickShop() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.presenceOfElementLocated(shopButton));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                driver.findElement(shopButton)
        );
        wait.until(ExpectedConditions.urlContains("/products"));
    }
}