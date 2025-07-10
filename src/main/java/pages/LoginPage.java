package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.testng.Assert;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private AppiumDriver<MobileElement> driver;
    private WebDriverWait wait;

    // Constructor
    public LoginPage(AppiumDriver<MobileElement> driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 15);
    }

    // Locators
    private By phoneField = By.xpath("(//android.widget.EditText)[1]");
    private By otpFirstBox = MobileBy.AndroidUIAutomator(
    	    "new UiSelector().className(\"android.view.ViewGroup\").index(3)"
    	);
 
    private By continueBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"CONTINUE\"]"); 

    // Actions
    public void enterPhoneNumber(String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneField)).sendKeys(phone);
    }
    public void enterOtp(String otp) {
        wait.until(ExpectedConditions.elementToBeClickable(otpFirstBox)).click();
        driver.getKeyboard().sendKeys(otp);
    }

    public void tapContinue() {
        try {
            driver.hideKeyboard();  // Keyboard might block the button
        } catch (Exception ignored) {
        }
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }
    public void clickProfile() {
        try {
            // Scroll to the Profile element (if it's inside a scrollable view)
            driver.findElement(MobileBy.AndroidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                "new UiSelector().description(\"Profile\"))"));

            // Wait for it to be clickable
            MobileElement profileElement = (MobileElement) wait.until(ExpectedConditions.elementToBeClickable(
                MobileBy.AccessibilityId("Profile")));

            // Click it
            profileElement.click();

        } catch (Exception e) {
            System.out.println("❌ Failed to click on Profile: " + e.getMessage());
        }
    }
    
    // scroll to buttom
    public void scrollToBottomCompletely() {
        try {
            int swipeCount = 0;
            int maxSwipes = 3;
            int previousY = driver.manage().window().getSize().getHeight();

            while (swipeCount < maxSwipes) {
                // Perform swipe up
                int screenHeight = driver.manage().window().getSize().getHeight();
                int screenWidth = driver.manage().window().getSize().getWidth();

                int startX = screenWidth / 2;
                int startY = (int) (screenHeight * 0.8);
                int endY = (int) (screenHeight * 0.2);

                new TouchAction<>(driver)
                    .press(PointOption.point(startX, startY))
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(800)))
                    .moveTo(PointOption.point(startX, endY))
                    .release()
                    .perform();

                Thread.sleep(1000); // let UI update

                // Optional: Check if end reached (by checking content height)
                // Or just count swipes
                swipeCount++;
            }

        } catch (Exception e) {
            System.out.println("❌ Scroll to bottom failed: " + e.getMessage());
        }
    }


    // click on logout button
    private By logout=By.xpath("//android.view.ViewGroup[@content-desc=\"Logout\"]");
    public void tapOnLogout() {
    	try {
    		wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
    	}catch (Exception ignored) {
    		
    	}
    }
    
 

    // Locator for the error message
    private By phoneError = By.xpath("//android.widget.TextView[@text='Enter a valid phone number']");

    public void assertInvalidPhoneNumberError() {
        String expectedError = "Enter a valid phone number";

        // Wait until the error is visible
        String actualText = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneError)).getText();

        // Assert the error
        Assert.assertEquals(actualText, expectedError, " Phone number error message mismatch");
    }
    
    // assert wrong otp 
 public void verifyOtpErrorMessage() {
    	
        try {
            By otpError = By.xpath("//android.widget.TextView[contains(@text, \"you've entered a wrong code\")]");

            WebDriverWait wait = new WebDriverWait(driver, 10);
            MobileElement errorElement = (MobileElement) wait.until(
                ExpectedConditions.visibilityOfElementLocated(otpError)
            );

            String actualText = errorElement.getText();
            String expectedText = "Sorry you've entered a wrong code, please try again";

            Assert.assertEquals(actualText, expectedText, "❌ OTP error message mismatch!");
            System.out.println("✅ OTP error message matched successfully.");
        } catch (Exception e) {
            System.out.println("❌ Error message not found or failed to assert: " + e.getMessage());
            Assert.fail("OTP error not visible or incorrect");
        }
    }

 // click on resend button
 
 private By clickotp=By.xpath("//android.view.ViewGroup[@content-desc=\"Resend OTP\"]/android.widget.TextView");
 public void clickOnResendButton() {
	    try {
	    	wait=new WebDriverWait(driver, 10);
	        wait.until(ExpectedConditions.elementToBeClickable(clickotp)).click();
	       
	    } catch (Exception e) {
	        System.out.println(" Resend OTP not found or not clickable: " + e.getMessage());
	        Assert.fail("Resend OTP button was not clickable or missing");
	    }
	}

}
