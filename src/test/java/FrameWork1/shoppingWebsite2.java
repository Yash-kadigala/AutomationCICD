//package FrameWork1;
//
//import org.example.Pag;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//
//import java.time.Duration;
//import java.util.List;
//
//public class shoppingWebsite2 {
//
//  public static void main(String[] args) {
//
//      String productname = "ZARA COAT 3";
//
//      WebDriver driver = new ChromeDriver();
//
//      driver.get("https://rahulshettyacademy.com/client/#/auth/login");
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//
//        //Pag pag = new Pag(driver);
//
//        driver.findElement(By.id("userEmail")).sendKeys("Yash12@gmail.com");
//      driver.findElement(By.id("userPassword")).sendKeys("Yash@1998");
//        driver.findElement(By.id("login")).click();
//WebDriverWait Wait = new WebDriverWait(driver,Duration.ofSeconds(5));
//      Wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
//
//
//   List<WebElement> Products  =    driver.findElements(By.cssSelector(".mb-3"));
//
//      WebElement prod = Products.stream().filter(Product-> Product.findElement(By.cssSelector("b")).getText().
//              equalsIgnoreCase("ZARA COAT 3")).findFirst().orElse(null);
//
//      prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
//
//
//      Wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//      Wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
//
//        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
//
//        List<WebElement> cartproducts = driver.findElements(By.cssSelector(".cartSection h3"));
//
//     Boolean match =  cartproducts.stream().anyMatch(cartproduct-> cartproduct.getText().equalsIgnoreCase(productname));
//
//      Assert.assertTrue(match);
//
//      driver.findElement(By.cssSelector(".totalRow button")).click();
//
//      Actions a = new Actions(driver);
//
//      a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "India").build().perform();
//        Wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//        driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
//
//        driver.findElement(By.cssSelector(".action__submit")).click();
//
//        String confirmmessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
//
//        Assert.assertTrue(confirmmessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//  }
//
//
//
//
//
//
//
//
//}
