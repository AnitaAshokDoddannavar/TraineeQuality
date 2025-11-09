package com.example.framework.pages;

import com.example.framework.base.BasePage;
import com.example.framework.utils.PriceUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.*;
import java.util.stream.Collectors;

public class ResultsPage extends BasePage {

    // ===== UPDATE SELECTORS =====
    // A selector that matches each flight result card (one per flight)
    private By flightCards = By.cssSelector(".flight-card, .resultItem, .flightResult");
    // Within a flight card, a selector for the price text
    private By priceWithinCard = By.cssSelector(".price, .fare, .amount");

    public ResultsPage(WebDriver driver) {
        super(driver);
    }

    public List<FlightPrice> getAllFlightsWithPrices() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(flightCards));
        List<WebElement> cards = driver.findElements(flightCards);
        List<FlightPrice> list = new ArrayList<>();
        for (WebElement card : cards) {
            try {
                String priceText = card.findElement(priceWithinCard).getText();
                double price = PriceUtils.parsePrice(priceText);
                String details = card.getText(); // you can refine to specific fields
                list.add(new FlightPrice(price, details));
            } catch (Exception e) {
                // ignore items that don't have price
            }
        }
        return list;
    }

    public void printCheapestTwo() {
        List<FlightPrice> list = getAllFlightsWithPrices();
        if (list.size() == 0) {
            System.out.println("No flights found!");
            return;
        }
        List<FlightPrice> sorted = list.stream()
                .sorted(Comparator.comparingDouble(fp -> fp.price))
                .collect(Collectors.toList());
        System.out.println("Cheapest flight:");
        System.out.println(sorted.get(0));
        if (sorted.size() > 1) {
            System.out.println("Second cheapest flight:");
            System.out.println(sorted.get(1));
        } else {
            System.out.println("Only one flight found.");
        }
    }

    public static class FlightPrice {
        public double price;
        public String details;
        public FlightPrice(double price, String details) {
            this.price = price;
            this.details = details;
        }
        @Override
        public String toString() {
            return "Price: " + price + " | Details: " + details.substring(0, Math.min(200, details.length())).replaceAll("\\s+"," ");
        }
    }
}
