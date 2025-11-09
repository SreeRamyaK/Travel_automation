package com.example.framework.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Generic datepicker helper: tries to click "next month" arrows if a common
 * datepicker exists.
 * This is intentionally defensive; if the site doesn't have a datepicker, it
 * will simply return.
 */
public class CalendarUtils {

    public static void selectNextMonthIfPresent(WebDriver driver) {
        // Common datepicker selectors to try:
        String[] nextSelectors = new String[] {
                ".ui-datepicker-next", // jQuery UI
                ".datepicker .next", // some libs
                ".calendar .next", // some libs
                "button[aria-label='Next month']", // aria
                "button[title='Next']",
                ".react-datepicker__navigation--next" // react-datepicker
        };

        for (String sel : nextSelectors) {
            try {
                List<WebElement> elements = driver.findElements(By.cssSelector(sel));
                if (!elements.isEmpty()) {
                    elements.get(0).click();
                    System.out.println("Clicked next-month using selector: " + sel);
                    return;
                }
            } catch (Exception ignored) {
            }
        }

        // if not found, log and exit
        System.out.println("No recognizable datepicker next button found on page.");
    }
}
