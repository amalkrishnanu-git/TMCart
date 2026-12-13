
package utilities;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        System.out.println("Browser launched successfully");
    }

    public static void acceptCookiesIfPresent() {
        By consentButton = By.cssSelector("button.js-cookie-consent-agree");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.presenceOfElementLocated(consentButton));
        } catch (TimeoutException ignored) {
            return;
        }
        ((JavascriptExecutor) driver).executeScript(
                "const button = [...document.querySelectorAll(arguments[0])].find(item => item.offsetParent !== null);"
                        + "if (button) button.click();",
                "button.js-cookie-consent-agree"
        );
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("Browser closed successfully");
        }
    }
}