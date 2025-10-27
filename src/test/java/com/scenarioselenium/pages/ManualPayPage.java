package com.scenarioselenium.pages;

import com.scenarioselenium.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.UUID;

public class ManualPayPage {
    private final WebDriver driver;

    private final By pageTitle = By.xpath("//*[@id=\"page-content-wrapper\"]/div[1]/div[2]/div[1]/div[1]/nav[1]/ul[1]/li[1]/a[1]");
    private final By cardField = By.id("tarjeta");
    private final By monthField = By.id("mes");
    private final By yearField = By.id("anyo");
    private final By cvv2Field = By.id("cvv2");
    private final By amountField = By.id("importe");
    private final By descriptionField = By.id("descripcion");
    private final By idOperationField = By.id("numeroPedido");
    private final By payButton = By.xpath("//button[contains(@class,'btn-paygold')]");
    private final By confirmationTitle = By.id("detallesLabel");

    public ManualPayPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoaded() {
        return driver.findElement(pageTitle).isDisplayed();
    }

    public ManualPayPage enterCardData(String cardNumber, String month, String year, String cvv) {
        WaitUtils.waitVisible(driver, cardField).sendKeys(cardNumber);
        driver.findElement(monthField).sendKeys(month);
        driver.findElement(yearField).sendKeys(year);
        driver.findElement(cvv2Field).sendKeys(cvv);
        return this;
    }

    public ManualPayPage enterPaymentData(String amount, String description) {
        String idOperation = UUID.randomUUID().toString().substring(0,8);
        WaitUtils.waitVisible(driver, amountField).sendKeys(amount);
        driver.findElement(descriptionField).sendKeys(description);
        driver.findElement(idOperationField).sendKeys(idOperation);
        return this;
    }

    public ManualPayPage clickPayButton() {
        WaitUtils.waitClickable(driver, payButton).click();
        return this;
    }

    public String getConfirmationTitle() {
        return WaitUtils.waitVisible(driver, confirmationTitle).getText();
    }
}
