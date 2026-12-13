package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class productSearch {
    WebDriver driver;
    By searchBar = By.cssSelector("input.input-search-product[name='q']");
    public productSearch(WebDriver driver) {
        this.driver = driver;
    }
    public void enterSearchTerm(String searchTerm) {
        driver.findElement(searchBar).sendKeys(searchTerm);
    }
    public void clickSearchButton() {
        driver.findElement(searchBar).submit();
    }
}
