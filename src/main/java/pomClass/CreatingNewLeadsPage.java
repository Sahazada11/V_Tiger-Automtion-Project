package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class CreatingNewLeadsPage {
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstNameTextField;
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastNameTextField;
	@FindBy(xpath="//input[@name='company']")
	private WebElement companyTextField;
	@FindBy(xpath="//input[@name='designation']")
	private WebElement titleTextField;
	@FindBy(xpath="//select[@name='leadsource']")
	private WebElement leadSourceDropdown;
	@FindBy(xpath="//input[@id='mobile']")
	private WebElement mobileTextField;
	@FindBy(xpath="//input[@id='noofemployees']")
	private WebElement NoOfEmployeesTextField;
	@FindBy(xpath="//input[@id='city']")
	private WebElement cityTextField;
	@FindBy(xpath="//input[@id='state']")
	private WebElement stateTextField;
	@FindBy(xpath="//input[@id='country']")
	private WebElement countryTextField;
	@FindBy(xpath="//input[@value='  Save  ']")
	private WebElement saveButton;
	
	public CreatingNewLeadsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}
	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}
	public WebElement getCompanyTextField() {
		return companyTextField;
	}
	public WebElement getTitleTextField() {
		return titleTextField;
	}
	public WebElement getLeadSourceDropdown() {
		return leadSourceDropdown;
	}
	public WebElement getMobileTextField() {
		return mobileTextField;
	}
	public WebElement getNoOfEmployeesTextField() {
		return NoOfEmployeesTextField;
	}
	public WebElement getCityTextField() {
		return cityTextField;
	}
	public WebElement getStateTextField() {
		return stateTextField;
	}
	public WebElement getCountryTextField() {
		return countryTextField;
	}
	public WebElement getSaveButton() {
		return saveButton;
	}
	public void createNewLead(String firstName,String lastName,String companyName) {
		getFirstNameTextField().sendKeys(firstName);
		getLastNameTextField().sendKeys(lastName);
		getCompanyTextField().sendKeys(companyName);
		getSaveButton().click();
	}
	
	public void createNewLead(String lastName,String companyName,String title,String leadSource,String mobile) {
		getLastNameTextField().sendKeys(lastName);
		getCompanyTextField().sendKeys(companyName);
		getTitleTextField().sendKeys(title);
		SeleniumUtility sUtility=new SeleniumUtility();
		sUtility.selectOptionByValue(getLeadSourceDropdown(),leadSource);
		getMobileTextField().sendKeys(mobile);
		getSaveButton().click();
	}
	public void createNewLead(String lastName,String companyName,String title,String noOfEmployees
			,String mobile,String cityName,String stateName,String countryName) {
		getLastNameTextField().sendKeys(lastName);
		getCompanyTextField().sendKeys(companyName);
		getTitleTextField().sendKeys(title);
		getNoOfEmployeesTextField().sendKeys(noOfEmployees);
		getMobileTextField().sendKeys(mobile);
		getCityTextField().sendKeys(cityName);
		getStateTextField().sendKeys(stateName);
		getCompanyTextField().sendKeys(countryName);
		getSaveButton().click();
	}
	
	
}
