package com.mayuripatil.carrental.JUnit;

import com.mayuripatil.carrental.driver.DriverFactory;
import com.mayuripatil.carrental.pages.CarRentalBookingPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CarRentalBookingJUnitTest {
    private WebDriver driver;
    private CarRentalBookingPage page;

    @BeforeEach void setUp() {
        driver = DriverFactory.createChromeDriver();
        page = new CarRentalBookingPage(driver);
        page.openDemo();
    }

    @AfterEach void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test void validBookingShowsConfirmation() {
        page.submitBooking("Mayuri Patil", "mayuri@example.com", "SUV",
                "2027-01-10", "2027-01-12");
        assertTrue(page.confirmationText().contains("Booking request received"));
    }

    @Test void emptyBookingShowsValidation() {
        page.submitEmptyForm();
        assertTrue(page.validationText().contains("Please complete all required fields"));
    }
}
