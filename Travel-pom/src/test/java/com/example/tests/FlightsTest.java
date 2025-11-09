package com.example.tests;

import com.example.framework.pages.FlightsPage; // ✅ IMPORTANT import
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FlightsTest {
    private WebDriver driver;
    private FlightsPage flightsPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // ✅ ensures driver setup
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.makemytrip.com/flights/");
        flightsPage = new FlightsPage(driver);
    }

    @Test
    public void testFlightSearch() {
        flightsPage.enterSource("Bangalore");
        flightsPage.enterDestination("Delhi");
        flightsPage.pickDateNextMonth(10);
        flightsPage.clickSearch();
        System.out.println("✅ Test executed successfully.");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
