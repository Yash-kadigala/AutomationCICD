package FrameWork1;

import org.example.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import testComponents.Retry;
import testComponents.baseTest;

import javax.swing.*;
import java.io.IOException;
import java.util.List;

public class ErrorValidations extends baseTest {
@Test(groups = {"ErrorHandling"})
    public void loginErrorValidation() throws InterruptedException, IOException {

    String productname = "ZARA COAT 3";


    landingPag landingpag = launchApplication();

     landingpag.loginApplication("Yash1@gail.com", "Yash@998");

     Assert.assertEquals("Incorrect email or password.",landingpag.getErrorMessage());

}

    @Test
    public void ProductErrorValidation() throws InterruptedException, IOException {

        String productname = "ZARA COAT 3";


        landingPag landingpag = launchApplication();

        productCatlog productcatlog = landingpag.loginApplication("Vikra.Marka@gmail.com", "Marka@1998");

        List<WebElement> products = productcatlog.getproductlist();
        productcatlog.addproductToCart(productname);
        cartPage cartpage = productCatlog.goToCartPage();

        Boolean match = cartpage.verifyProductDisplayed("ZARA COAT 33");
        Assert.assertFalse(match);




    }





}
