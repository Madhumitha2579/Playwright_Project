package Listeners;

import Base.PlaywrightFactory;
import Utilities.ExtentManager;
import Utilities.ScreenshotUtil;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static ExtentReports extent =
            ExtentManager.getInstance();

    private static ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("========== TEST SUITE STARTED ==========");
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName());

        test.set(extentTest);

        System.out.println(
                "STARTED : " + result.getName()
        );
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test Passed");

        System.out.println(
                "PASSED : " + result.getName()
        );
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println(
                "FAILED : " + result.getName()
        );

        test.get().fail(result.getThrowable());

        String screenshotPath =
                ScreenshotUtil.captureScreenshot(
                        result.getName()
                );

        try {
            test.get().addScreenCaptureFromPath(
                    "../" + screenshotPath
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println(
                "Screenshot Saved : " + screenshotPath
        );
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.get().skip(
                "Test Skipped"
        );

        System.out.println(
                "SKIPPED : " + result.getName()
        );
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

        System.out.println(
                "========== TEST SUITE FINISHED =========="
        );
    }
}