package ru.effective_mobile.ui_tests;

import ru.effective_mobile.core.BaseTest;
import org.testng.annotations.Test;
import ru.effective_mobile.pages.LoginPage;
import ru.effective_mobile.constants.Users;

public class FailedLoginTest extends BaseTest {

    @Test
    public void incorrectPasswordTest() {
        new LoginPage(driver)
                .inputLogin(Users.STANDARD_USER)
                .inputPassword("notExist000")
                .clickLoginBtn()
                .checkErrorText("Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void lockedUserTest() {
        new LoginPage(driver)
                .inputLogin(Users.LOCKED_OUT_USER)
                .inputPassword(Users.PASSWORD)
                .clickLoginBtn()
                .checkErrorText("Epic sadface: Sorry, this user has been locked out.");
    }

    @Test
    public void doLoginWithEmptyFieldsTest() {
        new LoginPage(driver)
                .clickLoginBtn()
                .checkErrorText("Epic sadface: Username is required");
    }
}
