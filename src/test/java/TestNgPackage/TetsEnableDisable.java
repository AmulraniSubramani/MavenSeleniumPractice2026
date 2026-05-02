package TestNgPackage;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class TetsEnableDisable {

	
	@Test 
	@Ignore
	public void loginTest() {
		
		System.out.println("login test ");
	}

	@Test(enabled = true)
	public void homePageTest() {
		System.out.println("Homepage test ");
	}
	@Test (enabled = true)
	public void searchTest() {
		System.out.println("search test ");
	}
}
