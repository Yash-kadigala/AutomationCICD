package org.example;

import abstractComponents.reUsable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class orderPage extends reUsable {

static WebDriver driver;
    public orderPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "tr td:nth-child(3)")
    List<WebElement> productsNames;

//    @FindBy(css = ".totalRow button")
//    static
//    WebElement checkoutEle;






    public Boolean verifyOrderDisplay(String productname) {
        Boolean match = productsNames.stream().anyMatch(cartproduct -> cartproduct.getText().equalsIgnoreCase(productname));
        return match;
    }






}
