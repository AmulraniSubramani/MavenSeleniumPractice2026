package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LocatorsConcept {


	static WebDriver driver;
	
	public static void main(String[] args) {
		
		
		
//			ChromeOptions op= new ChromeOptions();
//			op.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

			WebDriverManager.chromedriver().setup();
			 driver= new ChromeDriver();
			driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			
			
			
			//user anulekhasri27@gmail.com
			//password Amulrani@123
			
			
			// to fill the form
			System.out.println(driver.getTitle());
			//1
//			By ContinueForNewReg= By.linkText("Continue");
//			driver.findElement(By.name("email")).sendKeys("anulekhasri27@gmail.com");
//			driver.findElement(By.name("password")).sendKeys("Amulrani@123");
//			driver.findElement(By.xpath("//input[@value='Login']")).click();
//			//2.
//			WebElement emailID= driver.findElement(By.name("email"));
//			WebElement passWord= driver.findElement(By.name("password"));
//			emailID.sendKeys("anulekhasri27@gmail.com");
//			passWord.sendKeys("Amulrani@123");
			
			//3.
//			By emailId=By.name("email");
//			By passWd=By.name("password");
//			
//			driver.findElement(emailId).sendKeys("anulekhasri27@gmail.com");
//			driver.findElement(passWd).sendKeys("Amulrani@123");
			
			
			//4.
//			By emailId=By.name("email");
//			By passWd=By.name("password");
//			
//			
//			WebElement eID= driver.findElement(By.name("email"));
//			WebElement Pwd= driver.findElement(By.name("password"));
//			
//			eID.sendKeys("anulekhasri27@gmail.com");
//			Pwd.sendKeys("Amulrani@123");
		
			//5. generic methods: getElements
			
//			By emailId=By.name("email");
//			By passWd=By.name("password");
//			
//			getElement(emailId).sendKeys("anulekhasri27@gmail.com");
//			getElement(passWd).sendKeys("Amulrani@123");
			
			//6. 
//			By emailId=By.name("email");
//			By passWd=By.name("password");
//			doSendKey(emailId, "anulekhasri27@gmail.com");
//			doSendKey(passWd, "Amulrani@123");
			
			//7.
			By emailId=By.name("email");
			By passWd=By.name("password");
			
			ElementUtil ele= new ElementUtil(driver);
			
			ele.doSendKey(emailId, "anulekhasri27@gmail.com");
			ele.doSendKey(passWd, "Amulrani@123");
			
	}

	
	public static WebElement getElement(By locator) {
		WebElement ele=   driver.findElement(locator);
		return ele;
		}
	
	
	public static void doSendKey(By locator,String value) {
		getElement(locator).sendKeys(value);
	}
}
