package abstractComponents;

import org.example.cartPage;
import org.example.orderPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class reUsable {
    static WebDriver driver;

    public reUsable(WebDriver driver)
    {

        this.driver = driver;
        PageFactory.initElements(driver, this);

    }




    public void waitforWebElementToAppear(WebElement findBy) {

        WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Wait.until(ExpectedConditions.visibilityOf(findBy));

    }




    @FindBy(css = "[routerlink*='cart']")
    static
    WebElement cartHeader;

    @FindBy(css = "[routerlink*='myorders']")

    WebElement oderHeader;

    public static cartPage goToCartPage()
    {
        cartHeader.click();

        cartPage cartpage = new cartPage(driver);
        return cartpage;
    }

    public orderPage goToOrderPage()
    {
        oderHeader.click();

        orderPage orderpage = new orderPage(driver);
        return orderpage;
    }


    public void waitforElementToDisappear(WebElement ele){

        WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Wait.until(ExpectedConditions.invisibilityOf((ele)));


    }



}