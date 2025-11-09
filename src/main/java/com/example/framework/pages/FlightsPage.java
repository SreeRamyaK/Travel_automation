package com.example.framework.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.example.framework.utils.CalendarUtils;

public class FlightsPage extends BasePage {

    // blazedemo has selects with name fromPort and toPort and a "Find Flights"
    // button
    private By fromSelect = By.name("fromPort");
    private By toSelect = By.name("toPort");
    private By findFlightsButton = By.cssSelector("input[type='submit']");

    public FlightsPage(WebDriver driver) {
        super(driver);
    }

    public void waitForSelectOptions(By selectBy) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // wait for the select to be present
        wait.until(ExpectedConditions.presenceOfElementLocated(selectBy));
        // wait until select contains at least 2 options (site dependent; tune if
        // needed)
        wait.until(d -> {
            Select s = new Select(d.findElement(selectBy));
            return s.getOptions().size() > 1;
        });
    }

    public void selectSource(String source) {
        waitForSelectOptions(fromSelect);
        new Select(driver.findElement(fromSelect)).selectByVisibleText(source);
    }

    public void selectDestination(String destination) {
        waitForSelectOptions(toSelect);
        new Select(driver.findElement(toSelect)).selectByVisibleText(destination);
    }

    /**
     * Attempts to select a date for next month if a datepicker is present.
     * Since blazedemo doesn't have a datepicker, this method will try to find a
     * common datepicker structure;
     * if absent, it will log and continue.
     */
    public void selectDateNextMonth() {
        try {
            CalendarUtils.selectNextMonthIfPresent(driver);
        } catch (Exception e) {
            System.out.println("Datepicker not found or selection failed; continuing without selecting a date.");
        }
    }

    public SearchResultsPage clickSearch() {
        WebElement btn = driver.findElement(findFlightsButton);
        btn.click();
        return new SearchResultsPage(driver);
    }
}
