package tests;

import org.testng.annotations.Test;
import pages.EmiCalculatorPage;
import utilities.Basetest;

public class EmiCalculatorTest extends Basetest {
//	double principal = LoanTest.loanAmount;
//	double annualRate = LoanTest.annualInterestRate;
//	int tenureMonths = LoanTest.tenureMonths;

    @Test(priority = 6 , dataProvider = "loanData" , dataProviderClass = utilities.DataProviders.class)
    public void testEmiCalculationFor12Months(String loanAmount , String downPayment , String interestRate , String tenureMonths) {
    	
    	double principal = Double.parseDouble(loanAmount);
    	double annualRate = Double.parseDouble(interestRate);
    	int tenure = (int) Double.parseDouble(tenureMonths);
    	
    	
    	test = extent.createTest("EMI calculaion Test");
    	
        EmiCalculatorPage emiPage = new EmiCalculatorPage(fDriver());
        emiPage.openCalculator();
        emiPage.enterLoanDetails(loanAmount , interestRate , tenureMonths);

        test.info("Entered Loan Details");
        
        String actualEmiStr = emiPage.getCalculatedEmi();
        double actualEmi = Double.parseDouble(actualEmiStr);

//        double principal = 100000;
//        double annualRate = 2;
//        int Tenure = Integer.parseInt(tenureMonths);
        
        double monthlyRate = annualRate / 12 / 100;

        double expectedEmi = (principal * monthlyRate * Math.pow(1 + monthlyRate, tenure)) /
                             (Math.pow(1 + monthlyRate, tenure) - 1);

        test.info("Expected EMI" + Math.round(expectedEmi));
        test.info("Actual EMI from UI " + actualEmi);
        
        System.out.println("Expected EMI: " + Math.round(expectedEmi));
        System.out.println("Actual EMI from UI: " + actualEmi);

        assert Math.round(expectedEmi) == Math.round(actualEmi) :
            "EMI mismatch! Expected: " + Math.round(expectedEmi) + ", Actual: " + Math.round(actualEmi);
    
    
        test.pass("EMI calculation matched expected value");
        
    }
    	
}