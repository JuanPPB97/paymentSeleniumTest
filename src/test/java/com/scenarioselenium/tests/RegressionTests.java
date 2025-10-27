package com.scenarioselenium.tests;

import com.scenarioselenium.base.BaseTest;
import com.scenarioselenium.hooks.ScreenshotOnFailure;
import com.scenarioselenium.pages.ManualPayPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import com.scenarioselenium.pages.LoginPage;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Regression Tests")
@Feature("Core Functionality")
@ExtendWith(ScreenshotOnFailure.class)
public class RegressionTests extends BaseTest {

    @Test
    void loginTest() {
        String user = cfg.appUsername();
        String pass = cfg.appPassword();
        String cardNumber = cfg.cardNumber();
        String cardExpMonth = cfg.cardExpMonth();
        String cardExpYear = cfg.cardExpYear();
        String cardCvv = cfg.cardCvv();

        ManualPayPage manualPayPage = new LoginPage(driver)
                .open(cfg.baseUrl())
                .login(user, pass)
                .clickManualOperation()
                .enterCardData(cardNumber, cardExpMonth, cardExpYear, cardCvv)
                .enterPaymentData("1.23","Payment test")
                .clickPayButton();

        assertThat(manualPayPage.getConfirmationTitle())
                .as("Resultado de la operación")
                .contains("Resultado");
    }
}
