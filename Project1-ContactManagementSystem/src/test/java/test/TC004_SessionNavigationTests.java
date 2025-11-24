package test;

import Pages.LoginPage;
import utils.DataProviders;
import utils.TestBase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC004_SessionNavigationTests extends TestBase {

    private final String baseUrl = "https://thinking-tester-contact-list.herokuapp.com";
    private final String contactListPath = "https://thinking-tester-contact-list.herokuapp.com/contactList";

    private By logoutBtn = By.id("logout");
    private By loginSubmitBtn = By.id("submit");
    private By contactRows = By.cssSelector("tr.contactTableBodyRow");

    private WebDriverWait pagewait() {
        return new WebDriverWait(driver, Duration.ofSeconds(8));
    }

    //1️. Logout redirects to login page **/
    @Test(priority = 1, dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
    public void testLogoutRedirectsToLoginPage(String email, String password, String expectedPage) {

        LoginPage login = new LoginPage(driver);

        driver.get(baseUrl);
        login.login(email, password);

        WebElement logout = pagewait().until(ExpectedConditions.visibilityOfElementLocated(logoutBtn));
        Assert.assertTrue(logout.isDisplayed(), "Login failed.");

        logout.click();

        WebElement loginBtn = pagewait().until(ExpectedConditions.visibilityOfElementLocated(loginSubmitBtn));
        Assert.assertTrue(loginBtn.isDisplayed(), "Should redirect to login page after logout.");
    }

    //2. Login state persists after refresh **/
    @Test(priority = 2, dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
    public void testLoginStatePersistsOnRefresh(String email, String password, String expectedPage) {

        LoginPage login = new LoginPage(driver);

        driver.get(baseUrl);
        login.login(email, password);

        pagewait().until(ExpectedConditions.visibilityOfElementLocated(logoutBtn));

        driver.navigate().refresh();

        pagewait().until(ExpectedConditions.visibilityOfElementLocated(logoutBtn));
        pagewait().until(ExpectedConditions.presenceOfElementLocated(contactRows));

        Assert.assertTrue(driver.findElements(contactRows).size() > 0,
                "Contact list should remain visible after refresh.");
    }

    //3️. Login required to access contact list **/
    @Test(priority = 3)
    public void testLoginRequiredToAccessContactList() {

        driver.get(baseUrl);
        driver.get(contactListPath);

        WebElement loginBtn =
                pagewait().until(ExpectedConditions.visibilityOfElementLocated(loginSubmitBtn));

        Assert.assertTrue(loginBtn.isDisplayed(),
                "Must redirect to login page when accessing contact list without login.");
    }

    //4️. Cannot go back to contact list after logout **/
    @Test(priority = 4, dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
    public void testCannotGoBackToContactListAfterLogout(String email, String password, String expectedPage) {

        LoginPage login = new LoginPage(driver);

        driver.get(baseUrl);
        login.login(email, password);

        pagewait().until(ExpectedConditions.visibilityOfElementLocated(logoutBtn));

        driver.findElement(logoutBtn).click();

        pagewait().until(ExpectedConditions.visibilityOfElementLocated(loginSubmitBtn));

        driver.navigate().back();

        pagewait().until(ExpectedConditions.visibilityOfElementLocated(loginSubmitBtn));

        Assert.assertEquals(driver.findElements(logoutBtn).size(), 0,
                "Logout button must NOT appear after pressing back.");
    }
}
