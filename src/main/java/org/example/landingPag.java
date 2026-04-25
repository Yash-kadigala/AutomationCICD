package org.example;

import abstractComponents.reUsable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class landingPag extends reUsable {
    WebDriver driver;
    public landingPag(WebDriver driver) {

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

    //ng-tns-c4-3 toast-message ng-star-inserted

@FindBy(css= "[class*= 'toast-message']")
WebElement errorMessage;

    //  div[aria-label='Incorrect email or password.']
 public productCatlog loginApplication(String email, String pass) {

     userEmail.sendKeys(email);
     password.sendKeys(pass);
        loginButton.click();
     productCatlog productcatlog = new productCatlog(driver);
     return productcatlog;

 }

 public String getErrorMessage(){
     waitforWebElementToAppear(errorMessage);
    return errorMessage.getText();

 }

 public void goTo() {
     driver.get("https://rahulshettyacademy.com/client/#/auth/login");
 }






}
