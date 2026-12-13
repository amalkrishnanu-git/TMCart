
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    By username = By.id("txt-email");
    By password = By.id("txt-password");
    By submit = By.cssSelector("form[action='https://ecom.gotechmasters.com/login'] button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String user) {
        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(username));
        element.clear();
        element.sendKeys(user);
    }

    public void enterPassword(String pass) {
        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(password));
        element.clear();
        element.sendKeys(pass);
    }

    public void clickSubmit() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.presenceOfElementLocated(submit));
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelector(arguments[0]).click();",
                "form[action='https://ecom.gotechmasters.com/login'] button[type='submit']"
        );
    }

    public void waitForLogin() {    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
    }

    public void clickLogin() {
        clickSubmit();
        waitForLogin();
    }
    public boolean isLoggedIn() {
        return !driver.getCurrentUrl().contains("/login");
    }
}
