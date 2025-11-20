package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestNGListener implements ITestListener
{

    ExtentReports extent = ExtentReportManager.getReportInstance();
    ExtentTest test;

    public void onTestStart(ITestResult result) 
    {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    
    public void onTestSuccess(ITestResult result)
    {
        test.pass("Test passed");
    }

    
    public void onTestFailure(ITestResult result)
    {
        test.fail(result.getThrowable());
    }

    
    public void onTestSkipped(ITestResult result) {}

    
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}

    
    public void onTestFailedWithTimeout(ITestResult result) {}

    
    public void onStart(ITestContext context) {}

    
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}