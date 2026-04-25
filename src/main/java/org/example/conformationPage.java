package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class conformationPage {

WebDriver driver;
    public conformationPage(WebDriver driver) {
        super();
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

@FindBy(css = ".hero-primary")
static
WebElement confirmMessage;

public static String getyConformationMessage()
{

    return confirmMessage.getText();

}


}
