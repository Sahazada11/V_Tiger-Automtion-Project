package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

/**
 * This is a utility class which have the functionalities present selenium libreary
 */
public class SeleniumUtility {
/**
 * This is a generic method to access a web application
 * @param driver
 * @param url
 */
	public void accessApplication(WebDriver driver,String url) {
		driver.get(url);
	}
	/**
	 * 
	 */
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	/**
	 * 
	 */
	public void implicitlyWait(WebDriver driver,int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	/**
	 * 
	 */
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	
	///////*******Handling DropDown******///////
	
	/**
	 * 
	 */
	public void selectOptionByIndex(WebElement dropdown,int index) {
		Select sel =new Select(dropdown);
		sel.selectByIndex(index);
	}
	/**
	 * 
	 */
	public void selectOptionByValue(WebElement dropdownEle,String value) {
		Select sel =new Select(dropdownEle);
		sel.selectByValue(value);
	}
	/**
	 * 
	 */
	
	public void selectOptionByVisibleText(WebElement dropdown,String visibleText) {
		Select sel =new Select(dropdown);
		sel.selectByVisibleText(visibleText);
	}
	
	////////////////****Handling Mouse Action**********//////////////////
	/**
	 * 
	 */
	
	public void mouseHovering(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	/**
	 * 
	 */
	
	public void rightClickOperation(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.contextClick(element).perform();
	}
	/**
	 * 
	 */
	public void doubleClickOperation(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.doubleClick(element).perform();
	}
	///////******Handling Alert****//////
	/**
	 * 
	 */
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	/**
	 * 
	 */
	public void dismissAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	///////////***********Handling Frames***********////////////
	/**
	 * 
	 */
	public void switchToFrameUsingFrameIndex(WebDriver driver,int frameIndex) {
		driver.switchTo().frame(frameIndex);
	}
	//////////*********Taking WebPage ScreenShot*************/////////////
	/**
	 * @throws Exception 
	 * 4
	 */
	public String getWebpageScreenShot(WebDriver driver,String screenshotName) throws Exception {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(".\\Screenshot\\"+screenshotName+".png");
		Files.copy(src, dest);
		return dest.getAbsolutePath();   //Used For listeners For Storing The ScreenShot of wePage in report
		
	}
	
}
