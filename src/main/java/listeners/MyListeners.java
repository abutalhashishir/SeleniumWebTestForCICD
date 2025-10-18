package listeners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utils.ExtentReporter;
import utils.Utilities;

public class MyListeners implements ITestListener {

    private ExtentReports extentReport;
    private ExtentTest extentTest;

    @Override
    public void onStart(ITestContext context) {
        extentReport = ExtentReporter.generateExtentReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        extentTest = extentReport.createTest(result.getName());
        extentTest.log(Status.INFO, result.getName() + " started executing");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.log(Status.PASS, result.getName() + " passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = getDriverFromTestResult(result);

        if (driver != null) {
            String screenshotPath = Utilities.captureScreenshot(driver, result.getName());
            System.out.println("Screenshot saved at: " + screenshotPath);
            extentTest.addScreenCaptureFromPath(screenshotPath);
        } else {
            System.out.println("Driver is null, screenshot not captured!");
        }

        extentTest.log(Status.FAIL, result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        extentTest.log(Status.SKIP, result.getName() + " skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extentReport.flush();

        try {
            String reportPath = System.getProperty("user.dir") + File.separator
                                + "test-output" + File.separator + "ExtentReports"
                                + File.separator + "extentReport.html";
            File reportFile = new File(reportPath);
            if (reportFile.exists()) {
                Desktop.getDesktop().browse(reportFile.toURI());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Safely get WebDriver instance from test class or superclass
     */
    private WebDriver getDriverFromTestResult(ITestResult result) {
        Object testInstance = result.getInstance();
        Class<?> clazz = testInstance.getClass();
        WebDriver driver = null;

        while (clazz != null) {
            try {
                java.lang.reflect.Field field = clazz.getDeclaredField("driver");
                field.setAccessible(true);
                driver = (WebDriver) field.get(testInstance);
                break;
            } catch (NoSuchFieldException | IllegalAccessException e) {
                clazz = clazz.getSuperclass();
            }
        }

        return driver;
    }
}
