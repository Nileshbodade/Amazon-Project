////package Testing_browser;
////
//////import org.openqa.selenium.By;
//////import org.openqa.selenium.WebDriver;
//////import org.openqa.selenium.WebElement;
//////import org.openqa.selenium.chrome.ChromeDriver;
//////
//////public class Lonch_browser {
//////
//////    public static void main(String[] args) throws InterruptedException {
//////
//////        // Selenium 4.6+ automatically manages driver binaries
//////
//////;        WebDriver driver = new ChromeDriver();
//////         driver.get("https://testautomationpractice.blogspot.com");
//////         driver.manage().window().maximize();
//////
//////         WebElement address = driver.findElement(By.xpath("//textarea[@class='form-control']"));
//////
//////         address.sendKeys("Flat No 402, Dadar, Mumbai ");
//////
//////        WebElement male = driver.findElement(By.xpath("//input[@id='male']"));
//////        male.click();
//////
//////        WebElement Sumday = driver.findElement(By.xpath("//input[@id='sunday']"));
//////        male.click();
////
////
////
////
////
////
////
////
////
////
//////
//////            }
//////
//////        }
////
////
////
////import org.openqa.selenium.*;
////import org.openqa.selenium.chrome.ChromeDriver;
////import org.openqa.selenium.support.ui.ExpectedConditions;
////import org.openqa.selenium.support.ui.WebDriverWait;
////
////import java.time.Duration;
////import java.util.List;
////
////public class Lonch_browser {
////
////    public static void main(String[] args) throws InterruptedException {
////
////        // 1️⃣ Launch Browser
////        WebDriver driver = new ChromeDriver();
////        driver.manage().window().maximize();
////
////        // 2️⃣ Open Amazon (ID Locator used)
////        driver.get("https://www.amazon.com");
////
////        Thread.sleep(3000);
////
////        // 3️⃣ Search Product (ID Locator)
////        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
////        searchBox.sendKeys("iPhone");
////
////        // 4️⃣ Click Search Button (ID Locator)
////        driver.findElement(By.id("nav-search-submit-button")).click();
////
////        Thread.sleep(4000);
////
////        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////
////        try {
////            WebElement dismiss =
////                    wait.until(ExpectedConditions.elementToBeClickable(
////                            By.xpath("//input[@data-action-type='DISMISS']")));
////            dismiss.click();
////            System.out.println("Amazon delivery popup dismissed");
////        } catch (TimeoutException e) {
////            System.out.println("Popup not displayed");
////        }
////
////
////        // 5️⃣ Select Product using XPath
//////        driver.findElement(By.xpath("//span[contains(text(),'iPhone')]")).click();
////
//////        WebElement product =
//////                driver.findElement(By.xpath("//span[contains(text(),'iPhone')]"));
////
//////        JavascriptExecutor js = (JavascriptExecutor) driver;
//////        js.executeScript("arguments[0].scrollIntoView(true);", product);
////
////
//////        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////
////// dismiss delivery popup (already done)
////
////// scroll down
//////        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,400)");
//////
//////// click first product
//////        WebElement product =
//////                wait.until(ExpectedConditions.presenceOfElementLocated(
//////                        By.xpath("(//h2//a[contains(@href,'/dp/')])[1]")
//////                ));
//////
//////        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", product);
////
//////
//////        Thread.sleep(1000);
//////        product.click();
////
////        List<WebElement> products = driver.findElements(
////                By.xpath("//span[contains(@class,'a-text-normal')]")
////        );
////
////        if (!products.isEmpty()) {
////            ((JavascriptExecutor) driver)
////                    .executeScript("arguments[0].scrollIntoView({block:'center'});", products.get(0));
////            ((JavascriptExecutor) driver)
////                    .executeScript("arguments[0].click();", products.get(0));
////        } else {
////            System.out.println("No products found");
////        }
////
//////        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////
////        try {
////            WebElement dismiss =
////                    wait.until(ExpectedConditions.elementToBeClickable(
////                            By.xpath("//input[@data-action-type='DISMISS']")));
////            dismiss.click();
////            System.out.println("Amazon delivery popup dismissed");
////        } catch (TimeoutException e) {
////            System.out.println("Popup not displayed");
////        }
////
////
////
////        Thread.sleep(5000);
////
////        // 6️⃣ Switch to new tab
////        for (String tab : driver.getWindowHandles()) {
////            driver.switchTo().window(tab);
////        }
////
////        // 7️⃣ Get Product Title (ID Locator)
////        String productTitle = driver.findElement(By.id("productTitle")).getText();
////        System.out.println("Product Name: " + productTitle);
////
////        // 8️⃣ Get Price using CSS Selector
////        String priceDollar = driver.findElement(
////                By.cssSelector("span.a-price-whole")).getText();
////
////        System.out.println("Price in USD: $" + priceDollar);
////
////        // 9️⃣ Convert USD to INR
////        double usd = Double.parseDouble(priceDollar.replace(",", ""));
////        double inr = usd * 83;   // static conversion rate
////        System.out.println("Price in INR: ₹" + inr);
////
////        // 🔟 Scroll down using TagName
////        List<WebElement> spans = driver.findElements(By.tagName("span"));
////        System.out.println("Total span tags: " + spans.size());
////
////        // 1️⃣1️⃣ Click Customer Reviews using LinkText
////        driver.findElement(By.partialLinkText("customer")).click();
////
////        Thread.sleep(3000);
////
////        // 1️⃣2️⃣ Use ClassName Locator
////        WebElement reviewSection =
////                driver.findElement(By.className("averageStarRatingNumerical"));
////        System.out.println("Review Section Found");
////
////        // 1️⃣3️⃣ Name Locator Example (Quantity Dropdown)
////        driver.findElement(By.name("quantity")).click();
////
////        // Close Browser
////        driver.quit();
////    }
////}
////
////
//package Testing_browser;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//import java.util.List;
//
//public class Lonch_browser {
//
//    public static void main(String[] args) {
//
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        // 1️⃣ Open Amazon
//        driver.get("https://www.amazon.com");
//
//        // 2️⃣ Search Product (ID Locator)
//        WebElement searchBox =
//                wait.until(ExpectedConditions.visibilityOfElementLocated(
//                        By.id("twotabsearchtextbox")));
//        searchBox.sendKeys("iPhone");
//
//        // 3️⃣ Click Search Button (ID Locator)
//        driver.findElement(By.id("nav-search-submit-button")).click();
//
//        // 4️⃣ Handle Delivery Popup (if appears)
//        try {
//            WebElement dismiss =
//                    wait.until(ExpectedConditions.elementToBeClickable(
//                            By.xpath("//input[@data-action-type='DISMISS']")));
//            dismiss.click();
//            System.out.println("Amazon delivery popup dismissed");
//        } catch (TimeoutException e) {
//            System.out.println("Popup not displayed");
//        }
//
//        // 5️⃣ Wait for Search Results Container
//        wait.until(ExpectedConditions.presenceOfElementLocated(
//                By.cssSelector("div.s-main-slot")));
//
//        // 6️⃣ Click First Product (CSS Selector – MOST STABLE)
//        List<WebElement> products = driver.findElements(
//                By.cssSelector(
//                        "div.s-main-slot div[data-component-type='s-search-result'] h2 a"));
//
//        if (products.isEmpty()) {
//            throw new RuntimeException("No products found in search results");
//        }
//
//        ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].scrollIntoView({block:'center'});",
//                        products.get(0));
//        ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].click();", products.get(0));
//
//        // 7️⃣ Wait for Product Page
//        WebElement productTitle =
//                wait.until(ExpectedConditions.visibilityOfElementLocated(
//                        By.id("productTitle")));
//
//        System.out.println("Product Name: " + productTitle.getText());
//
//        // 8️⃣ Get Price (CSS Selector)
//        String priceWhole =
//                wait.until(ExpectedConditions.visibilityOfElementLocated(
//                        By.cssSelector("span.a-price-whole"))).getText();
//
//        String priceFraction =
//                driver.findElement(By.cssSelector("span.a-price-fraction")).getText();
//
//        String priceUSD = priceWhole.replace(",", "") + "." + priceFraction;
//        System.out.println("Price in USD: $" + priceUSD);
//
//        // 9️⃣ Convert USD → INR
//        double usd = Double.parseDouble(priceUSD);
//        double inr = usd * 83; // static rate
//        System.out.println("Price in INR: ₹" + String.format("%.2f", inr));
//
//        // 🔟 TagName Locator example
//        List<WebElement> spans = driver.findElements(By.tagName("span"));
//        System.out.println("Total span tags: " + spans.size());
//
//        // 1️⃣1️⃣ LinkText / PartialLinkText example
//        try {
//            driver.findElement(By.partialLinkText("customer")).click();
//            System.out.println("Customer reviews clicked");
//        } catch (Exception e) {
//            System.out.println("Customer reviews link not available");
//        }
//
//        // 1️⃣2️⃣ ClassName example
//        try {
//            WebElement rating =
//                    driver.findElement(By.className("averageStarRatingNumerical"));
//            System.out.println("Rating section found");
//        } catch (Exception e) {
//            System.out.println("Rating section not found");
//        }
//
//        // 1️⃣3️⃣ Name Locator example (Quantity dropdown)
//        try {
//            driver.findElement(By.name("quantity")).click();
//            System.out.println("Quantity dropdown clicked");
//        } catch (Exception e) {
//            System.out.println("Quantity dropdown not available");
//        }
//
//        // Close browser
//        driver.quit();
//    }
//}
//
package Testing_browser;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Lonch_browser {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        try {

            driver.get("https://www.amazon.com");

            WebElement searchBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("twotabsearchtextbox")));

            searchBox.sendKeys("Chair");


            driver.findElement(By.id("nav-search-submit-button")).click();


            try {
                WebElement dismiss = wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.xpath("//input[@data-action-type='DISMISS']")));
                dismiss.click();
                System.out.println("Amazon delivery popup dismissed");
            } catch (TimeoutException e) {
                System.out.println("Popup not displayed");
            }


            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[contains(@class,'s-result-item')]")));


            List<WebElement> products = driver.findElements(
                    By.xpath("//a[contains(@href,'/dp/') and contains(@class,'a-link-normal')]"));

            if (products.isEmpty()) {
                throw new RuntimeException("No products found in search results");
            }


            WebElement firstProduct = products.get(0);
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", firstProduct);
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", firstProduct);


            WebElement productTitle = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("productTitle")));

            System.out.println("Product Name: " + productTitle.getText());


            String priceWhole = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("span.a-price-whole"))).getText();

            String priceFraction = driver.findElement(
                    By.cssSelector("span.a-price-fraction")).getText();

            String priceUSD = priceWhole.replace(",", "") + "." + priceFraction;
            System.out.println("Price in USD: $" + priceUSD);


            double usd = Double.parseDouble(priceUSD);
            double inr = usd * 83;
            System.out.println("Price in INR: ₹" + String.format("%.2f", inr));


            List<WebElement> spans = driver.findElements(By.tagName("span"));
            System.out.println("Total span tags: " + spans.size());


            try {
                driver.findElement(By.partialLinkText("customer")).click();
                System.out.println("Customer reviews clicked");
            } catch (Exception e) {
                System.out.println("Customer reviews link not available");
            }


            try {
                WebElement rating =
                        driver.findElement(By.className("averageStarRatingNumerical"));
                System.out.println("Rating section found");
            } catch (Exception e) {
                System.out.println("Rating section not found");
            }


            try {
                driver.findElement(By.name("quantity")).click();
                System.out.println("Quantity dropdown clicked");
            } catch (Exception e) {
                System.out.println("Quantity dropdown not available");
            }

        } finally {
            // Close browser
            driver.quit();
        }
    }
}

