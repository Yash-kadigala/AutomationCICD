package org.example;

import abstractComponents.reUsable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class cartPage extends reUsable {

static WebDriver driver;
    public cartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".cartSection h3")
    List<WebElement> cartproducts;

    @FindBy(css = ".totalRow button")
    static
    WebElement checkoutEle;






    public Boolean verifyProductDisplayed(String productname) {
        Boolean match = cartproducts.stream().anyMatch(cartproduct -> cartproduct.getText().equalsIgnoreCase(productname));
        return match;
    }


    public static CheckoutPage checkOut() {
        checkoutEle.click();


         return new CheckoutPage(driver);
    }

}
