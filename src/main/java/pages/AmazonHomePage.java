//package pages;

//public class AmazonHomePage {
//}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazonHomePage {

    private WebDriver driver;

    // 🔹 Locators (ONE PLACE)
    private By searchBox = By.id("twotabsearchtextbox");
    private By searchButton = By.id("nav-search-submit-button");
    private By dismissPopup =
            By.xpath("//input[@data-action-type='DISMISS']");

    public AmazonHomePage(WebDriver driver) {
        this.driver = driver;
    }

    // 🔹 Page Actions
    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchButton).click();
    }

    public void dismissPopupIfPresent() {
        try {
            driver.findElement(dismissPopup).click();
        } catch (Exception ignored) {
        }
    }
}

