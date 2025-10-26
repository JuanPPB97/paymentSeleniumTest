package com.scenarioselenium.pages;

import com.scenarioselenium.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;

    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    public LoginPage open(String baseUrl) {
        driver.get(baseUrl);
        return this;
    }
    public HomePage login(String user, String pass) {
        WaitUtils.waitVisible(driver, usernameField).sendKeys(user);
        driver.findElement(passwordField).sendKeys(pass);
        driver.findElement(loginButton).click();
        return new HomePage(driver);
    }

}
