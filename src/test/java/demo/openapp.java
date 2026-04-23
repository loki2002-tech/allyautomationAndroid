package demo;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;

public class openapp {
    public static void main(String[] args) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setApp("C:\\Users\\User\\Desktop\\ss_app.apk");

        AndroidDriver driver = new AndroidDriver(
                new URL("http://localhost:4723"), options
        );

        Thread.sleep(5000);

        System.out.println("App Launched Successfully ✅");

        driver.quit();
    }
}