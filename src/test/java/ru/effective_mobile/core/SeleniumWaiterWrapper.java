package ru.effective_mobile.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumWaiterWrapper {

    private WebDriver driver;

    public SeleniumWaiterWrapper(WebDriver driver) {
        this.driver = driver;
    }

    public void waitClickableElementState(WebElement element) {
        waitClickableElementState(element,  Duration.ofSeconds(5));
    }

    public void waitClickableElementState(WebElement element, Duration duration) {
        WebDriverWait wait = new WebDriverWait(driver, duration);
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitDisplayedElementState(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
}
