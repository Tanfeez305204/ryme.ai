package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.MalformedURLException;
import java.net.URL;

public class DriverSetup {

    public static AndroidDriver<MobileElement> getDriver() {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "SM M325F");
        caps.setCapability("appPackage", "com.ryme.app");
        caps.setCapability("appActivity", "com.ryme.app.MainActivity");
        caps.setCapability("noReset", true);
        caps.setCapability("automationName", "UiAutomator2");

        try {
            return new AndroidDriver<MobileElement>(new URL("http://127.0.0.1:4723/wd/hub"), caps);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
