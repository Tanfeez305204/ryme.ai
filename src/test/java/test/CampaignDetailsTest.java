package test;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import pages.CampaignDetails;
import utils.DriverSetup;

public class CampaignDetailsTest {

	WebDriverWait wait;
	CampaignDetails page;
	  private AppiumDriver<MobileElement> driver;
	  
	  @BeforeClass
	  public void setup() {
		  driver = DriverSetup.getDriver();
		  page=new CampaignDetails(driver);
		  page.clickonFirstCampaignCard();
		  
	  }
	  @Test(priority = 1)
	    public void testBrandName() {
	        String brand = page.getBrandName();
	        Assert.assertNotNull(brand, "Brand name is null");
	        Assert.assertFalse(brand.isEmpty(), "Brand name is empty");
	    }

	    @Test(priority = 2)
	    public void testClosingDate() {
	        String date = page.getClosingDate();
	        Assert.assertNotNull(date, "Closing date is null");
	        Assert.assertFalse(date.isEmpty(), "Closing date is empty");
	    }

	    @Test(priority = 3)
	    public void testCampaignTitle() {
	        String title = page.getCampaignTitle();
	        Assert.assertNotNull(title, "Campaign title is null");
	        Assert.assertFalse(title.isEmpty(), "Campaign title is empty");
	    }

	    @Test(priority = 4)
	    public void testShortDescription() {
	        String description = page.getShortDescription();
	        Assert.assertNotNull(description, "Short description is null");
	        Assert.assertFalse(description.isEmpty(), "Short description is empty");
	    }

	    @Test(priority = 5)
	    public void testPrizeAmount() {
	        String prize = page.getPrizeAmount();
	        Assert.assertNotNull(prize, "Prize amount is null");
	        Assert.assertFalse(prize.isEmpty(), "Prize amount is empty");
	    }

	    @Test(priority = 6)
	    public void testEntriesCount() {
	        String entries = page.getEntriesCount();
	        Assert.assertNotNull(entries, "Entries count is null");
	        Assert.assertFalse(entries.isEmpty(), "Entries count is empty");
	    }

	    @Test(priority = 7)
	    public void testCampaignType() {
	        String type = page.getCampaignType();
	        Assert.assertNotNull(type, "Campaign type is null");
	        Assert.assertFalse(type.isEmpty(), "Campaign type is empty");
	    }

	    @Test(priority = 8)
	    public void testYouTubeIconDisplayed() {
	        Assert.assertTrue(page.isYouTubeIconDisplayed(), "YouTube icon is not displayed");
	    }

	    @Test(priority = 9)
	    public void testFollowersRequirement() {
	        String followers = page.getFollowersRequirement();
	        Assert.assertNotNull(followers, "Followers requirement is null");
	        Assert.assertFalse(followers.isEmpty(), "Followers requirement is empty");
	    }

	    @Test(priority = 10)
	    public void testNiche() {
	        String niche = page.getNiche();
	        Assert.assertNotNull(niche, "Niche is null");
	        Assert.assertFalse(niche.isEmpty(), "Niche is empty");
	    }

	    @Test(priority = 11)
	    public void testLanguages() {
	        String languages = page.getLanguages();
	        Assert.assertNotNull(languages, "Languages are null");
	        Assert.assertFalse(languages.isEmpty(), "Languages are empty");
	    }
	    @Test(priority = 12)
	    public void validateGoalText() {
	    	page.scrollToText("Goal");
	        String goal = page.getGoal();
	        Assert.assertEquals(goal, "Lead Generation");
	    }

	    @Test(priority = 13)
	    public void validateAgeGroupText() {
	    	page.scrollToText("Age Group");
	        String ageGroup = page.getAgeGroup();
	        Assert.assertTrue(ageGroup.contains("25-34"), "Age group does not contain '25-34'");
	    }

	    @Test(priority = 14)
	    public void validateGenderText() {
	    	page.scrollToText("Gender");
	        String gender = page.getGender().trim();
	        Assert.assertEquals(gender, "All");
	    }

	    @Test(priority = 15)
	    public void validateLocationsText() {
	    	page.scrollToText("Locations");
	        String locations = page.getLocations();
	        Assert.assertTrue(locations.contains("Mumbai"));
	    }

	    @Test(priority = 16)
	    public void validateDeliverablesText() {
	    	page.scrollToText("Deliverables");
	        String deliverables = page.getDeliverables();
	        Assert.assertTrue(deliverables.contains("Video"));
	    }

	    @Test(priority = 17)
	    public void validateCompensationTypeText() {
	    	page.scrollToText("Compensation type");
	        String type = page.getCompensationType().trim();
	        Assert.assertEquals(type, "Paid");
	    }

	    @Test(priority = 18)
	    public void validateFirstPayoutText() {
	    	page.scrollToText("After content approval");
	        String firstPayout = page.getFirstPayout();
	        Assert.assertTrue(firstPayout.contains("₹"));
	    }

	    @Test(priority = 19)
	    public void validateSecondPayoutText() {
	        page.scrollToText("7 days after post is live");
	        String secondPayout = page.getSecondPayout();
	        Assert.assertTrue(secondPayout.contains("₹"));
	    }


}
