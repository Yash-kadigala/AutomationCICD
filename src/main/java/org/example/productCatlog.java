package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class landingPag {
    WebDriver driver;
    public landingPag(WebDriver driver) {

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
 public void loginApplication(String email, String pass) {

     userEmail.sendKeys(email);
     password.sendKeys(pass);
        loginButton.click();

 }
 public void goTo() {
     driver.get("https://rahulshettyacademy.com/client/#/auth/login");
 }






}
