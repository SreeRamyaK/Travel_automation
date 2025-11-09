package com.example.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.example.framework.config.ConfigManager;

public class HomePage extends BasePage {

    private By flightsLink = By.cssSelector("a[href*='reserve.php']"); // blazedemo "Flights" is the main page link;
                                                                       // using find flights flow

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToHome() {
        String url = ConfigManager.get("travel.url", "https://blazedemo.com");
        driver.get(url);
        waitForPageReady();
    }

    // For blazedemo the home page itself provides flight selection; we return
    // FlightsPage
    public FlightsPage goToFlights() {
        // On blazedemo main page, there's a form to choose cities and find flights, so
        // just instantiate FlightsPage
        return new FlightsPage(driver);
    }
}
