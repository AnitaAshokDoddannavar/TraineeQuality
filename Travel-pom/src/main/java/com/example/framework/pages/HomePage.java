package com.example.framework.pages;

import com.example.framework.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    // UPDATE SELECTOR: change to the site-specific selector for Flights tab/button
    private By flightsTab = By.cssSelector("a[href*='flights'], #flightsTab, .flights");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public void goToFlights() {
        driver.findElement(flightsTab).click();
    }
}
