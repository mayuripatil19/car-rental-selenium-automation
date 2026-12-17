package com.mayuripatil.carrental.TestNG;

import com.mayuripatil.carrental.driver.DriverFactory;
import com.mayuripatil.carrental.pages.CarRentalBookingPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class CarRentalBookingTestNGTest {
    private WebDriver driver;
    private CarRentalBookingPage page;

    @BeforeMethod public void setUp() {
        driver = DriverFactory.createChromeDriver();
        page = new CarRentalBookingPage(driver);
        page.openDemo();
    }

    @AfterMethod public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test public void validBookingShowsConfirmation() {
        page.submitBooking("Mayuri Patil", "mayuri@example.com", "Sedan",
                "2027-02-05", "2027-02-07");
        Assert.assertTrue(page.confirmationText().contains("Booking request received"));
    }
}
