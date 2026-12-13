package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class productSearch {
    WebDriver driver;
    By searchBar = By.xpath("/html/body/header/div[3]/div/div/div[2]/div[1]/form/input");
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
