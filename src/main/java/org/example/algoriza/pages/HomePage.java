package org.example.algoriza.pages;

import org.openqa.selenium.*;
import org.example.algoriza.utils.WaitUtils;

public class HomePage {
    private WebDriver driver;
    private WaitUtils waitUtils;

    private By countryDropdown = By.xpath("//button[span[text()='UAE'] or span[text()='KSA'] or span[text()='INTL']]");
    private By uaeOption = By.xpath("//button[span[text()='UAE']]");


    By intlOption = By.xpath("//button[span[text()='INTL']]");
    private By accountIcon = By.xpath("//span[@aria-label='Profile Info']");
    private By signInButton = By.xpath("//a[normalize-space()='Sign In']");
    private By laptopsTab =By.cssSelector("a[title='Laptops']");
    private By smartwatchesTab =By.cssSelector("a[title='Smartwatches']");

    //private By dellProduct = By.xpath("//a[contains(text(),'Dell Latitude 7490')]");
    private By searchBox = By.name("query");
    private By searchButton = By.xpath("//*[@id=\"app\"]/header/div[2]/div/div[2]/form/div/div");
    private By firstSearchResult =    By.xpath("(//div[contains(@class,'lst_card')])[1]//img");

    private By cartTab = By.xpath("//span[@aria-label='Shopping Cart']");
    private By viewCartButton = By.xpath("//a[normalize-space()='View Cart']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void selectInternational() {
        waitUtils.waitForElementClickable(countryDropdown);
        driver.findElement(countryDropdown).click();

        waitUtils.waitForElementClickable(intlOption);
        driver.findElement(intlOption).click();
    }

    public void selectUAE() {

        waitUtils.waitForElementClickable(countryDropdown);
        driver.findElement(countryDropdown).click();

        waitUtils.waitForElementClickable(uaeOption);
        driver.findElement(uaeOption).click();

    }

    public void goToLogin() {
        waitUtils.waitForElementClickable(accountIcon);
        driver.findElement(accountIcon).click();

        waitUtils.waitForElementClickable(signInButton);
        driver.findElement(signInButton).click();
    }

    public void openLaptopsTab() {
        waitUtils.waitForElementClickable(laptopsTab);
        driver.findElement(laptopsTab).click();
    }

    public  void openSmartwatchesTab(){

        waitUtils.waitForElementClickable(smartwatchesTab);
        driver.findElement(smartwatchesTab).click();

    }


    public void searchForProduct(String productName) {
        WebElement search = waitUtils.waitForElementVisible(searchBox);
        search.clear();
        search.sendKeys(productName + Keys.ENTER);
    }


    public void selectFirstSearchResult() throws InterruptedException {
        Thread.sleep(3000);

        waitUtils.waitForElementClickable(firstSearchResult);
        driver.findElement(firstSearchResult).click();
    }

    public void openCartPage() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement cart = waitUtils.waitForElementClickable(cartTab);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", cart);

        cart.click();

        WebElement viewCart = waitUtils.waitForElementClickable(viewCartButton);
        viewCart.click();
    }






}
