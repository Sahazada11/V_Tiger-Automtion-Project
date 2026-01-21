package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;
/**
 * This Is Home Page of POM Class
 * @author Shikh Sahazada
 * @version 5-11-25
 */
public class HomePage {
	@FindBy(xpath="//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadsMenu;
	@FindBy(xpath=" //td[@class='tabUnSelected']/a[text()='Organizations']")
	private WebElement organizationMenu;
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	@FindBy(xpath="//a[text()='Sign Out']")
	private WebElement SignOutOption;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getLeadsMenu() {
		return leadsMenu;
	}
	
	public WebElement getOrganizationMenu() {
		return organizationMenu;
	}
	
	
	public WebElement getAccountsIcon() {
		return accountsIcon;
	}
	
	
	public WebElement getSignOutOption() {
		return SignOutOption;
	}
	
	public void clickOnLeadsMenu() {
		getLeadsMenu().click();
	}
	public void clickOnOrganizationMenu() {
		getOrganizationMenu().click();
	}
	public void signOutOperation(WebDriver driver) {
		SeleniumUtility sUtil=new SeleniumUtility();
		sUtil.mouseHovering(driver, getAccountsIcon());
		getSignOutOption().click();
	}
	
}
