package org.example.algoriza.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.example.algoriza.utils.WaitUtils;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {
    private WebDriver driver;
    private WaitUtils waitUtils;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void removeProduct(String productName) {
        By productRow = By.xpath("//p[contains(normalize-space(),'" + productName + "')]/ancestor::div[contains(@class,'main-1')]");
        By removeButton = By.xpath("//p[contains(normalize-space(),'" + productName + "')]/ancestor::div[contains(@class,'main-1')]//span[normalize-space()='Remove']");

        WebElement row = waitUtils.waitForElementVisible(productRow);
        WebElement remove = waitUtils.waitForElementClickable(removeButton);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", remove);
        remove.click();


        By agreeButton = By.xpath("//button[normalize-space()='Agree']");
        WebElement agree = waitUtils.waitForElementClickable(agreeButton);
        agree.click();

        waitUtils.waitForElementInvisible(productRow);

        boolean stillExists = driver.findElements(productRow).size() > 0;
        if (stillExists) {
            throw new RuntimeException(" Product [" + productName + "] still exists after removal!");
        }

        System.out.println("Product [" + productName + "] removed successfully after confirmation.");
    }


    public void clickCheckout() {
        // By checkoutLocator = By.xpath("//a[contains(@class,'primary-button') and normalize-space()='Checkout']");
        //By checkoutLocator = By.cssSelector("a[href*='checkout/onepage']");
        // By checkoutLocator =By.xpath("//a[normalize-space()='Checkout']");
        By checkoutLocator = By.cssSelector(".primary-button.place-self-end");

        List<WebElement> checkouts = driver.findElements(checkoutLocator);
        System.out.println("Found checkout buttons: " + checkouts.size());

     /*   if (checkouts.isEmpty()) {
            throw new RuntimeException(" No Checkout button found.");
        }

        WebElement visibleCheckout = null;
        for (WebElement btn : checkouts) {
            if (btn.isDisplayed()) {
                visibleCheckout = btn;
                break;
            }
        }

        if (visibleCheckout == null) {
            throw new RuntimeException(" Checkout button exists but is not visible");
        }

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", visibleCheckout);

        System.out.println(" Checkout button text: " + visibleCheckout.getText());

        try {

      */
        waitUtils.waitForElementClickable(checkoutLocator);
        driver.findElement(checkoutLocator).click();
        /* catch (StaleElementReferenceException sere) {
            System.out.println("Stale element, retrying fresh find");
            WebElement retry = waitUtils.waitForElementClickable(checkoutLocator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", retry);
        } catch (Exception e) {
            System.out.println(" Normal click failed");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", visibleCheckout);
        }
        */

        System.out.println(" Checkout button clicked successfully!");
    }
}


