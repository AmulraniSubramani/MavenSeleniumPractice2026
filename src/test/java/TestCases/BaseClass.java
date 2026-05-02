package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	 WebDriver driver; // since i have created seprate package for parametes i used protected otherwise not requried 
	
	@Parameters({"url","browser"})
	@BeforeTest
	public void setUp(String url, String browser) {
		System.out.println("browser launched");
		
		switch (browser) {  
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver= new ChromeDriver();
			break;

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver= new FirefoxDriver();
			break;

		case "edge":
			WebDriverManager.edgedriver().setup();
			driver= new EdgeDriver();
			break;
			
		default:
			System.out.println("Please pass right browsers");
			break;
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(url);

	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	
	
	
	// normal testng.xml
	
	
//	@BeforeTest
//	public void setUp {
//
//		WebDriverManager.chromedriver().setup();
//		driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().deleteAllCookies();
//		driver.get("https://www.amazon.com")	
//		
//
//	}
//	@AfterTest
//	public void tearDown() {
//		driver.quit();
//	}
}
