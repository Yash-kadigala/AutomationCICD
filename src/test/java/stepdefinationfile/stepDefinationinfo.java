package stepdefinationfile;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import testComponents.baseTest;

import java.io.IOException;
import java.util.List;

public class stepDefinationinfo  extends baseTest {

    public landingPag landingpag;
    public productCatlog productcatlog;
    @Given("I landed on e-commerce website")
    public void iLandedOnECommerceWebsite() throws IOException {

        landingpag = launchApplication();

    }

    @Given("Logged in with username{} and {}")
    public void loggedInWithUsernameAnd(String username, String password)
    {
        productCatlog productcatlog = landingpag.loginApplication(username, password);



    }

    @When("add product {} to cart")
    public void addProductToCart(String productname) throws InterruptedException {

        List<WebElement> products = productcatlog.getproductlist();
        productcatlog.addproductToCart(productname);


    }

    @And("checkout {} and submit the order")
    public void checkoutAndSubmitTheOrder(String productname) throws InterruptedException {

        cartPage cartpage = productCatlog.goToCartPage();

        Boolean match = cartpage.verifyProductDisplayed(productname);
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.checkOut();
        checkoutPage.selectCountry("India");
        conformationPage conformationPage = checkoutPage.submitOrder();

    }

    @Then("{string} message is displayed on conformationpage")
    public void messageIsDisplayedOnConformationpage(String arg0)
    {
        String confirmmessage = conformationPage.getyConformationMessage();
        Assert.assertTrue(confirmmessage.equalsIgnoreCase("arg0"));
        driver.close();
    }

    @Then("{string} message is displayed")
    public void messageIsDisplayed(String message)
    {

    Assert.assertEquals(landingpag.getErrorMessage(),"message");
    driver.quit();
    }
}

