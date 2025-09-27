package com.crm.Vtiger.GenericLibrary;


import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementation extends Baseclass1 implements ITestListener{
		ExtentReports report;
		ExtentTest test;
		@Override
		public void onTestStart(ITestResult result) {
			String methodname=result.getName();
		  test = report.createTest(methodname);
		
//			ITestListener.super.onTestStart(result);
//			Reporter.log("test script executtion started",true);
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			String methodname=result.getName();
			test.log(Status.PASS, methodname);
		}

		@Override
		public void onTestFailure(ITestResult result) {
			String name = result.getName();
			ITestListener.super.onTestFailure(result);
			TakesScreenshot t=(TakesScreenshot)driver;
			File src=t.getScreenshotAs(OutputType.FILE);
			File dest = new File("./Screenshot/"+name+".png");
			try {
				Files.copy(src, dest);
			} catch (Exception e) {
				e.printStackTrace();
			}
			test.log(Status.FAIL,name+"--->failed");
		}

		@Override
		public void onTestSkipped(ITestResult result) {
			String name=result.getName(); 
			test.log(Status.SKIP,name+"----->skipped");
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
		public void onStart(ITestContext context) {
			JavaUtility jutil=new JavaUtility();
			String dataandtime = jutil.getDataandtime("dd-MM-yyyy hh-mm-ss");
			ExtentSparkReporter reporter=new ExtentSparkReporter("./ExtentReports/report"+dataandtime+".html");
			reporter.config().setDocumentTitle("Vtiger vishnu report");
			reporter.config().setReportName("Excution document vishnu");
			reporter.config().setTheme(Theme.DARK);
			
			report=new ExtentReports();
			report.attachReporter(reporter);
			report.setSystemInfo("url", "https://localhost:8888");
			report.setSystemInfo("os", "windows");
			report.setSystemInfo("Browser", "chrome");
			report.setSystemInfo("TestEnginner", "Abhishek reddy");
		}

		@Override
		public void onFinish(ITestContext context) {
			report.flush();
		}

}
