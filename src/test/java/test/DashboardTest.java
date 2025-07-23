package test;

import java.util.List;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

import utils.DriverSetup;
import pages.Dashboard;

public class DashboardTest {
	WebDriverWait wait;
	Dashboard page;
	  private AppiumDriver<MobileElement> driver;
	  
	  @BeforeClass
	  public void setup() {
		  driver = DriverSetup.getDriver();
		  page=new Dashboard(driver);
		  
	  }
	  @Test
	    public void testGreetingDisplayed() {

	        Assert.assertTrue(page.getGreeting().isDisplayed());
	    }

	    @Test
	    public void testNotificationBadge() {
	        Assert.assertTrue(page.getNotificationBadge().isDisplayed());
	    }

	    @Test
	    public void testWhatsNewTitleDisplayed() {
	        Assert.assertTrue(page.getWhatsNewTitle().isDisplayed());
	    }

	    @Test
	    public void testInfluencerCardDisplayed() {
	        Assert.assertTrue(page.getCardInfluencerMarketing().isDisplayed());
	    }

	    @Test
	    public void testMicroInfluencerCardDisplayed() {
	        Assert.assertTrue(page.getCardMicroInfluencers().isDisplayed());
	    }

	    @Test
	    public void testFeaturedCampaignsTitle() {
	        Assert.assertTrue(page.getFeaturedCampaignsTitle().isDisplayed());
	    }

	    @Test
	    public void testCampaignBrandNameDisplayed() {
	        Assert.assertTrue(page.getCampaignBrandName().isDisplayed());
	    }

	    @Test
	    public void testPaidBadgeDisplayed() {
	        Assert.assertTrue(page.getPaidBadge().isDisplayed());
	    }

	    @Test
	    public void testCampaignTitleDisplayed() {
	        Assert.assertTrue(page.CampaignTitle().isDisplayed());
	    }

	    @Test
	    public void testCampaignDescriptionDisplayed() {
	        Assert.assertTrue(page.getCampaignDescription().isDisplayed());
	    }

	    @Test
	    public void testPrizeDisplayed() {
	        Assert.assertTrue(page.getPrizeAmount().isDisplayed());
	    }

	    @Test
	    public void testEntriesDisplayed() {
	        Assert.assertEquals(page.getEntriesCount().getText(), "0/15");
	    }

	    @Test
	    public void testYouTubeIconVisible() {
	        Assert.assertTrue(page.getplatformicon().isDisplayed());
	    }

	    @Test
	    public void testCloseDateDisplayed() {
	        Assert.assertTrue(page.getCloseDate().isDisplayed());
	    }

	    @Test
	    public void testStatusEndedDisplayed() {
	        Assert.assertTrue(page.getStatusEnded().isDisplayed());
	    }	
	    @Test(priority = 3)
	    public void testClickHomeTab() {
	        page.clickHomeTab();
	        // Add assert if needed, like title or tab change
	    }

	    @Test(priority = 1)
	    public void testClickCollabsTab() {
	        page.clickCollabsTab();
	        // Add assert
	    }

	    @Test(priority = 2)
	    public void testClickProfileTab() {
	        page.clickProfileTab();
	        // Add assert
	    }

}
