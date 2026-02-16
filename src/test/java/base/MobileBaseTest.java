package base;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.*;
import utils.ConfigReader;

import java.net.URL;

public class MobileBaseTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setup() throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("platformName", ConfigReader.get("platformName"));
        caps.setCapability("deviceName", ConfigReader.get("deviceName"));
        caps.setCapability("appPackage", ConfigReader.get("appPackage"));
        caps.setCapability("appActivity", ConfigReader.get("appActivity"));

        driver = new AndroidDriver(
                new URL(ConfigReader.get("appium.url")),
                caps
        );
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}