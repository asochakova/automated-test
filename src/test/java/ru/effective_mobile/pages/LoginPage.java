package ru.effective_mobile.pages;

import org.openqa.selenium.WebDriver;
import ru.effective_mobile.core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import ru.effective_mobile.constants.ProjectUrls;

import java.time.Duration;

public class LoginPage extends BasePage {

    @FindBy(id = "user-name")
    private WebElement loginInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginBtn;

    @FindBy(xpath = "//*[@data-test='error']")
    private WebElement errorElement;

    public LoginPage(WebDriver driver) {
        super(driver);
        driver.get(ProjectUrls.BASE_URL);
        PageFactory.initElements(driver, this);
    }

    public void doLogin(String login, String password) {
        inputLogin(login);
        inputPassword(password);
        clickLoginBtn();
    }

    public LoginPage  inputLogin(String login) {
        waiterWrapper.waitClickableElementState(loginInput);
        loginInput.sendKeys(login);
        return this;
    }

    public LoginPage inputPassword(String password) {
        waiterWrapper.waitClickableElementState(passwordInput);
        passwordInput.sendKeys(password);
        return this;
    }

    public LoginPage clickLoginBtn() {
        waiterWrapper.waitClickableElementState(loginBtn);
        loginBtn.click();
        return this;
    }

    public LoginPage checkErrorText(String errorText) {
        waiterWrapper.waitClickableElementState(errorElement);
        Assert.assertEquals(errorElement.getText(), errorText);
        return this;
    }
}
