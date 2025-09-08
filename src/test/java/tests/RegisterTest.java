package tests;

import org.testng.annotations.Test;
import pages.RegisterPage;
import utilities.Basetest;
import utilities.DataGenerator;


public class RegisterTest extends Basetest {
	
	public static String registeredUsername;
	public static String registeredPassword;
	

    @Test(priority = 1)
    public void testUserRegistration() {
    	test = extent.createTest("Register Test !");
        RegisterPage registerPage = new RegisterPage(fDriver());
        registerPage.navigateToRegisterPage();
        
        test.info("Navigating to Register Page");

        registeredUsername = DataGenerator.generateRandomUsername();
        registeredPassword = "SecurePass123";
        
        registerPage.fillRegistrationForm(
            "Nivesh", "Automation", "123 Test Street", "Jagadhri", "Haryana",
            "135003", "9876543210", "123-45-6789", registeredUsername, registeredPassword

        );

        test.info("Filling up registration Form ");

        registerPage.submitRegistration();
        
        test.info("Submiting Registration Form");
        // Optional: Validate registration success
        String title = fDriver().getTitle();
        System.out.println("Post-Registration Page Title: " + title);
//        assert title.contains("ParaBank | Customer Created");
        test.pass("REGISTRATION SUCCESSFULL !");
        registerPage.logout(); // logout after registration

    }
}