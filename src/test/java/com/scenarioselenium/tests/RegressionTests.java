package com.scenarioselenium.tests;

import com.scenarioselenium.base.BaseTest;
import com.scenarioselenium.hooks.ScreenshotOnFailure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import com.scenarioselenium.pages.HomePage;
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

        HomePage homePage = new LoginPage(driver)
                .open(cfg.baseUrl())
                .login(user, pass);

        assertThat(homePage.isLoaded())
                .as("Home page should be loaded after login")
                .isTrue();
    }
}
