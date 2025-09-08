package utilities;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Basetest {
	
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
//    protected static WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;
    
    
    @BeforeTest
    @Parameters("browser")
    public void setUp(String browser) {
        WebDriver localDriver;

        switch (browser.toLowerCase()) {

            case "chrome" : 
                WebDriverManager.chromedriver().setup();
                localDriver = new ChromeDriver();
                break;
            
            case "firefox" :
                WebDriverManager.firefoxdriver().setup();
                localDriver = new FirefoxDriver();
            break;
   
            default : throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.set(localDriver);
        fDriver().manage().window().maximize();
        fDriver().get("https://parabank.parasoft.com/");
    }
    
    public WebDriver fDriver() {
        return driver.get();
    }
    
    @AfterTest
    public void tearDown() {
        if (fDriver() != null) {
            fDriver().quit();
            driver.remove();
        }
    }
    
    
    
    
    
    
    @BeforeSuite
    public void setupExtent() {
    	extent = ExtentManager.createInstance();
    }
    
    @AfterSuite
    public void flushReport() {
    	extent.flush(); // Generates the HTML report
    }
    
    
}
