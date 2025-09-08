package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoanPage {
    private WebDriver driver;

    // Locators
    private By requestLoanLink = By.linkText("Request Loan");
    private By loanAmount = By.id("amount");
    private By downPayment = By.id("downPayment");
    private By fromAccount = By.id("fromAccountId");
    private By applyButton = By.xpath("//input[@value='Apply Now']");
    private By confirmationMessage = By.xpath("//div[@id='rightPanel']/p");
    private By status = By.xpath("//td[@id='loanStatus']");
    private By deniemessage = By.xpath("//p[contains(text(),'sufficient funds')]");
    private By approvemessage = By.id("loanRequestApproved");
    

    public LoanPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickRequestLoanLink() {
        driver.findElement(requestLoanLink).click();
    }

    public void applyForLoan(String amount, String down) {
        driver.findElement(loanAmount).sendKeys(amount);
        driver.findElement(downPayment).sendKeys(down);
        driver.findElement(applyButton).click();
    }

    public String getLoanConfirmationMessage() {
    	String loanstatus = driver.findElement(status).getText();
    	
    	if(loanstatus.equals("Denied")) {
    		return driver.findElement(deniemessage).getText();
    	}else {
    		return driver.findElement(approvemessage).getText();
    	}
    	
    }
}