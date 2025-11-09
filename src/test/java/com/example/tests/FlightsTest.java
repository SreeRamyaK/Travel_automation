package com.example.tests;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.example.framework.config.ConfigManager;
import com.example.framework.driver.DriverFactory;
import com.example.framework.pages.FlightsPage;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.SearchResultsPage;

public class FlightsTest {
    private WebDriver driver;
    private HomePage home;
    private FlightsPage flights;
    private SearchResultsPage results;

    @BeforeClass
    public void setUp() {
        driver = DriverFactory.createDriver();
        home = new HomePage(driver);
    }

    @Test
    public void searchAndPrintCheapestFlights() throws InterruptedException {
        // 1. Navigate to application
        home.goToHome();

        // 2. Go to Flights section (for blazedemo, home page contains the form)
        flights = home.goToFlights();

        // 3. Enter source & destination
        // blazedemo has sample values; choose ones available on the select
        flights.selectSource("Boston"); // change values if select options differ
        flights.selectDestination("Rome");

        // 4. Select date for next month (best-effort)
        flights.selectDateNextMonth();

        // 5. Click Search
        results = flights.clickSearch();

        // 6. Identify & print cheapest and second cheapest
        List<Map<String, String>> cheapest = results.getTwoCheapestFlights();
        if (cheapest.isEmpty()) {
            System.out.println("No flights found.");
        } else {
            System.out.println("Cheapest flights found:");
            for (int i = 0; i < cheapest.size(); i++) {
                Map<String, String> f = cheapest.get(i);
                System.out.printf("%d) %s | %s | %s%n", i + 1, f.get("airline"), f.get("priceText"), f.get("flight"));
            }
        }

        // 7. Open a new browser tab in same session, switch to it and navigate to
        // Google
        ((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
        driver.get("https://www.google.com");
        System.out.println("Opened Google in new tab, title: " + driver.getTitle());

        // 8. Additional scenario: switch back to results tab and print title
        driver.switchTo().window(tabs.get(0));
        System.out.println("Back to results tab, title: " + driver.getTitle());

        // short pause for visual verification during debugging (remove in CI)
        Thread.sleep(1500);

        boolean interactive = ConfigManager.getBoolean("interactive", false);
        int manualWaitSeconds = Integer.parseInt(ConfigManager.get("manual.wait.seconds", "30"));

        if (interactive) {
            System.out.println("INTERACTIVE MODE: please change source/destination in the browser if needed.");
            System.out.println("Test will wait " + manualWaitSeconds + " seconds before proceeding...");
            try {
                Thread.sleep(manualWaitSeconds * 1000L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } else {
            // Use programmatic selection (the select methods include explicit waits)
            flights.selectSource("Boston"); // change if needed
            flights.selectDestination("Rome");
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        boolean keepOpen = ConfigManager.getBoolean("keep.browser.open", false);
        if (!keepOpen) {
            DriverFactory.quitDriver();
        } else {
            System.out.println("Driver kept open for debugging per config.");
        }
    }
}
