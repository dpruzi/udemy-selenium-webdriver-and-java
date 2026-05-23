package base;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager extends BasePage {
	
	public static ExtentReports extentReport;
	public static String extentReportPrefix;
	public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	public ExtentManager() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	public static ExtentReports getReport() {
		if (extentReport == null) {
			setupExtentReport("Live Project 1");
		}
		return extentReport;
	}
	
	public static ExtentReports setupExtentReport (String _testName) {
		extentReport = new ExtentReports();
		ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir") + "/report/"
		+ extentReportsPrefix_Name(_testName) + ".html");
		extentReport.attachReporter(spark);
		
		extentReport.setSystemInfo("Tester", "My Name");
		spark.config().setReportName("Regression Test");
		spark.config().setDocumentTitle("Test Results");
		spark.config().setTheme(Theme.DARK);
		
		return extentReport;
	}
	
	public static String extentReportsPrefix_Name (String _testName) {
		
		String date = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		extentReportPrefix = _testName + "_" + date;
		return extentReportPrefix;
	}
	
	public static void flushReport() {
		extentReport.flush();
	}
	
	public synchronized static ExtentTest getTest() {
		return extentTest.get();
	}
	
	public synchronized static ExtentTest createTest (String _name, String _description) {
		ExtentTest test = extentReport.createTest(_name, _description);
		extentTest.set(test);
		return getTest();
	}
	
	public synchronized static void log (String _message) {
		getTest().info(_message);
	}
	
	public synchronized static void pass (String _message) {
		getTest().pass(_message);
	}
	
	public synchronized static void fail (String _message) {
		getTest().fail(_message);
	}
	
	public synchronized static void attachImage() {
		getTest().addScreenCaptureFromPath(getScreenshotDestinationPath());
	}
}
