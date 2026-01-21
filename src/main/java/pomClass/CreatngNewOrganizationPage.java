package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * 
 */
public class CreatngNewOrganizationPage {
	@FindBy(name="accountname")
	private WebElement organizationNameTextField;
	@FindBy(name="website")
	private WebElement websiteTextField;
	@FindBy(name="employees")
	private WebElement employeeTextField;
	@FindBy(name="industry")
	private WebElement industryDropdown;
	@FindBy(name="phone")
	private WebElement phoneTextField;
	@FindBy(name="email")
	private WebElement emailTextField;
	@FindBy(name="ship_city")
	private WebElement shippingCityTextField;
	@FindBy(name="ship_state")
	private WebElement shippingStateTextField;
	@FindBy(name="ship_country")
	private WebElement shippingCountryTextField;
	@FindBy(xpath="//input[@value='  Save  ']")
	private WebElement saveButton;
	public CreatngNewOrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getOrganizationNameTextField() {
		return organizationNameTextField;
	}
	public WebElement getWebsiteTextField() {
		return websiteTextField;
	}
	public WebElement getEmployeeTextField() {
		return employeeTextField;
	}
	public WebElement getIndustryDropdown() {
		return industryDropdown;
	}
	public WebElement getPhoneTextField() {
		return phoneTextField;
	}
	public WebElement getEmailTextField() {
		return emailTextField;
	}
	public WebElement getShippingCityTextField() {
		return shippingCityTextField;
	}
	public WebElement getShippingStateTextField() {
		return shippingStateTextField;
	}
	public WebElement getShippingCountryTextField() {
		return shippingCountryTextField;
	}
	public WebElement getSaveButton() {
		return saveButton;
	}
	public void createNewOranization(String orgName,String website,String emp) {
		getOrganizationNameTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getEmployeeTextField().sendKeys(emp);
		getSaveButton().clear();
		
	}
	
	public void createNewOrganization(String orgName,String website,String industry,String phone){
		getOrganizationNameTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		new SeleniumUtility().selectOptionByValue(getIndustryDropdown(),industry);
		getPhoneTextField().sendKeys(phone);
		getSaveButton().click();
		
	}
	
	public void createNewOrganization(String orgName,String website,String phone,String email,String shipCity,String shipState,String shipCountry) {
		getOrganizationNameTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getPhoneTextField().sendKeys(phone);
		getEmailTextField().sendKeys(email);
		getShippingCityTextField().sendKeys(shipCity);
		getShippingStateTextField().sendKeys(shipState);
		getShippingCountryTextField().sendKeys(shipCountry);
		getSaveButton().click();
	}
}
