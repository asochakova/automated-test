package ru.effective_mobile.pages;

import org.openqa.selenium.WebDriver;
import ru.effective_mobile.core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class MainPage extends BasePage {

    @FindBy(id = "shopping_cart_container")
    private WebElement shoppingCart;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuBtn;

    public MainPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public MainPage checkUrl() {
        waiterWrapper.waitOpenPage("inventory");
        return this;
    }

    public MainPage checkMenuBtnDisplayed(){
        waiterWrapper.waitDisplayedElementState(menuBtn);
        return this;
    }

    public MainPage checkShoppingCartDisplayed(){
        Assert.assertTrue(shoppingCart.isDisplayed(), "shopping cart is not displayed");
        return this;
    }
}
