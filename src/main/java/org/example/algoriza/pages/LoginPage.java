package org.example.algoriza.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.example.algoriza.utils.WaitUtils;

public class LoginPage {
    private WebDriver driver;
    private WaitUtils waitUtils;

    private By emailField = By.id("identifier");

    private By continueButton = By.xpath(" //*[@id=\"main\"]/div/div/div[2]/div/div/div/form/div[2]/button");


    private By passwordField = By.id("password");
    private By signInButton = By.xpath("//button[normalize-space()='Sign In']");


    //private By accountName = By.cssSelector(".account-name");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void enterEmail(String email) {
        waitUtils.waitForElementVisible(emailField).sendKeys(email);
    }

    public void clickContinue() {
        waitUtils.waitForElementClickable(continueButton);
        driver.findElement(continueButton).click();
    }

    public void enterPassword(String password) {
        waitUtils.waitForElementVisible(passwordField).sendKeys(password);
    }

    public void clickSignIn() {
        waitUtils.waitForElementClickable(signInButton);
        driver.findElement(signInButton).click();
    }

//    public boolean isLoginSuccessful() {
//        return waitUtils.waitForElementVisible(accountName).isDisplayed();
//    }
}
