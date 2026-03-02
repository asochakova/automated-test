package ru.effective_mobile.core;

import org.openqa.selenium.WebDriver;

public class BasePage {

    protected WebDriver driver;
    protected SeleniumWaiterWrapper waiterWrapper;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        waiterWrapper = new SeleniumWaiterWrapper(driver);
    }
}
