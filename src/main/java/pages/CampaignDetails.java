package pages;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class CampaignDetails {
	private AppiumDriver<MobileElement>driver;
	private WebDriverWait wait;
	
	  public CampaignDetails(AppiumDriver<MobileElement> driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, 15);
	        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	        
	    }
	  
	  public void clickonFirstCampaignCard() {
		     wait = new WebDriverWait(driver, 10);
		    By cardLocator = By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Prize')]");
		    
		    // Scroll into view if needed
		    AndroidElement card = (AndroidElement) driver.findElement(MobileBy.AndroidUIAutomator(
		        "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
		        + "new UiSelector().descriptionContains(\"Prize\"))"));

		    // Wait and click
		    MobileElement cardToClick = (MobileElement) wait.until(ExpectedConditions.elementToBeClickable(cardLocator));
		    cardToClick.click();
		}


		public String getClosingDate() {
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, '15/06/2025')]")).getText();
		}
		public String getBrandName() {
		    scrollToText("Fincart");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Fincart')]")).getText();
		}

		public String getCampaignTitle() {
		    scrollToText("Smart Finance Starts Here");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Smart Finance Starts Here')]")).getText();
		}

		public String getShortDescription() {
		    scrollToText("Fincart is partnering");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Fincart is partnering')]")).getText();
		}

		public String getPrizeAmount() {
		    scrollToText("₹");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, '₹')]")).getText();
		}

		public String getEntriesCount() {
		    scrollToText("Entries");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Entries')]")).getText();
		}

		public String getCampaignType() {
		    scrollToText("Paid");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Paid')]")).getText();
		}

		public boolean isYouTubeIconDisplayed() {
		    scrollToText("YouTube"); // Adjust if icon has no text. Might need scroll near a related label.
		    return driver.findElement(By.xpath("//android.widget.ImageView")).isDisplayed();
		}

		public String getFollowersRequirement() {
		    scrollToText("25,000");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, '25,000')]")).getText();
		}

		public String getNiche() {
		    scrollToText("Finance");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Finance')]")).getText();
		}

		public String getLanguages() {
		    scrollToText("Hindi");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Hindi')]")).getText();
		}


		public void swipeUp() {
		    Dimension size = driver.manage().window().getSize();
		    int startY = (int) (size.height * 0.7);
		    int endY = (int) (size.height * 0.3);
		    int x = size.width / 2;

		    new TouchAction<>(driver)
		        .press(PointOption.point(x, startY))
		        .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
		        .moveTo(PointOption.point(x, endY))
		        .release()
		        .perform();
		}

		public void scrollToText(String text) {
		    boolean isElementFound = false;
		    int maxScrolls = 1;
		    int scrollCount = 0;

		    while (!isElementFound && scrollCount < maxScrolls) {
		        try {
		            driver.findElement(By.xpath("//*[contains(@text, '" + text + "')]"));
		            isElementFound = true;
		        } catch (Exception e) {
		            Dimension dimension = driver.manage().window().getSize();
		            int startX = dimension.width / 2;
		            int startY = (int) (dimension.height * 0.8);
		            int endY = (int) (dimension.height * 0.3);
		            new TouchAction<>(driver)
		                .press(PointOption.point(startX, startY))
		                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
		                .moveTo(PointOption.point(startX, endY))
		                .release()
		                .perform();
		            scrollCount++;
		        }
		    }
		}

		public String getGoal() {
		    scrollToText("Goal");
		    return driver.findElement(By.xpath("//android.widget.TextView[@text='Lead Generation']")).getText();
		}

		public String getAgeGroup() {
		    scrollToText("Age Group");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, '25-34')]")).getText();
		}

		public String getGender() {
		    scrollToText("Gender");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'All')]")).getText();
		}

		public String getLocations() {
		    scrollToText("Locations");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Mumbai')]")).getText();
		}

		public String getDeliverables() {
		    scrollToText("Deliverables");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Video')]")).getText();
		}

		public String getCompensationType() {
		    scrollToText("Compensation type");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Paid')]")).getText();
		}

		public String getFirstPayout() {
		    scrollToText("After content approval");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, '₹')]")).getText();
		}

		public String getSecondPayout() {
		    scrollToText("7 days after post is live");
		    return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, '₹')]")).getText();
		}


}
