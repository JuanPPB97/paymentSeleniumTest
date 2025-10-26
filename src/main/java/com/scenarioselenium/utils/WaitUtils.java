package com.scenarioselenium.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    private static final long DEFAULT_TIMEOUT = 10;

    private static WebDriverWait getWait(WebDriver driver, long seconds){
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public static WebElement waitVisible(WebDriver driver, By locator){
        return getWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitClickable(WebDriver driver, By locator){
        return getWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitUrlContains(WebDriver driver, String fragment){
        return getWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.urlContains(fragment));
    }

    public static boolean waitTittleContains(WebDriver driver, String fragment){
        return getWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.titleContains(fragment));
    }
}
