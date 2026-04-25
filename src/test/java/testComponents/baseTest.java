package testComponents;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.example.landingPag;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class baseTest {
    public WebDriver driver;
    public landingPag landingpag;

    public WebDriver initializeDriver() throws IOException {



        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\org\\example\\Resources\\globalData\\global.properties");
        prop.load(fis);

        String browser =   System.getProperty("browser") != null ? System.getProperty("browser"): prop.getProperty("browser");
       // prop.getProperty("browser");

        if (browser.contains("chrome")) {


            driver = new ChromeDriver();
            if(browser.contains("headless")) {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("headless");
                driver = new ChromeDriver(options);
                driver.manage().window().setSize(new Dimension(1440,900));
            }
        } else if (browser.equalsIgnoreCase("firefox")) {

            System.getProperty("webdriver.gecko,driver","C:\\Program Files\\Drivers\\geckodriver.exe");

            driver = new FirefoxDriver();

        } else if (browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;

    }

    public List<HashMap<String, String>> jsonDataToMap(String filePath) throws IOException {

        //read json to string
        String jsonContent = FileUtils.readFileToString(new File(filePath),
                StandardCharsets.UTF_8);

        //String to Hashmap jackson databind

        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
        });

        return data;


    }

    public String TakeScreenShot(String testCaseName, WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        // Correct way to build path
        String filePath = System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
        File file = new File(filePath);

        FileUtils.copyFile(source, file);
        return filePath;
    }




@BeforeClass(alwaysRun = true)
    public landingPag launchApplication() throws IOException {
        driver = initializeDriver();
    landingpag = new landingPag(driver);
        landingpag.goTo();
        return landingpag;


    }

@AfterClass(alwaysRun = true)
    public void tearDown(){

        driver.close();

    }


}