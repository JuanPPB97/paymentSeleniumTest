package com.scenarioselenium.base;

import com.scenarioselenium.config.TestConfig;
import com.scenarioselenium.driver.DriverFactory;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseTest {
    protected WebDriver driver;
    protected static TestConfig cfg;

    @BeforeAll
    void beforeAll(){
        cfg = ConfigFactory.create(TestConfig.class);
    }

@BeforeEach
    void setUp(){
        driver = DriverFactory.create(cfg.browser(), cfg.headless());
        driver.manage().deleteAllCookies();
    }

    //@AfterEach
    //void tearDown(){
    //    if (driver != null) driver.quit();
    //}
}