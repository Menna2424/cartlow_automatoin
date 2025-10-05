package org.example.algoriza.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.example.algoriza.utils.WaitUtils;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductPage {
    private WebDriver driver;
    private WaitUtils waitUtils;

    private By quantityIncreaseButton = By.xpath("//span[@aria-label='Increase Quantity']");
    private By addToCartButton = By.xpath("//button[contains(text(),'Add To Cart')]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void debugOptions(String sectionTitle) {
        By optionsLocator = By.xpath("//div[@id='pdp_configurable_section']//h2[text()='"
                + sectionTitle + "']/following-sibling::div//*[self::button or self::div or self::span]");

        List<WebElement> options = driver.findElements(optionsLocator);
        System.out.println("Options under " + sectionTitle + ":");
        for (WebElement opt : options) {
            System.out.println("-> [" + opt.getTagName() + "] " + opt.getText().trim());
        }
    }

    private void selectOption(String sectionTitle, String optionText) {
        By option = By.xpath("//div[@id='pdp_configurable_section']//h2[text()='"
                + sectionTitle + "']/following-sibling::div//*[self::button or self::div or self::span][normalize-space(text())='"
                + optionText + "']");

        WebElement element = waitUtils.waitForElementVisible(option);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

        waitUtils.waitForElementClickable(option);
        element.click();
    }

    public void selectCondition(String condition) {
        selectOption("Conditions", condition);
    }

    public void selectConnectivity(String connectivity) {
        selectOption("Connectivity", connectivity);
    }

    public void selectColor(String color) {
        selectOption("Color", color);
    }

    public void selectSize(String size) {
        selectOption("Size", size);
    }

    public void setQuantity(int quantity) {
        WebElement plusButton = waitUtils.waitForElementClickable(quantityIncreaseButton);

        for (int i = 1; i < quantity; i++) {
            plusButton.click();
        }
    }

    public void addToCart() throws InterruptedException {
        WebElement button = waitUtils.waitForElementVisible(addToCartButton);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);

        waitUtils.waitForElementClickable(addToCartButton);
        button.click();

        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        Thread.sleep(5000);
    }
}
