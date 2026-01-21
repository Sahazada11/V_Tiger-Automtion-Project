package genericUtility;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListnersImplimentations implements ITestListener {
	
	//Global Variable Which is required we took from various method.

	ExtentTest test;
	ExtentReports reports;
	JavaUtility jUtil=new JavaUtility();
	String dateStamp = jUtil.getCalendareDetails("DD-MM-YYY hh-mm-ss");

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName(); 
		System.out.println(methodName+" On Test start executed");
		
		Reporter.log(methodName+" On Test start executed");
		
		//Creating Field in generated report for every @Test method executing
		 test = reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName(); 
		System.out.println(methodName+" On Test Success executed");
		
		Reporter.log(methodName+" On Test Success executed");
		
		test.log(Status.PASS,methodName+" On Test Success executed" );
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName(); 
		System.out.println(methodName+" On Test Failure executed");
		
		Reporter.log(methodName+" On Test Failure executed");
		
		test.log(Status.FAIL, methodName+" On Test Failure executed");
		test.log(Status.INFO, result.getThrowable());
		String screenshotName=methodName+"-"+dateStamp;
		SeleniumUtility sUtil=new SeleniumUtility();
		try {
			String path = sUtil.getWebpageScreenShot(BaseClass.sDriver, screenshotName);
			test.addScreenCaptureFromPath(path);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName(); 
		System.out.println(methodName+" On Test Skipped executed");
		
		Reporter.log(methodName+" On Test Skipped executed");
		
		test.log(Status.SKIP,methodName+" On Test Skipped executed" );
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
//		String methodName = result.getMethod().getMethodName(); 
		System.out.println(" On start executed");
		Reporter.log(" On  start executed");
		
		//Configuring the Extent Reports
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extents Reports\\report-"+ dateStamp+".html");
		reporter.config().setDocumentTitle("V_Tiger Report");
		reporter.config().setTheme(Theme.DARK);
		reporter.config().setReportName("V_Tiger");
		
		
		//Generating an Empty report
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL", "http://localhost:8888");
		reports.setSystemInfo("Base Platform", "Windows");
		reports.setSystemInfo("Base Browser", "Chrome");
		reports.setSystemInfo("Test Engineer", "Shaikh");
		
		
	}

	@Override
	public void onFinish(ITestContext context) {
//		String methodName = result.getMethod().getMethodName(); 
		System.out.println(" On Finish executed");
		Reporter.log(" On Finish executed");
		reports.flush();
	}
	
}
