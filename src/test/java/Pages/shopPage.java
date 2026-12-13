
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class shopPage {

    WebDriver driver;

    By shopButton = By.xpath("//a[@href='https://ecom.gotechmasters.com/products' and normalize-space()='Shop']");

    public shopPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickShop() {
        driver.findElement(shopButton).click();
    }
}
