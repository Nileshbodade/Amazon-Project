//package pages;
//
//public class AmazonProductPage {
//}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazonProductPage {

    private WebDriver driver;

    private By firstProduct =
            By.xpath("//a[contains(@href,'/dp/') and contains(@class,'a-link-normal')]");
    private By productTitle = By.id("productTitle");
    private By priceWhole = By.cssSelector("span.a-price-whole");
    private By priceFraction = By.cssSelector("span.a-price-fraction");

    public AmazonProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openFirstProduct() {
        driver.findElements(firstProduct).get(0).click();
    }

    public String getProductTitle() {
        return driver.findElement(productTitle).getText();
    }

    public double getPriceUSD() {
        String whole = driver.findElement(priceWhole).getText().replace(",", "");
        String fraction = driver.findElement(priceFraction).getText();
        return Double.parseDouble(whole + "." + fraction);
    }
}

