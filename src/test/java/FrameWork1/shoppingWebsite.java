package FrameWork1;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import testComponents.Retry;
import testComponents.baseTest;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class shoppingWebsite extends baseTest {
    String productname = "ZARA COAT 3";


    @Test(dataProvider = "getData", groups = {"purchase"},retryAnalyzer = Retry.class)
    public void submitOrder(HashMap<String, String> input) throws InterruptedException, IOException {


        landingPag landingpag = launchApplication();

        productCatlog productcatlog = landingpag.loginApplication(input.get("email"), (input.get("password")));

        List<WebElement> products = productcatlog.getproductlist();
        productcatlog.addproductToCart(input.get("productname"));

        cartPage cartpage = productCatlog.goToCartPage();

        Boolean match = cartpage.verifyProductDisplayed(input.get("productname"));
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.checkOut();
        checkoutPage.selectCountry("India");
        conformationPage conformationPage = checkoutPage.submitOrder();
        String confirmmessage = conformationPage.getyConformationMessage();
        Assert.assertTrue(confirmmessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));


    }

    @Test(dependsOnMethods = {"submitOrder"},retryAnalyzer = Retry.class)
    public void orderHistoryTest() {

        productCatlog productcatlog = landingpag.loginApplication("Yash12@gmail.com", "Yash@1998");
        orderPage orderpage = productcatlog.goToOrderPage();
        Assert.assertTrue(orderpage.verifyOrderDisplay(productname));

    }

    @DataProvider
    public Object[][] getData() throws IOException {


        //Method3
        List<HashMap<String, String>> data = jsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\Data\\data\\Purchase\\purschase.json");
        return new Object[][]  { { data.get(0) }, {  data.get(1) } };

    }


//Method1
    // return new Object[][] {{"Yash12@gmail.com", "Yash@1998", "ZARA COAT 3"}, {"Vikra.Marka@gmail.com", "Marka@1998", "ZARA COAT 3"}};
    // return new Object[][] { {map}, {map1} };

    //Method2
//        HashMap<String, String> map = new HashMap<String, String>();
//        map.put("email","Yash12@gmail.com");
//        map.put("password","Yash@1998");
//        map.put("productname","ZARA COAT 3");
//
//        HashMap<String, String> map1 = new HashMap<String, String>();
//        map1.put("email","Vikra.Marka@gmail.com");
//        map1.put("password","Marka@1998");
//        map1.put("productname","ADIDAS ORIGINAL");
    //return new Object[][] { {map}, {map1} };


}






