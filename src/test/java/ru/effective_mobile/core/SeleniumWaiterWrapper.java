package ru.effective_mobile.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumWaiterWrapper {

    private final static Duration defaultDuration = Duration.ofSeconds(4);
    private WebDriver driver;

    public SeleniumWaiterWrapper(WebDriver driver) {
        this.driver = driver;
    }

    public void waitOpenPage(String url) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(webDriver -> webDriver.getCurrentUrl().contains(url));
    }

    public void waitClickableElementState(WebElement element) {
        waitClickableElementState(element,  defaultDuration);
    }

    public void waitClickableElementState(WebElement element, Duration duration) {
        WebDriverWait wait = new WebDriverWait(driver, duration);
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitDisplayedElementState(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, defaultDuration);
        wait.until(ExpectedConditions.visibilityOf(element));
    }
}
