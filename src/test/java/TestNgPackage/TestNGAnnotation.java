package TestNgPackage;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotation {
	
	@BeforeSuite
	public void coonectDB() {
		System.out.println("Before Suite - connect DB");
	}
	@BeforeTest
	public void createUser() {
		System.out.println("Before Test - create user");
	}
	@BeforeClass
	public void launchBrowser() {
		System.out.println("Before class - Launch  browser");
	}
	@BeforeMethod
	public void loginToTheApp() {
		System.out.println("Before Method - login to the App ");
	}
	
	@Test
	public void loginTest() {
		System.out.println("Home page login");
	}
	
	@AfterMethod
	public void logout() {
		System.out.println("AFter Method - LogOut");
	}
	@AfterClass
	public void closeBrowser() {
		System.out.println("AFter class - Close browswer");
	}
	
	@AfterTest
	public void deleteUse() {
		System.out.println("AFter Test - delete user");
	}
	
	@AfterSuite
	public void disconnectDb() {
		System.out.println("AFter class - disconnect DB ");
	}
}
