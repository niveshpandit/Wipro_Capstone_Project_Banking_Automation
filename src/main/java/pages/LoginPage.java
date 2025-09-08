package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;

    // Locators
    private By usernameField = By.xpath("//input[@name='username']");
    private By passwordField = By.xpath("//input[@name='password']");
    private By loginButton   = By.xpath("//input[@value='Log In']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        this.driver.manage().window().maximize();
    }

    // Actions
    public void navigateToLoginPage() {
        driver.get("http://parabank.parasoft.com/parabank/index.htm");
    }

    public void login(String username, String password) {
        WebElement user = driver.findElement(usernameField);
        WebElement pass = driver.findElement(passwordField);
       
        WebElement loginBtn = driver.findElement(loginButton);

        user.sendKeys(username);
        pass.sendKeys(password);
//        try {
//			Thread.sleep(10000);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
        loginBtn.click();
    }
    
    
    
}