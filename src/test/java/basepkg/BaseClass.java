package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utilitypkg.ExtentReportManager;

public class BaseClass { 	 

    public static WebDriver driver;
    public ExtentReports extent;
    public ExtentTest test;

    @BeforeTest
    public void reportSetup() {
        extent = ExtentReportManager.getReportInstance();
    }

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.nykaa.com/");
    }

    @AfterMethod
    public void getResult(ITestResult result) {

        if (test != null) {

            if (result.getStatus() == ITestResult.SUCCESS) {

                test.log(Status.PASS,
                        "Test Passed : " + result.getName());

            } else if (result.getStatus() == ITestResult.FAILURE) {

                test.log(Status.FAIL,
                        "Test Failed : " + result.getName());

                test.log(Status.FAIL,
                        result.getThrowable());

            } else {

                test.log(Status.SKIP,
                        "Test Skipped : " + result.getName());
            }
        }

        driver.quit();
    }

    @AfterTest
    public void flushReport() {
        extent.flush();
    }
}