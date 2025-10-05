package org.example.algoriza.tests;

import org.example.algoriza.pages.HomePage;
import org.example.algoriza.pages.ProductPage;
import org.testng.annotations.Test;

import static org.example.algoriza.tests.BaseTest.driver;

public class SmartwatchesTest extends BaseTest{

  @Test
   public void searchAndSelectDellLaptop() throws InterruptedException {

       HomePage home = new HomePage(driver);
       ProductPage product= new ProductPage(driver);

       home.openSmartwatchesTab();
       home.searchForProduct("Apple Watch Series 6 (40mm, GPS + Cellular) Gold Aluminum Case with Pink Sand Sport Band\n");
       home.selectFirstSearchResult();
      product.selectConnectivity("GPS");
      product.debugOptions("Color");

      product.selectColor("Silver");
      product.selectSize("44mm");
      product.setQuantity(2);
      product.addToCart();
   }

}
