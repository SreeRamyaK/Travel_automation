package com.example.framework.pages;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchResultsPage extends BasePage {

    // blazedemo results appear in a table: <table class="table"> > tbody > tr
    private By resultRows = By.cssSelector("table.table tbody tr");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
        waitForPageReady();
    }

    /**
     * Extract cheapest and second cheapest flights from results.
     * For blazedemo, each row has columns: airline | flight | price | choose button
     */
    public List<Map<String, String>> getTwoCheapestFlights() {
        List<WebElement> rows = driver.findElements(resultRows);
        List<Map<String, String>> parsed = new ArrayList<>();
        for (WebElement r : rows) {
            List<WebElement> cols = r.findElements(By.tagName("td"));
            String airline = cols.size() > 0 ? cols.get(0).getText().trim() : "";
            String flight = cols.size() > 1 ? cols.get(1).getText().trim() : "";
            String priceText = cols.size() > 2 ? cols.get(2).getText().trim() : "";
            double price = parsePrice(priceText);

            Map<String, String> map = new HashMap<>();
            map.put("airline", airline);
            map.put("flight", flight);
            map.put("priceText", priceText);
            map.put("priceNumeric", String.valueOf(price));
            map.put("rowText", r.getText());
            parsed.add(map);
        }

        List<Map<String, String>> sorted = parsed.stream()
                .sorted(Comparator.comparingDouble(m -> Double.parseDouble(m.get("priceNumeric"))))
                .collect(Collectors.toList());
        return sorted.stream().limit(2).collect(Collectors.toList());
    }

    private double parsePrice(String p) {
        if (p == null || p.isBlank())
            return Double.MAX_VALUE;
        String cleaned = p.replaceAll("[^0-9.]", "");
        try {
            return Double.parseDouble(cleaned);
        } catch (Exception e) {
            return Double.MAX_VALUE;
        }
    }
}
