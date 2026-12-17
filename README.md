# Car Rental Booking – Selenium Automation Framework

**Tech stack:** Java 17, Selenium WebDriver, Maven, Page Object Model (POM), JUnit 5, TestNG, Spock (Groovy), WebDriverManager.

A portfolio UI automation project for a local car-rental demo page. The included HTML app makes the tests independent of third-party website availability.

## Scenarios
- Submit a valid car booking and verify confirmation.
- Submit an empty form and verify required-field validation.
- Run equivalent UI checks with JUnit 5, TestNG and Spock.
- Reuse locators and page actions through Page Object Model.

## Requirements
- JDK 17+
- Maven 3.8+
- Google Chrome
- Internet access on first run for Maven dependencies and WebDriverManager.

## Run
```bash
# JUnit 5 and Spock
mvn clean test

# TestNG separately
mvn -Ptestng clean test

# Show the Chrome window instead of headless mode
mvn clean test -Dheadless=false
mvn -Ptestng clean test -Dheadless=false
```

## Structure
```text
src/main/java/com/mayuripatil/carrental/
  driver/DriverFactory.java
  pages/CarRentalBookingPage.java
src/test/
  java/com/mayuripatil/carrental/JUnit/CarRentalBookingJUnitTest.java
  java/com/mayuripatil/carrental/TestNG/CarRentalBookingTestNGTest.java
  groovy/com/mayuripatil/carrental/CarRentalBookingSpec.groovy
  resources/car-rental-app/index.html
```

## Important portfolio note
This is a **demo test automation framework**, not a production car-rental application and it does not connect to a real rental company. Run the tests locally, understand the code and verify the results before listing it on your resume. Do not claim tests passed unless you have run them successfully.

## GitHub upload
Create an empty GitHub repository named `car-rental-selenium-automation`, extract this ZIP, open a terminal in the extracted folder and run:
```bash
git init
git add .
git commit -m "Add car rental Selenium automation framework"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/car-rental-selenium-automation.git
git push -u origin main
```
Replace `YOUR-USERNAME` with your GitHub username.
