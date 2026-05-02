package TestNgPackage;

import org.testng.annotations.Test;

import seleniumPractice.LoginTest;

public class DependsOnMethodConcept {

	@Test
	public void loginTest() {
		int i=9/0;
		System.out.println("login test ");
	}

	@Test(dependsOnMethods = "loginTest")
	public void homePageTest() {
		System.out.println("Homepage test ");
	}
	@Test (dependsOnMethods = "loginTest")
	public void searchTest() {
		System.out.println("search test ");
	}
}
