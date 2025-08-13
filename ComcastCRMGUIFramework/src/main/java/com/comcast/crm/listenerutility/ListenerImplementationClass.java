package com.comcast.crm.listenerutility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;

public class ListenerImplementationClass implements ITestListener, ISuiteListener {
	public ExtentReports report;
	public static ExtentTest test;
	
	public void onStart(ISuite suite) {
		// TODO Auto-generated method stub
		System.out.println("Report configuration");
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		
		// spark report config
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report_"+time+".html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);

		// add env information and create test
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("BROWSER", "CHROME-100");

	}

	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		System.out.println("Report backUP");
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("===== =====>" + result.getMethod().getMethodName() + "<======START======");
	  test = report.createTest(result.getMethod().getMethodName());
	  UtilityClassObject.setTest(test);
	  test.log(Status.INFO, result.getMethod().getMethodName()+"==> STARTED <==");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("===== =====>" + result.getMethod().getMethodName() + "<======END======");
		test.log(Status.PASS, result.getMethod().getMethodName()+"==> COMPLETED <==");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();

		// Take screenshot
		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		String filePath = ts.getScreenshotAs(OutputType.BASE64);
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		test.addScreenCaptureFromBase64String(filePath, testName+"_"+time);
		test.log(Status.FAIL, result.getMethod().getMethodName()+"==> FAILED <==");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub

	}
//
//	@Override
//	public int hashCode() {
//		// TODO Auto-generated method stub
//		return super.hashCode();
//	}
//
//	@Override
//	public boolean equals(Object obj) {
//		// TODO Auto-generated method stub
//		return super.equals(obj);
//	}
//
//	@Override
//	protected Object clone() throws CloneNotSupportedException {
//		// TODO Auto-generated method stub
//		return super.clone();
//	}
//
//	@Override
//	public String toString() {
//		// TODO Auto-generated method stub
//		return super.toString();
//	}
//
//	@Override
//	protected void finalize() throws Throwable {
//		// TODO Auto-generated method stub
//		super.finalize();
//	}

}

//
////step 01:create an object to EventFiring WebDriver
//		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
//	  
//		//step 02:use getScreenshotAs method to get the file type of screenshot
//		File srcFile=ts.getScreenshotAs(OutputType.FILE);

//
////step 03:store screenshot in local driver
//		try {
//			FileUtils.copyFile(srcFile, new File("./CreateInvoiceTest/"+testName+"+"+time+".png"));
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			}
//

// TODO Auto-generated method stub
//WebDriver driver=new ChromeDriver();
//driver.get("http://49.249.28.218:8888/");

//my intention here is i want to write my screenshot program on ontest failure
//let me capture the test method name because to capture the test method name because i want to take the screenshot with my testcase name
//so let me store this in a variable String testName inside this variable i have the failed testcase name
//now i will copy my screenshot prgm inside this method bcz i know i want to take screenshot only for the failure
//i dont want to take the screenshot for passed test case
//just copy the screenshot prgm and go to the class and paste it here
//here we get file util error because the common io jar is not available in new project
//copy the dependency
