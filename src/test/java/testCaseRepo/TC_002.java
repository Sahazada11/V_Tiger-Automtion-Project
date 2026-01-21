package testCaseRepo;

import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClass.CreatingNewLeadsPage;
import pomClass.HomePage;
import pomClass.LeadsPage;

public class TC_002 extends BaseClass {
	@Test(groups={"smoke"})
	public void LE_002() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep=new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
		String lName=eUtil.getSingleCellDataFromExcel("Leads", 4, 1);
		String company=eUtil.getSingleCellDataFromExcel("Leads", 4, 2);
		String title=eUtil.getSingleCellDataFromExcel("Leads", 4, 3);
		String leadSource=eUtil.getSingleCellDataFromExcel("Leads", 4, 4);
		String mobile=eUtil.getSingleCellDataFromExcel("Leads", 4, 5);
		CreatingNewLeadsPage  cnlp= new CreatingNewLeadsPage(driver);
		cnlp.createNewLead(lName, company, title, leadSource,mobile);
		
	 }
}
