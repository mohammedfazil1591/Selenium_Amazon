package com.test.amazon.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazonHomePage extends BasePage {

    private final By amazonLogo = By.xpath("//a[@aria-label='Amazon.in']");
    private final By searchBox = By.id("twotabsearchtextbox");
    private final By searchButton = By.id("nav-search-submit-button");

    public AmazonHomePage(WebDriver driver) {
        super(driver);
    }

    public AmazonHomePage goToHome() {
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        waitVisible(amazonLogo);
        return this;
    }

    public void search(String term) {
        type(searchBox, term);
        click(searchButton);
    }
}
