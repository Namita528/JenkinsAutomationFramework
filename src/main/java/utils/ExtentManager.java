package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	public static ExtentReports createInstance() {
		ExtentSparkReporter reporter = new ExtentSparkReporter("report/extent_report.html");
		reporter.config().setDocumentTitle("Automation Test Report");
		reporter.config().setReportName("Swag Labs Selenium Test");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		return extent;
	}
}
