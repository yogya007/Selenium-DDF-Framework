package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager 
{
	static ExtentReports extent;

    public static ExtentReports getReportInstance()
    {

        String path = System.getProperty("user.dir") + "/reports/extent-report.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        
        reporter.config().setReportName("Automation Test Report");
        reporter.config().setDocumentTitle("Test Results");

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Tester", "Yogesh Bhosale");
        extent.setSystemInfo("Environment", "QA");

        return extent;
    }
	
	
	
	
	
	
}
