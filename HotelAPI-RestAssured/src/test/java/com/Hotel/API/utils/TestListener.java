package com.Hotel.API.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        // ExtentReports already initialized in ExtentManager
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        ExtentTest extentTest = extent.createTest(testName);
        test.set(extentTest);
        extentTest.log(Status.INFO, "===== Starting Test: " + testName + " =====");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "✅ Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest currentTest = test.get();
        currentTest.log(Status.FAIL, "❌ Test Failed: " + result.getThrowable());

        // Fetch the last API response
        String lastResponse = ResponseUtil.getLastResponse();

        if (lastResponse != null && !lastResponse.trim().isEmpty()) {
            // Save response to file for attachment
            String respPath = ResponseUtil.saveResponseToFile(result.getMethod().getMethodName());
            if (respPath != null) {
                try {
                    currentTest.addScreenCaptureFromPath(respPath); // Attach as file
                } catch (Exception e) {
                    currentTest.log(Status.WARNING, "Could not attach response file: " + respPath);
                }
            }

            // Also log the response text directly in report
            currentTest.log(Status.INFO, "📄 API Response at failure:\n<pre>" + lastResponse + "</pre>");
        } else {
            currentTest.log(Status.INFO, "⚠ No API response captured for this test.");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "⏭ Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
