package org.example;

import abstractComponents.reUsable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class landingPage extends reUsable {
    WebDriver driver;
    public landingPage (WebDriver driver) {

      super(driver);

        this.driver = driver;

        PageFactory.initElements(driver, this);

    }
    //WebElement userEmail = driver.findElement(By.id("userEmail"));

//Page Factory
    @FindBy(id ="userEmail")
    WebElement userEmail;

    @FindBy(id ="userPassword")
    WebElement password;

    @FindBy(id ="login")
    WebElement loginButton;
 public productCatlog loginApplication(String email, String pass) {

     userEmail.sendKeys(email);
     password.sendKeys(pass);
        loginButton.click();
     productCatlog productcatlog = new productCatlog(driver);
     return productcatlog;


 }
 public void goTo() {
     driver.get("https://rahulshettyacademy.com/client/#/auth/login");
 }






}
