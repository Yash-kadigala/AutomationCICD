package org.example;

import abstractComponents.reUsable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

import java.util.List;

public class productCatlog extends reUsable {
    WebDriver driver;

    public productCatlog(WebDriver driver) {
        super(driver);

        this.driver = driver;

        PageFactory.initElements(driver, this);

    }

    //Page Factory
    @FindBy(css = ".mb-3")
    List<WebElement> products;

    @FindBy(css = ".ng-animating")
    WebElement spinner;

    @FindBy(css = ".mb-3")
    WebElement productsBy;

    @FindBy(css = "#toast-container")
    WebElement tostMessage;



    //By productsBy = By.cssSelector(".mb-3");

      By addCart = By.cssSelector(".card-body button:last-of-type");

      //By tostMessage = By.cssSelector("#toast-container");




    //By annieMating  =  By.cssSelector(".ng-animating");


    public List<WebElement> getproductlist() {

        waitforWebElementToAppear(productsBy);
        return products;
    }

    public WebElement getProductByname(String productname){

        WebElement prod = products.stream().filter(Product-> Product.findElement(By.cssSelector("b")).getText().
                equalsIgnoreCase(productname)).findFirst().orElse(null);
       return prod;
    }

    public void addproductToCart(String productname){

       WebElement prod = getProductByname(productname);

        prod.findElement(addCart).click();
        waitforWebElementToAppear(tostMessage);
        waitforElementToDisappear(spinner);


    }


}
