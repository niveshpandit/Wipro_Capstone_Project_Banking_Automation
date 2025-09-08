package tests;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoanPage;
import pages.LoginPage;
import utilities.Basetest;
import utilities.ExcelUtils;

public class LoanTest extends Basetest {
	
	
	@DataProvider(name = "loanData")
	public static Object[][] getLoanData() throws IOException {
		Object[][] data =  ExcelUtils.getExcelData("S:/selenium/maven/mavenproject/parabank/src/resources/LoanData.xlsx", "LoanInputs");
		System.out.println("Rows loaded: " + data.length);
		return data;
	}
	
//	
//	public static double loanAmount = 100000;
//	public static double annualInterestRate = 2;
//	public static int tenureMonths = 12;
//
//	
	
	
    @Test(priority = 3, dataProvider = "loanData" , dataProviderClass = LoanTest.class ,dependsOnMethods = {"tests.LoginTest.testLogin"})
    public void testApplyForLoan(String loanAmount , String downPayment , String interestRate , String tenureMonths) {
        // Assuming login is already done and session is active
    	test = extent.createTest("Loan Application Test");
        LoanPage loanPage = new LoanPage(fDriver());
        test.info("Navigating to loan Page");
        loanPage.clickRequestLoanLink();
        test.info("Applying forloan with amount : " + loanAmount);
//        String amountStr = String.valueOf((int) loanAmount);
        String downPaymentStr = "5000";
        loanPage.applyForLoan(loanAmount , downPayment);
        
        test.pass("Loan Application Submitted Successfully ! ");
        
        try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        System.out.println("Post Loan Page Title: " + fDriver().getTitle());
        String confirmation = loanPage.getLoanConfirmationMessage();
        System.out.println("Loan Confirmation: " + confirmation);
    }
}