package TestNgPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OpenCartLogin {

	WebDriver driver;
	
	@BeforeTest
	public void setup() {
		
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
	}
	
	@Test
	public void loginWithWrongUserNameAndPwd() {
		
		By userName = By.id("input-email");
		By pwd= By.id("input-password");
		By submit=By.xpath("//input[@type='submit']");
		By expErrorXpath= By.xpath("//div[text()=' Warning: No match for E-Mail Address and/or Password.']");

		String expErrorMsg= "Warning: No match for E-Mail Address and/or Password.";
		
		driver.findElement(userName).sendKeys("amulraniSubramani@gmail.com");
		driver.findElement(pwd).sendKeys("pwd");
		driver.findElement(submit).click();
		Assert.assertEquals(driver.findElement(expErrorXpath).getText(), expErrorMsg);
		}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	
}
