package com.scenarioselenium.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "classpath:config.properties"
})
public interface TestConfig extends Config {
    @Key("baseUrl") String baseUrl();
    @Key("headless") @DefaultValue("false") boolean headless();
    @Key("browser") @DefaultValue("chrome") String browser();

    @Key("APP_USERNAME") @DefaultValue("dummyUser") String appUsername();
    @Key("APP_PASSWORD") @DefaultValue("dummyPass") String appPassword();

    @Key("CARD_NUMBER") String cardNumber();
    @Key("CARD_EXP_MONTH") String cardExpMonth();
    @Key("CARD_EXP_YEAR") String cardExpYear();
    @Key("CARD_CVV") String cardCvv();

}