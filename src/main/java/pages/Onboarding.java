package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.appium.java_client.android.AndroidDriver;


public class Onboarding {
    private AppiumDriver<MobileElement> driver;
    private WebDriverWait wait;

    // Constructor
    public Onboarding(AppiumDriver<MobileElement> driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 15);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    private By profileScreenText = By.xpath("//android.widget.TextView[@text='Complete your profile, this will be visible to brands']");

    public boolean isProfileScreenVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(profileScreenText)).isDisplayed();
        } catch (Exception e) {
            System.out.println("Profile screen not visible: " + e.getMessage());
            return false;
        }
    }

    @AndroidFindBy(xpath = "//android.widget.EditText[@text='Enter your name']")
    private MobileElement nameField;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text='Enter your email']")
    private MobileElement emailField;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select']")
    private MobileElement genderDropdown;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Location']")
    private MobileElement locationDropdown;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Next']")
    private MobileElement nextButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Skip']")
    private MobileElement skipButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Name can only contain alphabets, spaces, and dots')]")
    private MobileElement nameError;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'email') or contains(@text,'Email')]")
    private MobileElement emailError;

    public void enterName(String name) {
        wait.until(ExpectedConditions.visibilityOf(nameField));
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailField));
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void selectGender(String gender) {
        wait.until(ExpectedConditions.elementToBeClickable(genderDropdown)).click();
        By genderOption = By.xpath("//android.widget.TextView[@text='" + gender + "']");
        wait.until(ExpectedConditions.elementToBeClickable(genderOption)).click();
    }
// select location
    public void selectLocation(String location) {
        wait.until(ExpectedConditions.elementToBeClickable(locationDropdown)).click();

        // Wait for and enter location in input field
        By searchBox = By.xpath("//android.widget.EditText[@text='Search location...']");
        wait.until(ExpectedConditions.presenceOfElementLocated(searchBox));
        driver.findElement(searchBox).sendKeys(location);

        // Wait for location to be clickable and click
        By locationOption = By.xpath("//android.widget.TextView[@text='" + location + "']");
        wait.until(ExpectedConditions.elementToBeClickable(locationOption)).click();
    }

    public boolean isNextEnabled() {
        wait.until(ExpectedConditions.visibilityOf(nextButton));
        String clickableAttr = nextButton.getAttribute("clickable");
        return clickableAttr != null && clickableAttr.equalsIgnoreCase("true");
    }


    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }

    public void clickSkip() {
        wait.until(ExpectedConditions.elementToBeClickable(skipButton)).click();
    }

    public String getNameError() {
        wait.until(ExpectedConditions.visibilityOf(nameError));
        return nameError.getText();
    }

    public String getEmailError() {
        wait.until(ExpectedConditions.visibilityOf(emailError));
        return emailError.getText();
    }
    
    public void clickProfilecta() {
    	By profileoption = By.xpath("//android.widget.TextView[@text='Profile']");
        wait.until(ExpectedConditions.elementToBeClickable(profileoption)).click();
    }
    
    
    private By logout=By.xpath("//android.view.ViewGroup[@content-desc=\"Logout\"]");
    public void tapOnLogout() {
    	try {
    		wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
    	}catch (Exception ignored) {
    		
    	}
    }

    public void scrollToLogout() {
        try {
            MobileElement logoutElement = ((AndroidDriver<MobileElement>) driver)
                .findElementByAndroidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                    "new UiSelector().text(\"Logout\"))"
                );
            logoutElement.click();
            System.out.println("Logout found and clicked.");
        } catch (Exception e) {
            System.out.println("Failed to scroll to Logout: " + e.getMessage());
        }
    }

    public boolean isHomeScreenVisible() {
        try {
            
            By homeIdentifier = By.xpath("//android.widget.TextView[@text='Home']");
            
            MobileElement ele = (MobileElement) wait.until(ExpectedConditions.visibilityOfElementLocated(homeIdentifier));
            return ele.isDisplayed();
        } catch (Exception e) {
            System.out.println("Home screen not visible: " + e.getMessage());
            return false;
        }
    }

    
    public void tapoutside() {
        try {
            // Coordinates: Somewhere on white background
            Dimension size = driver.manage().window().getSize();
            int x = size.width / 2;
            int y = (int) (size.height * 0.05); // Top 5% area, generally empty

            new TouchAction<>(driver)
                .tap(PointOption.point(x, y))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                .perform();

            System.out.println("✅ Tapped outside successfully.");
        } catch (Exception e) {
            System.out.println("Failed to tap outside: " + e.getMessage());
        }
    }
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select content language(s)']")
    private MobileElement contentlang;
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select industries to collaborate']")
    private MobileElement industries;
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select collaboration experience']")
    private MobileElement collaboratoion;
    
    //select content languages
    public void selectContentLanguagesUsingSearch(String... contentlang) {
        try {
            // 1. Open dropdown
            By dropdown = By.xpath("//android.widget.TextView[contains(@text, 'Select content language(s)')]");
            wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

            // 2. Use flexible locator for search box
            By searchBox = MobileBy.className("android.widget.EditText");
            wait.until(ExpectedConditions.presenceOfElementLocated(searchBox));

            for (String lang : contentlang) {
                MobileElement input = (MobileElement) driver.findElement(searchBox);

                try {
                    input.click();
                } catch (Exception e) {
                    // Fallback in case of keyboard or layout issue
                    new TouchAction<>(driver).tap(PointOption.point(input.getCenter())).perform();
                }

                input.clear();
                input.sendKeys(lang);
                Thread.sleep(500); // Wait for results to filter

                // 3. Click on matching result
                By option = By.xpath("//android.widget.TextView[@text='" + lang + "']");
                
                wait.until(ExpectedConditions.elementToBeClickable(option)).click();
            }

            // 4. Dismiss keyboard & tap "Done"
            tapDoneButton();

        } catch (Exception e) {
            System.out.println("❌ Error selecting industries: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // select industries
    public void selectIndustriesUsingSearch(String... industriesToSelect) {
        try {
            // 1. Open dropdown
            By dropdown = By.xpath("//android.widget.TextView[contains(@text, 'Select industries to collaborate')]");
            wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

            // 2. Use flexible locator for search box
            By searchBox = MobileBy.className("android.widget.EditText");
            wait.until(ExpectedConditions.presenceOfElementLocated(searchBox));

            for (String industry : industriesToSelect) {
                MobileElement input = (MobileElement) driver.findElement(searchBox);

                try {
                    input.click();
                } catch (Exception e) {
                    // Fallback in case of keyboard or layout issue
                    new TouchAction<>(driver).tap(PointOption.point(input.getCenter())).perform();
                }

                input.clear();
                input.sendKeys(industry);
                Thread.sleep(500); // Wait for results to filter

                // 3. Click on matching result
                By option = By.xpath("//android.widget.TextView[@text='" + industry + "']");
                
                wait.until(ExpectedConditions.elementToBeClickable(option)).click();
            }

            // 4. Dismiss keyboard & tap "Done"
            tapDoneButton();

        } catch (Exception e) {
            System.out.println("❌ Error selecting industries: " + e.getMessage());
            e.printStackTrace();
        }
    }

    
    //industry disability check
    public boolean isIndustryOptionDisabled(String industryName) {
        try {
           
        	wait=new WebDriverWait(driver, 10);
            By dropdown = By.xpath("//android.view.ViewGroup[@content-desc='Fashion, Education, Business, Finance, Lifestyle']");
            wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();
            By searchBox = By.xpath("//android.widget.EditText[@text='Search...']");
            wait.until(ExpectedConditions.presenceOfElementLocated(searchBox));
            driver.findElement(searchBox).sendKeys(industryName);

            // Step 2: Wait for options to load
            By optionLocator = By.xpath("//android.widget.TextView[@text='" + industryName + "']");
            MobileElement optionElement = (MobileElement) wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));

           
            // Step 3: Check enabled and clickable state
            boolean enabled = optionElement.isEnabled();
            boolean clickable = optionElement.getAttribute("clickable").equals("true");
            tapDoneButton();
            // Step 4: Return true if disabled (not enabled or not clickable)
            return !(enabled && clickable);
            
            
        } catch (Exception e) {
            System.out.println("Error checking industry disabled state: " + e.getMessage());
            return false;
        }
    }

    //content languagses disability  check
    public boolean isContentLanguagesOptionDisabled(String lang) {
        try {
           
        	wait=new WebDriverWait(driver, 10);
            By dropdown = By.xpath("//android.view.ViewGroup[@content-desc='Telugu, Hindi, English']");
            wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();
            By searchBox = By.xpath("//android.widget.EditText[@text='Search...']");
            wait.until(ExpectedConditions.presenceOfElementLocated(searchBox));
            driver.findElement(searchBox).sendKeys(lang);

            // Step 2: Wait for options to load
            By optionLocator = By.xpath("//android.widget.TextView[@text='" + lang + "']");
            MobileElement optionElement = (MobileElement) wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));

           
            // Step 3: Check enabled and clickable state
            boolean enabled = optionElement.isEnabled();
            boolean clickable = optionElement.getAttribute("clickable").equals("true");
            tapDoneButton();
            // Step 4: Return true if disabled (not enabled or not clickable)
            return !(enabled && clickable);
            
            
        } catch (Exception e) {
            System.out.println("Error checking industry disabled state: " + e.getMessage());
            return false;
        }
    }

    
    private void tapDoneButton() {
        try {
        	driver.hideKeyboard();
            try {
                driver.hideKeyboard();
            } catch (Exception ignored) {}

            // 2. Locate "Done" button
            By doneButton = By.xpath("//android.widget.TextView[@text='Done']");
            MobileElement done = (MobileElement) wait.until(ExpectedConditions.presenceOfElementLocated(doneButton));

            // 3. Tap lower center part (avoid layout obstruction)
            Rectangle rect = done.getRect();
            int x = rect.getX() + rect.getWidth() / 2;
            int y = rect.getY() + (int) (rect.getHeight() * 0.75);

            new TouchAction<>(driver)
                .tap(PointOption.point(x, y))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
                .perform();

            System.out.println("✅ Done tapped.");

        } catch (Exception e) {
            System.out.println("❌ Failed to tap 'Done'.");
            e.printStackTrace();
        }
    }


    
    // select collaboration experience
    public void selectBrandCollaborationExperience(String collab) {
        wait.until(ExpectedConditions.elementToBeClickable(collaboratoion)).click();
        By genderOption = By.xpath("//android.widget.TextView[@text='" + collab + "']");
        wait.until(ExpectedConditions.elementToBeClickable(genderOption)).click();
    }
    
    // Enter baseprice per reel
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Price per Reel')]/following::android.widget.EditText[1]")
    private MobileElement baseprice;
    public void enterBasepricePerReel(String price) {
        wait.until(ExpectedConditions.visibilityOf(baseprice));
        baseprice.sendKeys(Keys.CONTROL + "a"); 
        baseprice.sendKeys(Keys.BACK_SPACE);      
        baseprice.sendKeys(price);
    }


}