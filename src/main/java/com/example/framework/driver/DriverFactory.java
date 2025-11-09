package com.example.framework.driver;

import com.example.framework.config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver createDriver() {
        if (driver != null) {
            return driver;
        }
        String browser = ConfigManager.get("browser", "chrome").toLowerCase();
        if ("chrome".equals(browser)) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--start-maximized");
            // remove headless for visibility by default; CI can set options here
            driver = new ChromeDriver(options);
            return driver;
        }
        throw new IllegalArgumentException("Unsupported browser: " + browser);
    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
            driver = null;
        }
    }
}
