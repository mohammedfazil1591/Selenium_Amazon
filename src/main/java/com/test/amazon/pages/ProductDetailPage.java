package com.test.amazon.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage extends BasePage {

    private final By productTitle = By.id("productTitle");
    // Optional best seller badge (may vary)
    private final By bestSellerBadge = By.xpath(
            "//span[contains(text(),'Best Seller') or contains(text(),'#1 Best Seller')]"
    );

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }

    public boolean isBestSellerBadgeVisible() {
        try {
            return waitVisible(bestSellerBadge).isDisplayed();
        } catch (Exception e) {
            return false; // Badge can be absent depending on category/time
        }
    }
}