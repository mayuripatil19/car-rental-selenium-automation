package com.mayuripatil.carrental

import com.mayuripatil.carrental.driver.DriverFactory
import com.mayuripatil.carrental.pages.CarRentalBookingPage
import org.openqa.selenium.WebDriver
import spock.lang.Specification

class CarRentalBookingSpec extends Specification {
    WebDriver driver
    CarRentalBookingPage page

    def setup() {
        driver = DriverFactory.createChromeDriver()
        page = new CarRentalBookingPage(driver)
        page.openDemo()
    }

    def cleanup() {
        driver?.quit()
    }

    def "valid booking displays a confirmation message"() {
        when:
        page.submitBooking("Mayuri Patil", "mayuri@example.com", "Hatchback",
                "2027-03-01", "2027-03-03")

        then:
        page.confirmationText().contains("Booking request received")
    }
}
