
package com.test.amazon.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Set;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void waitClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        waitClickable(locator);
        driver.findElement(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement el = waitVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitVisible(locator).getText().trim();
    }

    /** Switch to newly opened window/tab after clicking something that opens a popup. */
    protected void switchToNewWindow(Set<String> oldHandles) {
        wait.until(d -> d.getWindowHandles().size() > oldHandles.size());
        for (String handle : driver.getWindowHandles()) {
            if (!oldHandles.contains(handle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }
}
