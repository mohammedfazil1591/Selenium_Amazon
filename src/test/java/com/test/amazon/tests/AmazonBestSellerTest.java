
package com.test.amazon.tests;

import com.aventstack.extentreports.ExtentTest;
import com.test.amazon.pages.AmazonHomePage;
import com.test.amazon.pages.ProductDetailPage;
import com.test.amazon.pages.SearchResultsPage;
import com.test.amazon.pages.ExtentReportUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class AmazonBestSellerTest {

    private WebDriver driver;
    private ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        ExtentReportUtil.initReport();
    }

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0)); // prefer explicit waits
        driver.manage().window().maximize();
    }

    @AfterClass(alwaysRun = true)
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void flushReport() {
        ExtentReportUtil.flushReport();
    }

    @Test(description = "Validate first Best Seller product title contains listing name")
    public void validateBestSellerProduct() {
        test = ExtentReportUtil.createTest("Validate Best Seller Product");
        try {
            test.info("Navigating to Amazon homepage");
            AmazonHomePage home = new AmazonHomePage(driver);
            home.goToHome();
            test.pass("Amazon homepage loaded");

            test.info("Searching for jackets");
            home.search("jackets");

            SearchResultsPage results = new SearchResultsPage(driver);
            String listingName = results.getFirstBestSellerName();
            test.info("Listing Product Name: " + listingName);

            results.openFirstBestSellerProduct();

            ProductDetailPage product = new ProductDetailPage(driver);
            String actualTitle = product.getProductTitle();
            test.info("Product Detail Title: " + actualTitle);

            Assert.assertTrue(
                    actualTitle.toLowerCase().contains(listingName.toLowerCase()),
                    "Product title should contain listing name"
            );
            test.pass("Assertion passed: Product title contains listing name");

        } catch (Exception e) {
            test.fail("Test failed due to exception: " + e.getMessage());
            throw e; // rethrow so TestNG marks it as failed
        }
    }
}