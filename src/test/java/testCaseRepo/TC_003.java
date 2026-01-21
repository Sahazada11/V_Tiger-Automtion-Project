package testCaseRepo;

import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClass.CreatingNewLeadsPage;
import pomClass.CreatngNewOrganizationPage;
import pomClass.HomePage;
import pomClass.LeadsPage;
import pomClass.OrganizationPage;

public class TC_003 extends BaseClass {
	@Test(groups= {"smoke"})
	public void ORG_001() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickOnOrganizationMenu();
		OrganizationPage OP=new OrganizationPage(driver);
		OP.ClickOnCreateNewOrganizarion();
		String orgName=eUtil.getSingleCellDataFromExcel("Organizations", 4, 1);
		String website=eUtil.getSingleCellDataFromExcel("Organizations", 4, 2);
		String employee=eUtil.getSingleCellDataFromExcel("Organizations", 4, 3);
		int randNum=jUtil.generateRandomNumber(10000);
		CreatngNewOrganizationPage cnop = new CreatngNewOrganizationPage(driver);
		cnop.createNewOranization(orgName, website, employee);
		
	}
}
