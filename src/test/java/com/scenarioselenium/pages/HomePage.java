package com.scenarioselenium.pages;

import com.scenarioselenium.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;

    private final By manualOperationButton = By.xpath("//*[@id=\"sidebar-wrapper\"]/ul[1]/div[2]/li[4]/a[1]");
    private final By pageTitle = By.tagName("h3");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoaded() {
        return driver.findElement(pageTitle).isDisplayed();
    }

    public ManualPayPage clickManualOperation() {
        WaitUtils.waitClickable(driver, manualOperationButton).click();
        return new ManualPayPage(driver);
    }
}
