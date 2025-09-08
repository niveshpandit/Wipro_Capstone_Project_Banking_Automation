package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EmiCalculatorPage {
    private WebDriver driver;

    // Locators
    private By loanAmountField = By.id("loanamount");
    private By interestRateField = By.id("loaninterest");
    private By tenureField = By.id("loanterm");
    private By calculate = By.xpath("//input[@id='calculator']");
    private By emiField = By.xpath("//input[@id='emi']");

    public EmiCalculatorPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openCalculator() {
        driver.get("https://proleed.academy/exercises/selenium/emi-calculator-for-home-loan.php");
    }

    public void enterLoanDetails(String amount, String rate, String tenure) {
        driver.findElement(loanAmountField).clear();
        driver.findElement(loanAmountField).sendKeys(amount);

        driver.findElement(interestRateField).clear();
        driver.findElement(interestRateField).sendKeys(rate);

        driver.findElement(tenureField).clear();
        driver.findElement(tenureField).sendKeys(tenure);

        driver.findElement(calculate).submit(); // triggers calculation
    }

    public String getCalculatedEmi() {
        return driver.findElement(emiField).getAttribute("value");
    }
}

/*
 * //a[normalize-space()='Open New Account']
 * //select[@id='type']
 * //select[@id='fromAccountId']
 * //input[@value='Open New Account']
 * //p[normalize-space()='Congratulations, your account is now open.']
 * //a[@id='newAccountId']
 * //a[normalize-space()='Transfer Funds']
 * //input[@id='amount']
 * //select[@id='fromAccountId']
 * //select[@id='toAccountId']
 * //input[@value='Transfer']
 * //h1[normalize-space()='Transfer Complete!']
 * //div[@id='showResult']//p[1]
 * 
 * 
 * */




