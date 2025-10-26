package com.scenarioselenium.pages;

import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoaded() {
        return driver.getTitle() != null && !driver.getTitle().isEmpty();
    }
}
