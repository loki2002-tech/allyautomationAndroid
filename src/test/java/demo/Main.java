package demo;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class Main {
    public static void main(String[] args) throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("app", "C:\\Users\\User\\Desktop\\ss_app.apk");

        AndroidDriver driver = new AndroidDriver(
                new URL("http://localhost:4723/wd/hub"), caps
        );

        Thread.sleep(5000);

        System.out.println("App Launched Successfully ✅");

        driver.quit();
    }
}