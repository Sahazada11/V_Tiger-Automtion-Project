//package Practice;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//import org.testng.asserts.SoftAssert;
//
//public class TestNG_SoftAssertPractice {
//	@Test
//	public void strictLevelSoftAssert() {
//			String actualValue="JAVA";
//			String expectedValue="JAV";
//			SoftAssert s=new SoftAssert();
//			System.out.println("Strict Level Soft Assertio Start");
//			s.assertEquals(actualValue,expectedValue);
//			System.out.println("Strict Level Soft Assertion End");
//			s.assertAll();
//		}
//		
//		@Test
//		public void containsLevelHardAssertion() {
//			String actualValue="JAVA";
//			String expectedValue="JAVAUM";
//			SoftAssert s=new SoftAssert();
//			System.out.println("Contains Level Soft Assertio Start");
//			s.assertEquals(!actualValue.contains(expectedValue),true);
////			Assert.assertTrue(actualValue.contains(expectedValue));
//			System.out.println("Contains Level Soft Assertion End");
//			s.assertAll();
//		}
//	
//}
