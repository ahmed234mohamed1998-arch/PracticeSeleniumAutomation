package TestComponents;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import resources.ExtentReporterNG;

import java.io.IOException;

public class Listeners extends BaseTest implements ITestListener{
    ExtentTest test;
    ExtentReports extent = ExtentReporterNG.getReporterObject();
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
       extentTest.get().log(Status.PASS,"Test passed");
    }
    @Override
    public void onTestFailure(ITestResult result) {
        // 1. Log the failure reason to the Extent Report immediately
        extentTest.get().fail(result.getThrowable());

        String filePath = null;

        try {
            // 2. Retrieve the active driver instance from the test class
            driver = (WebDriver) result.getTestClass().getRealClass()
                    .getField("driver").get(result.getInstance());

            // 3. Take the screenshot only if the driver was successfully retrieved
            if (driver != null) {
                filePath = getScreenShot(result.getMethod().getMethodName(), driver);
            } else {
                System.err.println("Driver is null. Cannot capture screenshot for: " + result.getMethod().getMethodName());
            }

        } catch (Exception e) {
            System.err.println("Failed to look up 'driver' field or capture screenshot: " + e.getMessage());
        }

        // 4. CRITICAL SAFETY GUARD: Only attach to Extent Reports if filePath is valid
        if (filePath != null && !filePath.isEmpty()) {
            extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
        } else {
            System.err.println("Skipping Extent Reports screen capture attachment because filePath is null/empty.");
        }
    }
    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        ITestListener.super.onTestFailedWithTimeout(result);
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

}
