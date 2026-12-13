
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class shopPage {

    WebDriver driver;

    // Shop menu locator
    By shopButton = By.xpath("/html/body/header/div[4]/div/div/div[2]/div[2]/nav/ul/li[2]/a");

    public shopPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickShop() {
        driver.findElement(shopButton).click();
    }
}
