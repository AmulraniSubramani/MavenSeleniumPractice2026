package TestCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AmazonTest extends BaseClass {

	@Test(priority = 3)
	public void titleTest() {

		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, "Amazon.com. Spend less. Smile more.");
	}

	@Test(priority = 2)
	public void searchTest() {
		Assert.assertTrue(driver.findElement(By.id("twotabsearchtextbox")).isDisplayed());
	}

	@Test(priority = 1)
	public void logoTest() throws InterruptedException {

		// code for parameters
		Thread.sleep(5000);
		Assert.assertTrue(driver.findElement(By.id("nav-logo-sprites")).isDisplayed());

//		//testcase block
//		driver.get("https://www.amazon.com/");
//		Thread.sleep(2000);
//		Assert.assertTrue(driver.findElement(By.id("nav-logo-sprites")).isDisplayed());

	}

}
