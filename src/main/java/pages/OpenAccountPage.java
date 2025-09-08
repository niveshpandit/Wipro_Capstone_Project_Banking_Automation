package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenAccountPage {
    private WebDriver driver;

    // Locators
    private By openAccountLink = By.xpath("//a[normalize-space()='Open New Account']");
    private By accountTypeDropdown = By.id("type");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By openAccountButton = By.xpath("//input[@value='Open New Account']");
    private By confirmationText = By.xpath("//div[@id='openAccountResult']//h1[@class='title']");
    private By newAccountIdLink = By.id("newAccountId");

    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToOpenAccountPage() {
        driver.findElement(openAccountLink).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.visibilityOfElementLocated(accountTypeDropdown));

    }

    public void selectAccountType(String type) {
    	new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.elementToBeClickable(accountTypeDropdown));

        Select accountType = new Select(driver.findElement(accountTypeDropdown));
        accountType.selectByVisibleText(type); // "Savings"
    }

    public void selectFromAccount() {
    	  new WebDriverWait(driver, Duration.ofSeconds(10))
          .until(ExpectedConditions.elementToBeClickable(fromAccountDropdown));
        Select fromAccount = new Select(driver.findElement(fromAccountDropdown));
        fromAccount.selectByIndex(0); // Select first account
    }

    public void submitOpenAccountForm() {
    	new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.elementToBeClickable(openAccountButton));
        driver.findElement(openAccountButton).click();
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationText).getText();
    }

    public String getNewAccountId() {
        return driver.findElement(newAccountIdLink).getText();
    }
}