package testCaseRepo;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClass.CreatingNewLeadsPage;
import pomClass.HomePage;
import pomClass.LeadsPage;
@Listeners(genericUtility.ListnersImplimentations.class)
public class TC_001 extends BaseClass {
//	int i=1;
	@Test(groups={"smoke"} , retryAnalyzer = genericUtility.RetryAnalyzerImplementation.class)
	public void LE_001() throws Exception{
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep = new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
		String fName = eUtil.getSingleCellDataFromExcel("Leads", 1, 1);
		String lName = eUtil.getSingleCellDataFromExcel("Leads", 1, 2);
		String company = eUtil.getSingleCellDataFromExcel("Leads", 1, 3);
		CreatingNewLeadsPage cnlp = new CreatingNewLeadsPage(driver);
		cnlp.createNewLead(fName, lName, company);
	}
	@Test
	public void hi() {
		System.out.println("Hello");
	}
}
