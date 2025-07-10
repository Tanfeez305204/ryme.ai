package test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.Onboarding;
import utils.DriverSetup;
import utils.dbmanage;

public class OnboardingTest {

    private AppiumDriver<MobileElement> driver;
    private LoginPage loginPage;
    private Onboarding onb;
    
    @BeforeMethod
    public void cleanTestUserAndSetup() {
        dbmanage.deleteUser("+918888888888");  
        driver = DriverSetup.getDriver();
        loginPage = new LoginPage(driver);
        onb = new Onboarding(driver);
    	 loginPage.enterPhoneNumber("8888888888");
         loginPage.tapContinue();
         loginPage.enterOtp("888888");
        
    }



    @Test
    public void validateProfileOnboardingPage() {
   
       onb.isProfileScreenVisible();
       onb.selectGender("Male");
       onb.enterName("Tanfeez");
       onb.enterEmail("tanfeez@ryme.ai");
       onb.selectLocation("Mumbai");
       onb.clickNext();
       onb.clickSkip();
       onb.clickSkip();
    }
    
    @Test
    public void validateNextButtonVisibilityWithoutRequiredField() {
    	Assert.assertFalse(onb.isNextEnabled(),"Next Button must be disable");
        onb.clickSkip();
        onb.clickSkip();
    }
    @Test
    public void validateInvalidNameError() {
    	onb.enterName("1");
        onb.tapoutside();
    	String actualtext="Name can only contain alphabets, spaces, and dots";
    	String expectedtext=onb.getNameError();
    	Assert.assertEquals(actualtext, expectedtext,"Error message not accurate");
        onb.clickSkip();
        onb.clickSkip();
    }
    @Test
    public void validateShortNameError() {
    	//shouldLogout=true;
        onb.enterName("A"); 
        onb.tapoutside(); 

        String expected = "Name must be at least 2 character";
        String actual = onb.getNameError();

        Assert.assertEquals(actual, expected, "Name error message not matched");
        onb.clickSkip();
        onb.clickSkip();
    }

    @Test
    public void validateInvalidEmailError() {
    	//shouldLogout=true;
        onb.enterEmail("abc"); 
        onb.tapoutside();      

        String expected = "Enter a valid email";
        String actual = onb.getEmailError();
        Assert.assertEquals(actual, expected, "mail error message not matched");
        onb.clickSkip();
        onb.clickSkip();
        
    }
    
    @Test
    public void validateIndustryselection() throws InterruptedException {
    	onb.clickSkip();
    	onb.selectIndustriesUsingSearch("Fashion","Lifestyle","Gaming");
    	onb.clickSkip();
    
    }
    @Test
    public void validateIndustriesCanBeSelectedUptoFiveOnly() {
        onb.clickSkip();

        // Select 5 industries
        onb.selectIndustriesUsingSearch("Fashion", "Education", "Business", "Finance", "Lifestyle");
        onb.tapoutside();
        boolean disable=onb.isIndustryOptionDisabled("Music");

        Assert.assertTrue(disable, "6th industry option should be disabled after selecting 5 industries.");   
        onb.clickSkip();
    }

    @Test
    public void validateContentLanguagesSelection() {
    	onb.clickSkip();
    	onb.selectContentLanguagesUsingSearch("Telugu","Marathi","Hindi");
    	onb.clickSkip();
    }
    
    @Test
    public void validateContentLangCanSelectuptoThreeOnly() {
    	onb.clickSkip();
    	onb.selectContentLanguagesUsingSearch("Telugu","Hindi","English");
    	boolean disable=onb.isContentLanguagesOptionDisabled("Marathi");
    	 Assert.assertTrue(disable, "4th content language option should be disabled after selecting 3 content languages.");
    	 onb.clickSkip();
    }
    @Test
    public void ValidatBasePricePerReel() {
    	onb.clickSkip();
    	onb.enterBasepricePerReel("500");
    	onb.clickSkip();
    }
    
    @Test
    public void validateCollabSelection() {
    	onb.clickSkip();
    	onb.selectBrandCollaborationExperience("0-10");
    	onb.clickSkip();
    }
    
    //validate collaboration page using all required value
    @Test
    public void validateCollabNextScreenWithRequirefield() {
    	onb.clickSkip();
    	onb.selectContentLanguagesUsingSearch("Hindi");
    	onb.enterBasepricePerReel("1000");
    	onb.clickNext();
    	onb.clickSkip();
   
    }
    //validate collab screen with all values
    @Test
    public void validatewithAllValue() {
    	onb.clickSkip();
    	onb.selectContentLanguagesUsingSearch("Hindi");
    	onb.selectIndustriesUsingSearch("Fashion");
    	onb.selectBrandCollaborationExperience("0-10");
    	onb.enterBasepricePerReel("1000");
    	onb.clickNext();
    	onb.clickSkip();
    	 
    }
    //validate complete onboarding
    @Test
    public void validateCompleteOnboardingprocess() {
    	onb.enterName("Tanfeez");
    	onb.enterEmail("abc@ryme.ai");
    	onb.selectGender("Female");
    	onb.selectLocation("Delhi");
    	onb.clickNext();
    	onb.selectContentLanguagesUsingSearch("English");
    	onb.selectIndustriesUsingSearch("Music");
    	onb.selectBrandCollaborationExperience("0-10");
    	onb.enterBasepricePerReel("5000");
    	onb.clickNext();
    	onb.clickSkip();
    }
    
    @AfterMethod   
    public void tearDown() {
    	int skipAttempts = 0;
    	int maxSkips = 3;

    	while (!onb.isHomeScreenVisible() && skipAttempts < maxSkips) {
    	    onb.clickSkip();
    	    skipAttempts++;
    	}

    	// After skipping (or if already visible), proceed to click profile and scroll to logout
    	if (onb.isHomeScreenVisible()) {
    	    onb.clickProfilecta();
    	    onb.scrollToLogout();
    	} else {
    	    System.out.println("Home screen not visible even after skipping.");
    	}

        if (driver != null) {
            driver.quit();  
        }
    }
    
}
