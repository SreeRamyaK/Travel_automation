package com.example.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    protected void waitForPageReady() {
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                    .until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState")
                            .equals("complete"));
        } catch (Exception e) {
            // ignore
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
