package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class TransferFundsPage {
    private WebDriver driver;

    // Locators
    private By transferFundsLink = By.xpath("//a[normalize-space()='Transfer Funds']");
    private By amountField = By.id("amount");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By toAccountDropdown = By.id("toAccountId");
    private By transferButton = By.xpath("//input[@value='Transfer']");
    private By transferCompleteHeader = By.xpath("//h1[normalize-space()='Transfer Complete!']");
    private By transferDetailsText = By.xpath("//div[@id='showResult']//p[1]");

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToTransferFundsPage() {
        driver.findElement(transferFundsLink).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOfElementLocated(amountField));
    }

    public void enterAmount(String amount) {
        driver.findElement(amountField).clear();
        driver.findElement(amountField).sendKeys(amount);
    }

    public void selectFromAccount() {
        Select fromAccount = new Select(driver.findElement(fromAccountDropdown));
        fromAccount.selectByIndex(0); // First account
    }

    public void selectToAccount(String accountId) {
        Select toAccount = new Select(driver.findElement(toAccountDropdown));
        toAccount.selectByVisibleText(accountId); // Use account ID from OpenAccountTest
    }

    public void submitTransfer() {
        driver.findElement(transferButton).click();
    }

    public String getTransferConfirmationHeader() {
        return driver.findElement(transferCompleteHeader).getText();
    }

    public String getTransferDetailsText() {
        return driver.findElement(transferDetailsText).getText();
    }
}