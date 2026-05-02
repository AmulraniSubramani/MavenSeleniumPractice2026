package TestNgPackage;

import org.testng.annotations.Test;

public class ExpectedExceptionConcept {

	String name="JAVA";
	@Test (expectedExceptions = ArithmeticException.class)
	public void createUserTest() {
		int i= 9/0;
		System.out.println("create user test");
		ExpectedExceptionConcept obj = new ExpectedExceptionConcept();
		System.out.println();
		
	}
}
