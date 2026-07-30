package com.ecommerce.base;

import org.openqa.selenium.WebDriver;

import com.ecommerce.utils.ConfigReader;

public class BrowserSetup {

    private WebDriver driver;

    public void openBrowser() {

        ConfigReader config = new ConfigReader();

        String browser = config.getProperty("browser");

        System.out.println("Browser = " + browser);

        driver = DriverFactory.getDriver(browser);

        driver.get(config.getProperty("url"));
    }
    public WebDriver getDriver() {
        return driver;
    }

    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }
    }
}