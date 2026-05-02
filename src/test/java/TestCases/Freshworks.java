package TestCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Freshworks extends BaseClass {
	@Test
	public void getTitle() throws InterruptedException {
		
//		//Testng.xml
//		Thread.sleep(2000);
//		driver.get("https://www.freshworks.com/");
//		String title = driver.getTitle();
//		Assert.assertEquals(title, "Freshworks: Uncomplicated Software | IT Service, Customer Service");
		
		Thread.sleep(2000);
		String title = driver.getTitle();
		Assert.assertEquals(title, "Freshworks: Uncomplicated Software | IT Service, Customer Service");

	}

	@Test
	public void logoTest() {
		Assert.assertTrue(driver.findElement(By.xpath(
				"//img[contains(@src,'https://dam.freshworks.com/m/1d230ee78c07681a/original/headerLogoLight.webp')]"))
				.isDisplayed());
	}

	
}