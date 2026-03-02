package ru.effective_mobile.ui_tests;

import ru.effective_mobile.core.BaseTest;
import org.testng.annotations.Test;
import ru.effective_mobile.pages.LoginPage;
import ru.effective_mobile.pages.MainPage;
import ru.effective_mobile.constants.Users;

public class SuccessfulLoginTest extends BaseTest {

    @Test
    public void successfulLoginTest() {
        new LoginPage(driver)
                .doLogin(Users.STANDARD_USER, Users.PASSWORD);
        new MainPage(driver)
                .checkUrl()
                .checkShoppingCartDisplayed()
                .checkMenuBtnDisplayed();
        System.out.println();
    }

    @Test
    public void doLoginPerformanceGlitchUserTest() {
        new LoginPage(driver)
                .doLogin(Users.PERFORMANCE_GLITCH_USER, Users.PASSWORD);
        new MainPage(driver)
                .checkUrl()
                .checkShoppingCartDisplayed()
                .checkMenuBtnDisplayed();
        System.out.println();
    }
}
