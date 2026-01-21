package Practice;

import org.testng.annotations.Ignore;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(genericUtility.ListnersImplimentations.class)
public class TestNgPractice {

	
//@Ignore 
@Test(priority = 1)
public void createUser () {
	System.out.println("User created");
}
@Test (priority = 2, invocationCount = 2) 
public void modifyUser() {
	System.out.println("user modified");
}
@Test(priority = -1, dependsOnMethods = {"createUser","modifyUser"})
public void deleteUser() {
	System.out.println("user deleted");
}

}
