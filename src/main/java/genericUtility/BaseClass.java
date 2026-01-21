package genericUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;
import pomClass.HomePage;
import pomClass.LoginPage;

public class BaseClass {
	public SeleniumUtility sUtil=new SeleniumUtility();
	public PropertiesUtility pUtil=new PropertiesUtility();
	public ExcelUtility eUtil=new ExcelUtility();
	public JavaUtility jUtil=new JavaUtility();
	public static WebDriver sDriver;
	
	public WebDriver driver;
	
	@BeforeSuite(alwaysRun=true)
	public void createDBConnection() {
		System.out.println("DB Connection Created");
	}
	@Parameters("browser")
	@BeforeClass(alwaysRun=true)
	public void browserLaunch(@Optional("chrome") String BROWSER)throws Exception{
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		sDriver=driver;
		sUtil.maximizeWindow(driver);
		sUtil.implicitlyWait(driver, 20);
		String URL=pUtil.getDataFromProperties("url");
		sUtil.accessApplication(driver, URL);
		System.out.println("Browser Launch Succesfully");
	}
	@BeforeMethod(alwaysRun=true)
	public void loginOperation()throws Exception{
		String UN = pUtil.getDataFromProperties("username");
		String PW = pUtil.getDataFromProperties("password");
		LoginPage lp = new LoginPage(driver);
		lp.loginToApplication(UN, PW);
		System.out.println("Login Done Sucessfully");
		
	}
	
	@AfterMethod(alwaysRun=true)
	public void logoutOperation() {
		HomePage hp = new HomePage(driver);
		hp.signOutOperation(driver);
		System.out.println("LogOut Sucessfully Done");
	}
	@AfterClass(alwaysRun=true)
	public void closeBrowser() {
		sUtil.closeBrowser(driver);
		System.out.println("Browser Close Succesfully");
	}
	
	@AfterSuite(alwaysRun=true)
	public void closeDBConnection() {
		System.out.println("DB Connection Close");
	}
	
}
