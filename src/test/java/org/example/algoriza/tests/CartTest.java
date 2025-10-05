package org.example.algoriza.tests;

import org.example.algoriza.pages.CartPage;
import org.example.algoriza.pages.HomePage;
import org.testng.annotations.Test;

import static org.example.algoriza.tests.BaseTest.driver;

public class CartTest {



    @Test
    public void removeLaptopFromCart() {
        System.out.println("START removing Laptop From Cart ");
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.openCartPage();
        cartPage.removeProduct("Dell Latitude 7490");
        System.out.println("laptop is removed");
        System.out.println("START proceed To Checkout ");
       // HomePage homePage = new HomePage(driver);
        //CartPage cartPage = new CartPage(driver);

        homePage.openCartPage();
        cartPage.clickCheckout();
        System.out.println("END proceed To Checkout ");
    }

//    @Test
//    public void proceedToCheckout() throws InterruptedException {
////        System.out.println("START proceed To Checkout ");
////        HomePage homePage = new HomePage(driver);
////        CartPage cartPage = new CartPage(driver);
////
////        homePage.openCartPage();
////        cartPage.clickCheckout();
////        System.out.println("END proceed To Checkout ");
//    }

}
