package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StaleElementWithWebElement {

	static WebDriver driver;
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		driver=new  ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		WebElement emailId= driver.findElement(By.name("email"));
		emailId.sendKeys("anulekhasri27@gmail.com");
		//Amulrani@123
		driver.navigate().refresh();
		emailId= driver.findElement(By.name("email"));
		emailId.sendKeys("anulekhasri27@gmail.com");

	}

}
