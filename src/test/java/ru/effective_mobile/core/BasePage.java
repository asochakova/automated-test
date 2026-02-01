package ru.effective_mobile.core;

import org.openqa.selenium.WebDriver;

public class BasePage {

    protected static WebDriver driver;
    protected static SeleniumWaiterWrapper waiterWrapper;

    public static void setConfig(WebDriver webDriver) {
        driver = webDriver;
        waiterWrapper = new SeleniumWaiterWrapper(driver);
    }
}
