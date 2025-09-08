package tests;

import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.Basetest;
import org.openqa.selenium.WebDriver;

public class LoginTest extends Basetest {

    @Test(priority = 2)
    public void testLogin() {
    	test = extent.createTest("User Login Test !");
        LoginPage loginPage = new LoginPage(fDriver());
        test.info("Navigating to login Page , using same window from register testclass !");
        loginPage.navigateToLoginPage();
        test.info("Loging with username : " + RegisterTest.registeredUsername);
        loginPage.login(RegisterTest.registeredUsername, RegisterTest.registeredPassword);
        System.out.println("Post Login Page Title: " + fDriver().getTitle() );
        test.pass("Login Successful , Page Title : " + fDriver().getTitle());
        assert fDriver().getTitle().contains("ParaBank");
    }
}