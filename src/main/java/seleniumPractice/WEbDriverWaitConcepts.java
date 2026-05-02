package seleniumPractice;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.hc.core5.util.Timeout;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WEbDriverWaitConcepts {

	static WebDriver driver;
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS) ;// deprecated 
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  // after 4 
		
		
		//explicitly wait 
		//custom wait
		// its not a global wait
		// can be used for non web element like frame, alers, url and title, along witht that i can wait for webelements
		
//		WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement userName= wait.until(ExpectedConditions.presenceOfElementLocated(By.id("input-email")));

		By userName= By.id("input-email1");
		//waitForElementPresent(userName, Duration.ofSeconds(10)).sendKeys("amulsubramani@gamil.com");
		waitForElementPresent(userName, 10, 2000).sendKeys("amulrani@gmail.com");

		

	}
	
	
	public static WebElement  waitForElementPresent(By locator, long   timeout) {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	
	public static WebElement  waitForElementPresent(By locator, long  timeout, long intervalTime) {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(timeout), Duration.ofMillis(intervalTime));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
}






