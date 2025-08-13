package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import utils.ConfigLoader;

import org.testng.annotations.*;

public class TestBase {
    protected static ExtentReports extent;
    protected static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @BeforeSuite
    public void beforeSuite() {
        extent = ExtentManager.getInstance();
        String base = ConfigLoader.get("baseUrl");
        RestAssured.baseURI = base;

        // Automatically log every request and response to console
        RestAssured.filters(
                new RequestLoggingFilter(),   // Logs request
                new ResponseLoggingFilter()   // Logs response
        );

        System.out.println("Base URI set to: " + base);
    }

    @AfterSuite
    public void afterSuite() {
        if (extent != null) extent.flush();
    }

    protected ExtentTest getTest() {
        return test.get();
    }

    @BeforeMethod
    public void beforeMethod(java.lang.reflect.Method method) {
        ExtentTest extentTest = extent.createTest(method.getName());
        test.set(extentTest);
        extentTest.info("Starting test: " + method.getName());
    }

    @AfterMethod
    public void afterMethod(org.testng.ITestResult result) {
        if (result.getStatus() == org.testng.ITestResult.FAILURE) {
            getTest().fail(result.getThrowable());
        } else if (result.getStatus() == org.testng.ITestResult.SUCCESS) {
            getTest().pass("Test passed");
        } else if (result.getStatus() == org.testng.ITestResult.SKIP) {
            getTest().skip("Test skipped");
        }
        test.remove(); // prevent memory leak
    }
}