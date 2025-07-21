package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class Dashboard {
	private AppiumDriver<MobileElement>driver;
	private WebDriverWait wait;
	
	  public Dashboard(AppiumDriver<MobileElement> driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, 15);
	        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	    }
	  
	  public List<MobileElement> getAllCampaignCardsWithScroll() {
		    Set<String> seenCardTexts = new HashSet<>();
		    List<MobileElement> allCards = new ArrayList<>();

		    Dimension size = driver.manage().window().getSize();
		    int startY = (int) (size.height * 0.8);
		    int endY = (int) (size.height * 0.3);
		    int anchor = (int) (size.width * 0.5);

		    boolean canScrollMore = true;

		    while (canScrollMore) {
		        List<MobileElement> visibleCards = driver.findElements(By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Prize')]"));

		        for (MobileElement card : visibleCards) {
		            String desc = card.getAttribute("content-desc");
		            if (!seenCardTexts.contains(desc)) {
		                seenCardTexts.add(desc);
		                allCards.add(card);
		            }
		        }

		        // Scroll/swipe up
		        new TouchAction<>(driver)
		                .press(PointOption.point(anchor, startY))
		                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(800)))
		                .moveTo(PointOption.point(anchor, endY))
		                .release()
		                .perform();

		        // Wait for new items to load (optional delay)
		        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}

		        // Check if any new cards loaded
		        List<MobileElement> afterScrollCards = driver.findElements(By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Prize')]"));
		        boolean newCardFound = false;

		        for (MobileElement card : afterScrollCards) {
		            if (!seenCardTexts.contains(card.getAttribute("content-desc"))) {
		                newCardFound = true;
		                break;
		            }
		        }

		        canScrollMore = newCardFound;
		    }

		    return allCards;
		}

	  
	  public boolean isgetPaidstatusVisible() {
		  By paid=By.xpath("//android.widget.TextView[contains(@text,'Paid')]");
		  return driver.findElement(paid).isDisplayed();
		}
	  
	 

	  public String getCampaignTitle() {
		  By title=By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Prize')]/android.widget.TextView[2]");
		  return driver.findElement(title).getText();
	  }
	
	  public String getcampShortDesc() {
		  By desc=By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Prize')]/android.widget.TextView[3]");
		  return driver.findElement(desc).getText();
	  }
	  public boolean isPrizeVisible() {
		    try {
		        By prizeText = By.xpath("//android.widget.TextView[@text='Prize']");
		        return driver.findElement(prizeText).isDisplayed();
		    } catch (NoSuchElementException e) {
		        return false;
		    }
		}

	  
	  public void scrollOneCard() {
		    Dimension size = driver.manage().window().getSize();

		    int startY = (int) (size.height * 0.5);  
		    int endY = (int) (size.height * 0.1);    
		    int x = size.width / 2;                

		    new TouchAction<>(driver)
		        .press(PointOption.point(x, startY))
		        .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
		        .moveTo(PointOption.point(x, endY))
		        .release()
		        .perform();
		}
	  public MobileElement getGreeting() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Hello, Ahmad')]"));
	    }

	    public MobileElement getNotificationBadge() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'9+')]"));
	    }

	    public MobileElement getWhatsNewTitle() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,\"WHAT'S NEW\")]"));
	    }

	    public MobileElement getCardInfluencerMarketing() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Impact of Influencer Marketing')]"));
	    }

	    public MobileElement getCardMicroInfluencers() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Micro-Influencers Macro Impact')]"));
	    }

	    public MobileElement getFeaturedCampaignsTitle() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'FEATURED CAMPAIGNS')]"));
	    }

	    public MobileElement getCampaignBrandName() {
	        new WebDriverWait(driver, 15).until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Prize')]")));
	        
	        return driver.findElement(By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Prize')]//android.widget.TextView"));
	    }


	    public MobileElement getPaidBadge() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Paid')]"));
	    }

	    public MobileElement CampaignTitle() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Smart Finance Starts Here')]"));
	    }

	    public MobileElement getCampaignDescription() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Fincart is partnering')]"));
	    }

	    public MobileElement getPrizeAmount() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Upto ₹1,50,000')]"));
	    }

	    public MobileElement getEntriesCount() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'0/15')]"));
	    }

	    public MobileElement getplatformicon() {
	        // Scroll to card
	        driver.findElement(MobileBy.AndroidUIAutomator(
	          "new UiScrollable(new UiSelector().scrollable(true))" +
	          ".scrollIntoView(new UiSelector().descriptionContains(\"Fincart\"))"));

	        // Wait and return icon
	        WebDriverWait wait = new WebDriverWait(driver, 10);
	        return (MobileElement) wait.until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Fincart')]//android.widget.ImageView")));
	    }



	    public MobileElement getCloseDate() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Closes on:')]"));
	    }

	    public MobileElement getStatusEnded() {
	        return driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Ended')]"));
	    }
	    public void clickHomeTab() {
	        driver.findElement(By.xpath("//android.widget.TextView[@text='Home']")).click();
	    }

	    public void clickCollabsTab() {
	        driver.findElement(By.xpath("//android.widget.TextView[@text='Collabs']")).click();
	    }

	    public void clickProfileTab() {
	        driver.findElement(By.xpath("//android.widget.TextView[@text='Profile']")).click();
	    }

}
