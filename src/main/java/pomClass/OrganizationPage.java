package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * 
 */
public class OrganizationPage {
	@FindBy(xpath="//img[@title='Create Organization...']")
	private WebElement createOrganizationIcon;
	
	public OrganizationPage(WebDriver driver){
		PageFactory.initElements(driver,this);
	}
	public WebElement getCreateNewOrganization() {
		return createOrganizationIcon;
	}
	
	public void ClickOnCreateNewOrganizarion() {
		getCreateNewOrganization().click();
	}
	
}
