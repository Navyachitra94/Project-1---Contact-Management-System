package test;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.ContactPage;
import Pages.LoginPage;
import utils.DataProviders;
import utils.TestBase;

import java.time.Duration;

public class TC003_AddContactFunctionality extends TestBase {

    private final String BASE_URL = "https://thinking-tester-contact-list.herokuapp.com/";

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private void loginBeforeContact() {
        LoginPage lp = new LoginPage(driver);
        lp.login("sarah@gmail.com", "Pass@123");
        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.id("add-contact")));
    }

    // ---------------------------------------------------------
    // 1️⃣ Add Contact With Valid Full Details
    // ---------------------------------------------------------
    @Test(dataProvider = "validContactData", dataProviderClass = DataProviders.class)
    public void verifyAddContactValid(
            String fn, String ln, String dob,
            String mail, String phone,
            String st1, String st2, String city,
            String state, String postal, String country,
            String expected) {

        driver.get(BASE_URL);
        loginBeforeContact();

        getWait().until(ExpectedConditions.elementToBeClickable(By.id("add-contact"))).click();

        ContactPage ap = new ContactPage(driver);
        ap.addContact(fn, ln, dob, mail, phone, st1, st2, city, state, postal, country);

        boolean listVisible = getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("add-contact")))
                .isDisplayed();

        Assert.assertTrue(listVisible, "Contact should be added successfully.");
    }

    // ---------------------------------------------------------
    // 2️⃣ Missing Required Fields
    // ---------------------------------------------------------
    @Test(dataProvider = "missingRequiredFieldsContact", dataProviderClass = DataProviders.class)
    public void verifyMissingRequiredFields(
            String fn, String ln, String dob,
            String mail, String phone,
            String st1, String st2, String city,
            String state, String postal, String country,
            String marker) {

        driver.get(BASE_URL);
        loginBeforeContact();

        getWait().until(ExpectedConditions.elementToBeClickable(By.id("add-contact"))).click();

        ContactPage ap = new ContactPage(driver);
        ap.addContact(fn, ln, dob, mail, phone, st1, st2, city, state, postal, country);

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")));

        Assert.assertTrue(ap.isErrorDisplayed(),
                "Expected required field error message for missing First Name or Last Name.");
    }

    // ---------------------------------------------------------
    // 3️⃣ Invalid Phone Number (alphabets)
    // ---------------------------------------------------------
    @Test(dataProvider = "invalidPhoneContact", dataProviderClass = DataProviders.class)
    public void verifyInvalidPhone(
            String fn, String ln, String dob,
            String mail, String phone,
            String st1, String st2, String city,
            String state, String postal, String country,
            String marker) {

        driver.get(BASE_URL);
        loginBeforeContact();

        getWait().until(ExpectedConditions.elementToBeClickable(By.id("add-contact"))).click();

        ContactPage ap = new ContactPage(driver);
        ap.addContact(fn, ln, dob, mail, phone, st1, st2, city, state, postal, country);

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")));

        Assert.assertTrue(ap.isErrorDisplayed(),
                "Expected validation error for non-numeric phone number.");
    }

    // ---------------------------------------------------------
    // 4️⃣ Duplicate Contact
    // ---------------------------------------------------------
    @Test(dataProvider = "duplicateContactData", dataProviderClass = DataProviders.class)
    public void verifyDuplicateContact(
            String fn, String ln, String dob,
            String mail, String phone,
            String st1, String st2, String city,
            String state, String postal, String country,
            String marker) {

        driver.get(BASE_URL);
        loginBeforeContact();

        ContactPage ap = new ContactPage(driver);

        // Add first time
        getWait().until(ExpectedConditions.elementToBeClickable(By.id("add-contact"))).click();
        ap.addContact(fn, ln, dob, mail, phone, st1, st2, city, state, postal, country);

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.id("add-contact")));

        // Add duplicate second time
        getWait().until(ExpectedConditions.elementToBeClickable(By.id("add-contact"))).click();
        ap.addContact(fn, ln, dob, mail, phone, st1, st2, city, state, postal, country);

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")));

        Assert.assertTrue(ap.isErrorDisplayed(),
                "Expected duplicate contact error.");
    }

    // ---------------------------------------------------------
    // 5️⃣ Form Reset After Adding Contact
    // ---------------------------------------------------------
    @Test(dataProvider = "validContactData", dataProviderClass = DataProviders.class)
    public void verifyFormReset(
            String fn, String ln, String dob,
            String mail, String phone,
            String st1, String st2, String city,
            String state, String postal, String country,
            String marker) {

        driver.get(BASE_URL);
        loginBeforeContact();

        ContactPage ap = new ContactPage(driver);

        // Add contact once
        getWait().until(ExpectedConditions.elementToBeClickable(By.id("add-contact"))).click();
        ap.addContact(fn, ln, dob, mail, phone, st1, st2, city, state, postal, country);

        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.id("add-contact")));

        // Open Add Contact again
        getWait().until(ExpectedConditions.elementToBeClickable(By.id("add-contact"))).click();

        String fnValue = getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")))
                .getAttribute("value");

        Assert.assertEquals(fnValue, "",
                "Form fields should reset for new entry.");
    }
}
