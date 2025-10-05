package org.example.algoriza.tests;

import org.example.algoriza.pages.HomePage;
import org.example.algoriza.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithValidUser() {
        HomePage home = new HomePage(driver);
        home.selectInternational();

        home.goToLogin();

        LoginPage login = new LoginPage(driver);
        login.enterEmail("mennaibrahiem24@gmail.com");
        login.clickContinue();
        login.enterPassword("Test@123");
        login.clickSignIn();

      //  Assert.assertTrue(login.isLoginSuccessful(), "Login should be successful");
    }
}
