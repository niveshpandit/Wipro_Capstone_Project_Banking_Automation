package tests;

import org.testng.annotations.Test;
import pages.TransferFundsPage;
import utilities.Basetest;

public class TransferFundsTest extends Basetest {

    @Test(priority = 5)
    public void testFundTransfer() {
    	test = extent.createTest("Fund Transfer Test")
    			;
        TransferFundsPage transferPage = new TransferFundsPage(fDriver());
        test.info("Navigating to Transfer Funds Page");
        transferPage.navigateToTransferFundsPage();
        transferPage.enterAmount("500");
        test.info("Entered transfer Amount");
        
        transferPage.selectFromAccount();
        test.info("Selected from account !");
        
        transferPage.selectToAccount(OpenAccountTest.newlyOpenedAccountId);
        test.info("selected to account");
        
        transferPage.submitTransfer();
        test.info("Submitted fund transfer");
        
        try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        String header = transferPage.getTransferConfirmationHeader();
        System.out.println("Transfer Header: " + header);
        assert header.equals("Transfer Complete!");

        String details = transferPage.getTransferDetailsText();
        test.pass("Transfer Confirmed !");
        System.out.println("Transfer Details: " + details);
        assert details.contains("500") && details.contains(OpenAccountTest.newlyOpenedAccountId);
    }
}