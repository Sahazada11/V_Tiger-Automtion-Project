package Practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNG_HardAssertPractice {
	@Test
	public void strictLevelHardAssertion() {
		String actualValue="JAVA";
		String expectedValue="JAVA";
		System.out.println("Strict Level Hard Assertio Start");
		Assert.assertEquals(actualValue,expectedValue);
		System.out.println("Strict Level Hard Assertion End");
	}
	
	@Test
	public void containsLevelHardAssertion() {
		String actualValue="JAVA";
		String expectedValue="JAVAUM";
		System.out.println("Contains Level Hard Assertio Start");
		Assert.assertEquals(!actualValue.contains(expectedValue),true);
//		Assert.assertTrue(actualValue.contains(expectedValue));
		System.out.println("Contains Level Hard Assertion End");
		
	}
}
