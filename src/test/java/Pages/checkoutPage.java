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
        this.driver = driver;
    }
    public void clickCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.presenceOfElementLocated(checkoutButton));

        ((JavascriptExecutor) driver).executeScript(
                "let button = document.querySelector(\"button[name='checkout']\");" +
                        "button.scrollIntoView({block: 'center'});" +
                        "button.click();"
        );
    }
}
