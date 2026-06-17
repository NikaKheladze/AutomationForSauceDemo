package com.saucedemo.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.LoadPolicy;
import org.aeonbits.owner.Config.LoadType;
import org.aeonbits.owner.Config.Sources;
import org.aeonbits.owner.ConfigFactory;

@LoadPolicy(LoadType.MERGE)
@Sources({
        "system:properties",
        "classpath:config.properties"
})
public interface ConfigManager extends Config {

    static ConfigManager get() {
        return ConfigFactory.create(ConfigManager.class, System.getProperties());
    }

    @Key("base.url")
    @DefaultValue("https://www.saucedemo.com")
    String baseUrl();

    @Key("valid.username")
    @DefaultValue("standard_user")
    String validUsername();

    @Key("valid.password")
    @DefaultValue("secret_sauce")
    String validPassword();

    @Key("invalid.username")
    @DefaultValue("locked_out_user")
    String invalidUsername();

    @Key("invalid.password")
    @DefaultValue("wrong_password")
    String invalidPassword();

    @Key("browser")
    @DefaultValue("chrome")
    String browser();

    @Key("headless")
    @DefaultValue("false")
    boolean headless();

    @Key("implicit.wait")
    @DefaultValue("10")
    int implicitWait();

    @Key("explicit.wait")
    @DefaultValue("15")
    int explicitWait();

    @Key("page.load.timeout")
    @DefaultValue("30")
    int pageLoadTimeout();

    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();

    @Key("allure.results.dir")
    @DefaultValue("target/allure-results")
    String allureResultsDir();
}