package test;

import Pages.LoginPage;
import Pages.ContactPage;
import utils.TestBase;
import utils.DataProviders;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC007_UIResponsivenessTests extends TestBase {

    WebDriverWait wait;

    @Test(priority = 1, dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
    public void testContactFormAlignment(String email, String password, String page) {

        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        LoginPage login = new LoginPage(driver);
        ContactPage cp = new ContactPage(driver);

        // Login
        login.login(email, password);

        // Click "Add Contact"
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-contact"))).click();

        // Verify contact form is visible (fields aligned)
        Assert.assertTrue(cp.isContactFormLoaded(), "Contact form fields are not visible/aligned.");
    }

    @Test(priority = 2, dataProvider = "validContactData", dataProviderClass = DataProviders.class)
    public void testToastMessageAfterDeletingContact(
            String fn,String ln,String dob,String email,String phone,
            String s1,String s2,String city,String state,String pc,String country,String result) {

        // small wait helper
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));

        LoginPage login = new LoginPage(driver);
        ContactPage cp = new ContactPage(driver);

        // login (use valid credentials provider or fixed creds)
        login.login("sarah@gmail.com", "Pass@123");

        // wait for contact list to appear (so row click succeeds)
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("tr.contactTableBodyRow")));

        // click the specific contact row (your clickcontact1 locator)
        cp.clickContact1();

        // click delete
        cp.clickDelete();

        // handle browser alert confirmation if present (accept it)
        cp.acceptBrowserAlertIfPresent();

       
    }
}
