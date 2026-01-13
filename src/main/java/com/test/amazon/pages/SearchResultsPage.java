package com.test.amazon.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Set;

public class SearchResultsPage extends BasePage {

    // Case-insensitive match for "Best seller"
    private final By firstBestSellerCard = By.xpath(
            "(//span[contains(text(),'Best seller')]/ancestor::div[contains(@class,'s-card-container')])[1]"
    );

    private final By titleLinkWithinCard = By.xpath(
            "(//span[contains(text(),'Best seller')]/ancestor::div[contains(@class,'s-card-container')])[1]//div[@data-cy='title-recipe']/a"
    );

    private final By spanInsideLink = By.xpath(
            "(//span[contains(text(),'Best seller')]/ancestor::div[contains(@class,'s-card-container')])[1]//div[@data-cy='title-recipe']/a//span"
    );

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public String getFirstBestSellerName() {
        return getText(spanInsideLink);
    }

    /**
     * Clicks the first Best Seller product; switches to new window if one opens.
     * Returns the set of old handles so the test can decide further flow if needed.
     */
    public void openFirstBestSellerProduct() {
        // Capture old windows before click
        Set<String> oldHandles = driver.getWindowHandles();
        click(titleLinkWithinCard);

        // Amazon often opens product in new tab. Handle that.
        switchToNewWindow(oldHandles);
    }
}
