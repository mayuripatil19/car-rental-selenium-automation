package com.mayuripatil.carrental.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.nio.file.Path;
import java.time.Duration;

public class CarRentalBookingPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By name = By.id("renterName");
    private final By email = By.id("email");
    private final By carType = By.id("carType");
    private final By pickup = By.id("pickupDate");
    private final By returns = By.id("returnDate");
    private final By submit = By.id("bookButton");
    private final By confirmation = By.id("confirmation");
    private final By validation = By.id("validationMessage");

    public CarRentalBookingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void openDemo() {
        driver.get(Path.of("src/test/resources/car-rental-app/index.html")
                .toAbsolutePath().toUri().toString());
    }

    public void submitBooking(String renter, String emailAddress, String category,
                              String pickupDate, String returnDate) {
        driver.findElement(name).sendKeys(renter);
        driver.findElement(email).sendKeys(emailAddress);
        driver.findElement(carType).sendKeys(category);
        driver.findElement(pickup).sendKeys(pickupDate);
        driver.findElement(returns).sendKeys(returnDate);
        driver.findElement(submit).click();
    }

    public void submitEmptyForm() {
        driver.findElement(submit).click();
    }

    public String confirmationText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmation)).getText();
    }

    public String validationText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(validation)).getText();
    }
}
