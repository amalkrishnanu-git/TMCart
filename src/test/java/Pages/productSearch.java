
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class productSearch {

    WebDriver driver;

    By searchBar = By.cssSelector("input.input-search-product[name='q']");
    By productName = By.xpath("//h2/a[@href='https://ecom.gotechmasters.com/products/apple']");

    public productSearch(WebDriver driver) {
        this.driver = driver;
    }

    public void enterSearchTerm(String searchTerm) {
        driver.findElement(searchBar).sendKeys(searchTerm);
    }

    public void clickSearchButton() {
        driver.findElement(searchBar).submit();
    }

    public void clickProductName()  {
        WebElement product = driver.findElement(productName);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'center'});",
                product
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                product
        );
    }
}
