package test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import Pages.LoginPage;
import utils.DataProviders;
import utils.TestBase;

public class TC001_LoginFunctionality extends TestBase {

    private final String BASE_URL = "https://thinking-tester-contact-list.herokuapp.com/";

    WebDriverWait wait;

    /**
     * Verify login with valid credentials
     */
    @Test(dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
    public void verifyLoginWithValidCredentials(String email, String password, String expectedMarker) {

        driver.get(BASE_URL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        LoginPage lp = new LoginPage(driver);

        lp.login(email, password);

        // WAIT until user is redirected to /contactList
        wait.until(ExpectedConditions.urlContains("contactList"));

        boolean redirected = driver.getCurrentUrl().contains("contactList");
        Assert.assertTrue(redirected, "Expected redirect to contact list page after successful login.");
    }

    /**
     * Verify login with incorrect password
     */
    @Test(dataProvider = "incorrectPasswordData", dataProviderClass = DataProviders.class)
    public void verifyLoginWithIncorrectPassword(String email, String wrongPassword, String expectedError) {

        driver.get(BASE_URL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        LoginPage lp = new LoginPage(driver);

        lp.login(email, wrongPassword);

        // WAIT → expected to remain on login page
        wait.until(ExpectedConditions.urlContains("login"));

        boolean stillOnLogin = driver.getCurrentUrl().contains("login");
        Assert.assertTrue(stillOnLogin,
                "Expected login to fail and remain on login page for wrong password.");
    }

    /**
     * Verify login with empty fields
     */
    @Test(dataProvider = "emptyLoginData", dataProviderClass = DataProviders.class)
    public void verifyLoginWithEmptyFields(String email, String password, String marker) {

        driver.get(BASE_URL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        LoginPage lp = new LoginPage(driver);

        lp.enterEmail(email);
        lp.enterPassword(password);

        // Wait for both fields to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));

        lp.clickLogin();

        // HTML5 validation message check
        String emailValidation = driver.findElement(By.id("email")).getAttribute("validationMessage");
        String passValidation = driver.findElement(By.id("password")).getAttribute("validationMessage");

        boolean anyValidation = (!emailValidation.isEmpty() || !passValidation.isEmpty());

        Assert.assertTrue(anyValidation,
                "Expected HTML5 required-field validation for empty fields.");
    }

    /**
     * Verify login with invalid email format
     */
    @Test(dataProvider = "invalidEmailFormatLogin", dataProviderClass = DataProviders.class)
    public void verifyLoginWithInvalidEmailFormat(String email, String password, String marker) {

        driver.get(BASE_URL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        LoginPage lp = new LoginPage(driver);

        lp.enterEmail(email);
        lp.enterPassword(password);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));

        lp.clickLogin();

        // Browser HTML5 invalid email validation
        String emailValidation = driver.findElement(By.id("email")).getAttribute("validationMessage");

        Assert.assertFalse(emailValidation.isEmpty(),
                "Expected browser HTML5 invalid email format validation.");
    }

    /**
     * Verify password field masks input
     */
    @Test(dataProvider = "passwordMaskData", dataProviderClass = DataProviders.class)
    public void verifyPasswordFieldMasksInput(String samplePassword) {

        driver.get(BASE_URL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        LoginPage lp = new LoginPage(driver);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));

        lp.enterPassword(samplePassword);

        String type = driver.findElement(By.id("password")).getAttribute("type");
        Assert.assertEquals(type, "password", "Password field should mask input.");
    }
}
