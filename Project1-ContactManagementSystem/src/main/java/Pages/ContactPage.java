package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactPage {

    private WebDriver driver;

    private final By firstName = By.id("firstName");
    private final By lastName = By.id("lastName");
    private final By dob = By.id("birthdate");
    private final By email = By.id("email");
    private final By phone = By.id("phone");
    private final By street1 = By.id("street1");
    private final By street2 = By.id("street2");
    private final By city = By.id("city");
    private final By state = By.id("stateProvince");
    private final By postalCode = By.id("postalCode");
    private final By country = By.id("country");
    private final By submitBtn = By.id("submit");
    private final By cancelBtn = By.id("cancel");
    private final By editBtn = By.id("edit-contact");
    private final By deleteBtn = By.id("delete");
    private final By returnBtn = By.id("return");

    // row locators (example rows you had)
    private final By clickcontact1 = By.xpath("//tr[@class='contactTableBodyRow'][td[normalize-space()='Sarah James']]");
    private final By clickcontact2 = By.xpath("//tr[@class='contactTableBodyRow'][td[normalize-space()='Sarah James']]");
    private final By clickcontact3 = By.xpath("//tr[@class='contactTableBodyRow'][td[normalize-space()='Karim bhai']]");

    // toast / message
    private final By toastMessage = By.cssSelector(".toast, .message, .alert");

    private final By errorMsg = By.cssSelector(".error");

    public ContactPage(WebDriver driver) {
        this.driver = driver;
    }

    /* ---------------- form field helpers ---------------- */

    public void enterFirstName(String text) {
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys(text);
    }

    public void enterLastName(String text) {
        driver.findElement(lastName).clear();
        driver.findElement(lastName).sendKeys(text);
    }

    public void enterDob(String text) {
        driver.findElement(dob).clear();
        driver.findElement(dob).sendKeys(text);
    }

    public void enterEmail(String text) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(text);
    }

    public void enterPhone(String text) {
        driver.findElement(phone).clear();
        driver.findElement(phone).sendKeys(text);
    }

    public void enterStreet1(String text) {
        driver.findElement(street1).clear();
        driver.findElement(street1).sendKeys(text);
    }

    public void enterStreet2(String text) {
        driver.findElement(street2).clear();
        driver.findElement(street2).sendKeys(text);
    }

    public void enterCity(String text) {
        driver.findElement(city).clear();
        driver.findElement(city).sendKeys(text);
    }

    public void enterState(String text) {
        driver.findElement(state).clear();
        driver.findElement(state).sendKeys(text);
    }

    public void enterPostalCode(String text) {
        driver.findElement(postalCode).clear();
        driver.findElement(postalCode).sendKeys(text);
    }

    public void enterCountry(String text) {
        driver.findElement(country).clear();
        driver.findElement(country).sendKeys(text);
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }

    public void clickCancel() {
        driver.findElement(cancelBtn).click();
    }

    /* ---------------- contact helpers ---------------- */

    /**
     * Simple defensive check that key form fields are visible.
     */
    public boolean isContactFormLoaded() {
        try {
            return driver.findElement(firstName).isDisplayed()
                    && driver.findElement(lastName).isDisplayed()
                    && driver.findElement(email).isDisplayed()
                    && driver.findElement(phone).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click the sample contact row 1 (Lathika James).
     * If you need a dynamic version, I can add clickRowByName(String name).
     */
    public void clickContact1() {
        driver.findElement(clickcontact1).click();
    }

    public void clickContact2() {
        driver.findElement(clickcontact2).click();
    }

    public void clickContact3() {
        driver.findElement(clickcontact3).click();
    }

    public void clickDelete() {
        driver.findElement(deleteBtn).click();
    }

    /**
     * Wait for toast/success message to appear.
     */
    public boolean waitForToast(int seconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Returns true if a toast element is currently visible (no wait).
     */
    public boolean isToastVisible() {
        try {
            return driver.findElement(toastMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click an OK/Close button on toast/modal if present.
     */
    public void clickToastOkIfPresent() {
        try {
            By okBtn1 = By.xpath("//button[normalize-space()='OK' or normalize-space()='Ok' or normalize-space()='ok']");
            By closeBtn = By.cssSelector(".toast .close, .toast .btn-close, .close-toast, .toast-close");
            if (!driver.findElements(okBtn1).isEmpty()) {
                driver.findElement(okBtn1).click();
                return;
            }
            if (!driver.findElements(closeBtn).isEmpty()) {
                driver.findElement(closeBtn).click();
            }
        } catch (Exception ignored) { }
    }

    /**
     * Accept a browser JS alert if present (safe no-op if not).
     */
    public void acceptBrowserAlertIfPresent() {
        try {
            driver.switchTo().alert().accept();
        } catch (NoAlertPresentException e) {
            // no alert — ignore
        }
    }

    /* ---------------- validation / misc ---------------- */

    public boolean isErrorDisplayed() {
        try {
            return driver.findElement(errorMsg).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMsg).getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * FULL Add Contact (all fields)
     */
    public void addContact(String fn, String ln, String dobTxt, String emailTxt,
                           String phoneTxt, String st1, String st2,
                           String cityTxt, String stateTxt,
                           String postalTxt, String countryTxt) {

        enterFirstName(fn);
        enterLastName(ln);
        enterDob(dobTxt);
        enterEmail(emailTxt);
        enterPhone(phoneTxt);
        enterStreet1(st1);
        enterStreet2(st2);
        enterCity(cityTxt);
        enterState(stateTxt);
        enterPostalCode(postalTxt);
        enterCountry(countryTxt);
        clickSubmit();
    }
}
