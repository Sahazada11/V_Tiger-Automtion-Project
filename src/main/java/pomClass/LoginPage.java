package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * 
 */
public class LoginPage {
	//Locating the webelement
	@FindBy(xpath="//input[@name='user_name']")
	private WebElement userNameTextField;
	@FindBy(name="user_password")
	private WebElement passwordTextField;
	@FindBy(id="submitButton")
	private WebElement loginBtn;
	
	//Initialiging the locators
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	//public Getter Methods
	
	public WebElement getUsernameTextField() {
		return userNameTextField;
	}
	public WebElement getPasswordTextField() {
		return passwordTextField;
	}
	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	//Utilizing the webelements
	
	/**
	 * 
	 */
	
	public void loginToApplication(String UN,String PWD) {
		getUsernameTextField().sendKeys(UN);
		getPasswordTextField().sendKeys(PWD);
		getLoginBtn().click();
	}
}
