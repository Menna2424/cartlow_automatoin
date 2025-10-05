package org.example.algoriza.tests;

import org.example.algoriza.pages.HomePage;
import org.example.algoriza.pages.ProductPage;
import org.testng.annotations.Test;

public class LaptopTest extends BaseTest {

    @Test
    public void searchAndSelectDellLaptop() throws InterruptedException {
        HomePage home = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);

        home.selectUAE();
        home.openLaptopsTab();
        home.searchForProduct("Dell Latitude 7490 Intel Core i7-8650U 14\" FHD Display, 16GB RAM, 512GB SSD, Windows 10 Pro\n");
        home.selectFirstSearchResult();
        productPage.addToCart();

    }
}
