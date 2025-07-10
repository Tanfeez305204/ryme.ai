package test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DriverSetup;

public class LoginTest {

    private AppiumDriver<MobileElement> driver;
    private LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        driver = DriverSetup.getDriver(); 
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 2)
    public void testValidLogin() {
        loginPage.enterPhoneNumber("9999999999");
        loginPage.tapContinue();
        loginPage.enterOtp("999999");
        loginPage.clickProfile();
        loginPage.scrollToBottomCompletely();
        loginPage.tapOnLogout();

       
    }
    // validate login with wrong phone number
    @Test(priority = 4)
    public void validateLoginWithWrongPhone() {
    	loginPage.enterPhoneNumber("1234567890");
		loginPage.assertInvalidPhoneNumberError();
	}
    
    // Validate Login  with wrong otp
    @Test(priority = 3)
    public void validateWithWrongOtp() {
    	loginPage.enterPhoneNumber("9999999999");
    	loginPage.tapContinue();
    	loginPage.enterOtp("888888");
    	loginPage.verifyOtpErrorMessage();
    }

    @Test(priority = 1)
    public void validateResendOtp()throws InterruptedException {
    	loginPage.enterPhoneNumber("9999999999");
    	loginPage.tapContinue();
    	Thread.sleep(35000);
    	loginPage.clickOnResendButton();
    }
    
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            //driver.quit();
        }
    }
}
