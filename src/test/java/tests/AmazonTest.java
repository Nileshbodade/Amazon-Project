//package tests;
//
//public class AmazonTest {
//}

package tests;

import base.BaseTest;
import pages.AmazonHomePage;
import pages.AmazonProductPage;
import utils.ConfigReader;

public class AmazonTest extends BaseTest {

    public static void main(String[] args) {

        AmazonTest test = new AmazonTest();
        test.setUp();

        try {
            test.runTest();
        } finally {
            test.tearDown();
        }
    }

    public void runTest() {

        driver.get(ConfigReader.get("base.url"));

        AmazonHomePage home = new AmazonHomePage(driver);
        AmazonProductPage product = new AmazonProductPage(driver);

        home.searchProduct(ConfigReader.get("search.product"));
        home.dismissPopupIfPresent();

        product.openFirstProduct();

        String title = product.getProductTitle();
        double usd = product.getPriceUSD();

        double inr =
                usd * Double.parseDouble(ConfigReader.get("usd.to.inr"));

        System.out.println("Product: " + title);
        System.out.println("Price USD: $" + usd);
        System.out.println("Price INR: ₹" + inr);
    }
}
