package testCaseRepo;

import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClass.CreatingNewLeadsPage;
import pomClass.HomePage;
import pomClass.LeadsPage;

public class TC_004 extends BaseClass {
	@Test(groups= {"Smoke","Sanity"})
	public void test()throws Exception {
		HomePage h=new HomePage(driver);
		h.clickOnLeadsMenu();
		LeadsPage l=new LeadsPage(driver);
		l.clickOnCreateNewLeadIcon();
		String Lname=eUtil.getSingleCellDataFromExcel("Leads", 8, 1);
		String companey=eUtil.getSingleCellDataFromExcel("Leads", 8, 2);
		String title=eUtil.getSingleCellDataFromExcel("Leads", 8, 3);
		String employee=eUtil.getSingleCellDataFromExcel("Leads", 8, 4);
		String mobile=eUtil.getSingleCellDataFromExcel("Leads", 8, 5);
		String city=eUtil.getSingleCellDataFromExcel("Leads", 8, 6);
		String country=eUtil.getSingleCellDataFromExcel("Leads", 8, 7);
		String state=eUtil.getSingleCellDataFromExcel("Leads", 8, 8);
		CreatingNewLeadsPage cl=new CreatingNewLeadsPage(driver);
		cl.createNewLead(Lname, companey, title, employee, mobile, city, state, country);
	}
	
	
}
