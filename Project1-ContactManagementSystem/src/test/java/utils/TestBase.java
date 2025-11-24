package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.Status;

import java.lang.reflect.Method;

public class TestBase {
    
    protected WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;
    protected static ExtentSparkReporter htmlReporter;

    @BeforeSuite
    public void setUpReport() {
        htmlReporter = new ExtentSparkReporter("test-output/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
    }

    @Parameters({"browser","pageType"})
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser, @Optional("login") String pageType, Method method) {
        test = extent.createTest(method.getName());

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        driver.manage().window().maximize();
        driver.get("https://thinking-tester-contact-list.herokuapp.com/");

        if (pageType.equalsIgnoreCase("login")) {            
            test.log(Status.INFO, "Starting test on Login Page");
        } else if (pageType.equalsIgnoreCase("signUp")) {
            driver.findElement(By.id("login")).click(); // Adjust locator as needed
            driver.findElement(By.id("signup")).click();
            test.log(Status.INFO, "Started test on Sign Up Page via Login page");
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            test.log(Status.INFO, "Browser closed");
        }
    }

    @AfterSuite
    public void tearDownReport() {
        extent.flush();  // Write everything to the report
    }
}
