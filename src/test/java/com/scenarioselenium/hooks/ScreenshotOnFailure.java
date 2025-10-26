package com.scenarioselenium.hooks;

import io.qameta.allure.Attachment;
import org.junit.jupiter.api.extension.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotOnFailure implements AfterTestExecutionCallback {

    @Override
    public void afterTestExecution(ExtensionContext context) {
        Object testInstance = context.getRequiredTestInstance();
        try {
            WebDriver driver = (WebDriver) testInstance.getClass()
                    .getDeclaredField("driver")
                    .get(testInstance);

            if (context.getExecutionException().isPresent() && driver != null) {
                saveScreenshot(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
            }
        } catch (Exception e) {
            // Ignorar si no se puede capturar
        }
    }

    @Attachment(value = "Screenshot on failure", type = "image/png")
    public byte[] saveScreenshot(byte[] screenshot) {
        return screenshot;
    }
}
