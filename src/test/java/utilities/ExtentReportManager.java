package utilities;

import java.util.Date;
import java.util.List;
import java.io.IOException;
import java.text.SimpleDateFormat;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.Baseclass;

public class ExtentReportManager implements ITestListener
{
	ExtentSparkReporter sparkreporter;
	ExtentReports extent;
	ExtentTest test;
	String repname;
	
	public void onStart(ITestContext testcontext)
	{
	   SimpleDateFormat df = new SimpleDateFormat("yyyy.dd.MM.HH.mm.ss");
		Date dt = new Date();
		String CurrentDateTimeStamp = df.format(dt);
		String repname="Test-Report-" +CurrentDateTimeStamp + ".html";
		sparkreporter=new ExtentSparkReporter(".\\reports\\"+repname);
		sparkreporter.config().setDocumentTitle("OpenCart Automation Report");//title of report
		sparkreporter.config().setReportName("opencart Functional Testing");
		sparkreporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkreporter);
		extent.setSystemInfo("Application", "OpenCart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub-Module", "Customers");
		extent.setSystemInfo("username", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");
		
		testcontext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", "os");
		
		testcontext.getCurrentXmlTest().getParameter("chrome");
		extent.setSystemInfo("Browser", "browser");
		
		List<String> includegroups = testcontext.getCurrentXmlTest().getIncludedGroups();
		if(!includegroups.isEmpty()) {
			extent.setSystemInfo("Groups", includegroups.toString());
		}
		
	  }
	
		public void onTestSuccess(ITestResult result)
		{
			test =extent.createTest(result.getTestClass().getName());
			test.assignCategory(result.getMethod().getGroups());
			
			test.log(Status.PASS, result.getName()+"got Successfully Executed");
			
	    
	  }
	public void onTestFailure(ITestResult result) 
	{
		test =extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.FAIL, result.getName()+"got faiuled ");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		try 
		{
			String imgpath = new Baseclass().CaptureScreen(result.getName());
			test.addScreenCaptureFromPath(imgpath);
		} catch (IOException e)
		{
			e.printStackTrace();
		}
		
	  }
	public void onTestSkipped(ITestResult result)
	{
		test =extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.SKIP, result.getName()+"got Skipped ");
		test.log(Status.INFO, result.getThrowable().getMessage());
	    
	  }
	public void onFinish(ITestContext context) 
	{
		extent.flush();
		
		
	   
	  }
	
}
