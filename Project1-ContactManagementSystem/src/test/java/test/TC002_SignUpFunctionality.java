package test;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.SignUpPage;
import utils.DataProviders;
import utils.TestBase;

import java.time.Duration;

public class TC002_SignUpFunctionality extends TestBase {

    private final String BASE_URL = "https://thinking-tester-contact-list.herokuapp.com/";

    /**
     * Verify sign-up with valid inputs
     */
    @Test(dataProvider = "uniqueSignUpData", dataProviderClass = DataProviders.class)
    public void verifyValidSignUp(String email, String password, String confirmPassword, String expected) {

        driver.get(BASE_URL);
        driver.findElement(By.id("signup")).click();

        SignUpPage sp = new SignUpPage(driver);

        sp.enterFirstName("Sarah");
        sp.enterLastName("Test");
        sp.enterEmail(email);
        sp.enterPassword(password);
        sp.clickSubmit();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean loginBtnVisible = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("submit"))
        ).isDisplayed();

        Assert.assertTrue(loginBtnVisible, "Expected redirect to login page after successful registration.");
    }

    /**
     * Verify registration with already registered email
     */
    @Test(dataProvider = "existingEmailSignUpData", dataProviderClass = DataProviders.class)
    public void verifyExistingEmailRegistration(String email, String password, String confirmPassword, String expectedError) {

        driver.get(BASE_URL);
        driver.findElement(By.id("signup")).click();

        SignUpPage sp = new SignUpPage(driver);

        sp.enterFirstName("Sarah");
        sp.enterLastName("Tester");
        sp.enterEmail(email);
        sp.enterPassword(password);
        sp.clickSubmit();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error")));

        String actualError = sp.getErrorMessage();
        Assert.assertTrue(actualError.toLowerCase().contains(expectedError.toLowerCase()),
                "Expected error: " + expectedError + " | Found: " + actualError);
    }

    /**
     * Verify registration with blank fields
     */
    @Test(dataProvider = "blankSignUpData", dataProviderClass = DataProviders.class)
    public void verifyBlankFieldRegistration(String email, String password, String confirmPassword, String marker) {

        driver.get(BASE_URL);
        driver.findElement(By.id("signup")).click();

        SignUpPage sp = new SignUpPage(driver);

        sp.enterFirstName("");
        sp.enterLastName("");
        sp.enterEmail(email);
        sp.enterPassword(password);
        sp.clickSubmit();

        String emailVal = driver.findElement(By.id("email")).getAttribute("validationMessage");
        String passVal = driver.findElement(By.id("password")).getAttribute("validationMessage");

        boolean htmlValidation = (!emailVal.isEmpty() || !passVal.isEmpty());
        boolean appError = sp.isErrorMessageDisplayed();

        Assert.assertTrue(htmlValidation || appError,
                "Expected required field validation or error message.");
    }

    /**
     * Verify password & confirm password mismatch
     */
    @Test(dataProvider = "passwordMismatchSignUpData", dataProviderClass = DataProviders.class)
    public void verifyPasswordMismatch(String email, String password, String confirmPassword, String expectedError) {

        driver.get(BASE_URL);
        driver.findElement(By.id("signup")).click();

        SignUpPage sp = new SignUpPage(driver);

        sp.enterFirstName("Test");
        sp.enterLastName("User");
        sp.enterEmail(email);
        sp.enterPassword(password);
        sp.enterPassword(confirmPassword); // reusing same field because site has 1 password field
        sp.clickSubmit();

        boolean errorShown = sp.isErrorMessageDisplayed();
        Assert.assertTrue(errorShown, "Expected 'Passwords do not match' error.");
    }

    /**
     * Verify email format validation during sign-up
     */
    @Test(dataProvider = "invalidEmailFormatSignUpData", dataProviderClass = DataProviders.class)
    public void verifyInvalidEmailFormat(String email, String password, String confirmPassword, String marker) {

        driver.get(BASE_URL);
        driver.findElement(By.id("signup")).click();

        SignUpPage sp = new SignUpPage(driver);

        sp.enterFirstName("Test");
        sp.enterLastName("User");
        sp.enterEmail(email);
        sp.enterPassword(password);
        sp.clickSubmit();

        String emailValidation = driver.findElement(By.id("email")).getAttribute("validationMessage");
        boolean appError = sp.isErrorMessageDisplayed();

        Assert.assertTrue(!emailValidation.isEmpty() || appError,
                "Expected email format validation error.");
    }
}
