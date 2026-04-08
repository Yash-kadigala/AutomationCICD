package FrameWork1;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import testComponents.baseTest;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class shoppingWebsite extends baseTest {
@Test
    public void submitOrder() throws InterruptedException, IOException {

    String productname = "ZARA COAT 3";


    landingPag landingpag = launchApplication();

    productCatlog productcatlog = landingpag.loginApplication("Yash12@gmail.com", "Yash@1998");

    List<WebElement> products = productcatlog.getproductlist();
    productcatlog.addproductToCart(productname);
    cartPage cartpage = productCatlog.goToCartPage();

    Boolean match = cartpage.verifyProductDisplayed(productname);
    Assert.assertTrue(match);
    CheckoutPage checkoutPage = cartPage.checkOut();
    checkoutPage.selectCountry("India");
    conformationPage conformationPage = checkoutPage.submitOrder();
    String confirmmessage = conformationPage.getyConformationMessage();
    Assert.assertTrue(confirmmessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));



}




}
