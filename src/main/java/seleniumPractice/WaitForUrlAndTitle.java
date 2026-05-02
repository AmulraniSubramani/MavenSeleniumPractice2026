package seleniumPractice;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WaitForUrlAndTitle {

	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		
		String title = waitForTitleContain(5, "Login");
		System.out.println(title); 
		
		driver.findElement(By.linkText("Register")).click();
		
		title= waitForTitleContain(5, "Register");
		System.out.println(title);
	

		
		if (waitForUrlContains("route=account/register", 5)) {
			System.out.println("registed url is correct");
		}

			
			
		

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		if (wait.until(ExpectedConditions.urlContains("route=account/register"))) {
//			System.out.println(driver.getCurrentUrl());
//		}
//		
//		if(wait.until(ExpectedConditions.urlToBe("https://naveenautomationlabs.com/opencart/index.php?route=account/register"))) {
//			System.out.println(driver.getCurrentUrl());
//		}

	}

	public static boolean waitForUrlContains(String fraction, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.urlContains(fraction));

	}

	public static boolean waitForUrlToBe(String urlToBe, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
		return wait.until(ExpectedConditions.urlToBe(urlToBe));

	}

	public static String waitForTitleContain(long timeout, String Titelfraction) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		if (wait.until(ExpectedConditions.titleContains(Titelfraction))) {
			return driver.getTitle();
		}
		return null;
	}
	public static String waitForTitleToBe(long timeout, String title) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		if (wait.until(ExpectedConditions.titleIs(title))) {
			return driver.getTitle();
		}
		return null;
	}
	
}
