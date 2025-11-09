package com.example.framework.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FlightsPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.js = (JavascriptExecutor) driver;
    }

    private By fromCityField = By.id("fromCity");
    private By toCityField = By.id("toCity");
    private By fromInput = By.xpath("//input[contains(@placeholder,'From')]");
    private By toInput = By.xpath("//input[contains(@placeholder,'To')]");
    private By searchButton = By.xpath("//a[contains(@class,'primaryBtn')]");

    // ✅ Close any modal or login popup that appears
    private void closePopupIfPresent() {
        try {
            // Handle login/signup modal
            WebElement overlay = driver.findElement(By.xpath("//div[contains(@class,'overlayCrossIcon')]"));
            if (overlay.isDisplayed()) {
                overlay.click();
                System.out.println("⚡ Closed overlay popup.");
            }
        } catch (Exception ignored) {}

        try {
            // Handle login iframe
            driver.switchTo().defaultContent();
        } catch (Exception ignored) {}
    }

    public void enterSource(String sourceCity) {
        try {
            closePopupIfPresent();
            WebElement fromField = wait.until(ExpectedConditions.elementToBeClickable(fromCityField));
            js.executeScript("arguments[0].click();", fromField);

            WebElement inputBox = wait.until(ExpectedConditions.visibilityOfElementLocated(fromInput));
            inputBox.clear();
            inputBox.sendKeys(sourceCity);

            // Wait for dropdown and click first suggestion
            WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//p[contains(text(),'" + sourceCity + "')]")
            ));
            js.executeScript("arguments[0].scrollIntoView(true);", firstOption);
            js.executeScript("arguments[0].click();", firstOption);

            System.out.println("✅ Entered source city: " + sourceCity);
        } catch (Exception e) {
            System.out.println("❌ Failed to enter source: " + e.getMessage());
        }
    }

    public void enterDestination(String destinationCity) {
        try {
            closePopupIfPresent();
            WebElement toField = wait.until(ExpectedConditions.elementToBeClickable(toCityField));
            js.executeScript("arguments[0].click();", toField);

            WebElement inputBox = wait.until(ExpectedConditions.visibilityOfElementLocated(toInput));
            inputBox.clear();
            inputBox.sendKeys(destinationCity);

            WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//p[contains(text(),'" + destinationCity + "')]")
            ));
            js.executeScript("arguments[0].scrollIntoView(true);", firstOption);
            js.executeScript("arguments[0].click();", firstOption);

            System.out.println("✅ Entered destination city: " + destinationCity);
        } catch (Exception e) {
            System.out.println("❌ Failed to enter destination: " + e.getMessage());
        }
    }

    public void pickDateNextMonth(int day) {
        try {
            WebElement departLabel = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//label[@for='departure']")));
            js.executeScript("arguments[0].click();", departLabel);

            Thread.sleep(1000);
            WebElement nextMonthBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[@aria-label='Next Month']")));
            js.executeScript("arguments[0].click();", nextMonthBtn);

            WebElement dateToSelect = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='DayPicker-Month']//p[text()='" + day + "']")));
            js.executeScript("arguments[0].click();", dateToSelect);

            System.out.println("✅ Picked date: " + day + " (next month)");
        } catch (Exception e) {
            System.out.println("❌ Failed to pick date: " + e.getMessage());
        }
    }

    public void clickSearch() {
        try {
            WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(searchButton));
            js.executeScript("arguments[0].click();", searchBtn);
            System.out.println("✅ Clicked Search");
        } catch (Exception e) {
            System.out.println("❌ Failed to click Search: " + e.getMessage());
        }
    }
}
