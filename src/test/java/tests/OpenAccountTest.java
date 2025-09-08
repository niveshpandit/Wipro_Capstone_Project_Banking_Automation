package tests;

import org.testng.annotations.Test;
import pages.OpenAccountPage;
import utilities.Basetest;

public class OpenAccountTest extends Basetest {
	
	
	
    public static String newlyOpenedAccountId;

    @Test(priority = 4)
    public void testOpenNewSavingsAccount() {
    	test = extent.createTest("Open New Account test !");
    	
        OpenAccountPage accountPage = new OpenAccountPage(fDriver());
        accountPage.navigateToOpenAccountPage();
        test.info("Navigating to Open New Account Page ....");
//        System.out.println("Navigating to Open Account page...");

        accountPage.selectAccountType("SAVINGS");
        test.info("Selecting Account Type...");
//        System.out.println("Selecting account type...");

        accountPage.selectFromAccount();
        test.info("Selecting from account to transfer $0 ");
//        System.out.println("Selecting from account...");

        accountPage.submitOpenAccountForm();
        test.info("Submitted account creation form");
//        System.out.println("Submitting form...");

        try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        System.out.println("New Account Creation Page Title: " + fDriver().getTitle());

        String confirmation = accountPage.getConfirmationMessage();
        test.pass("Account creation confirmed : " + confirmation);
        System.out.println("Confirmation Message: " + confirmation);
        assert confirmation.equals("Account Opened!");
//      System.out.println("Submitting form...");


        newlyOpenedAccountId = accountPage.getNewAccountId();
        test.info("New Account ID:"  + newlyOpenedAccountId);
        System.out.println("New Account ID: " + newlyOpenedAccountId);
    }
}