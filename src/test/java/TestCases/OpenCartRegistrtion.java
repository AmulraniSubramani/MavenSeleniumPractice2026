package TestCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class OpenCartRegistrtion extends BaseClass {

	@DataProvider
	public Object[][] doGetDataForRegistrion() {

		return new Object[][] {
			    { "Amul", "Rani", "amul@gmail.com", "454662", "amul@123" },
				{ "praveen", "madasamy", "praveen@gmail.com", "587654", "praveen@123" }
			    };
	}

	
	@Test(dataProvider  ="doGetDataForRegistrion")
	public void registrationTest(String firstName, String lastName, String emailID, String phoneNumber,String password) {
		Assert.assertTrue(doRegistration(firstName, lastName, emailID, phoneNumber, password));
	}

	public boolean doRegistration(String firstName, String lastName, String emailID, String phoneNumber,
			String password) {
		driver.findElement(By.id("input-firstname")).clear();
		driver.findElement(By.id("input-firstname")).sendKeys(firstName);
		driver.findElement(By.id("input-lastname")).clear();
		driver.findElement(By.id("input-lastname")).sendKeys(lastName);
		driver.findElement(By.id("input-email")).clear();
		driver.findElement(By.id("input-email")).sendKeys(emailID);
		driver.findElement(By.id("input-telephone")).clear();
		driver.findElement(By.id("input-telephone")).sendKeys(phoneNumber);
		driver.findElement(By.id("input-password")).clear();
		driver.findElement(By.id("input-password")).sendKeys(password);
		driver.findElement(By.id("input-confirm")).clear();
		driver.findElement(By.id("input-confirm")).sendKeys(password);
		driver.findElement(By.xpath("//input[@name='newsletter' and @value='1']")).click();
		if (driver.findElement(By.xpath("//input[@name='newsletter' and @value='1']")).isSelected()) {
			return true;
		}
		return false;

	}

}
