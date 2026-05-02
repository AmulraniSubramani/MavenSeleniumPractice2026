package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ElementPresentOrNot {

	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

	

//		List<WebElement> searchList = driver.findElements(search);
//
//		if (searchList.size() == 1) {
//			System.out.println("Search field is available on the page");
//		} else {
//			System.out.println("Search content are not avialable");
//		}

	//	System.out.println(doCheckElementDisplayed(search));
		
		By search = By.name("search");
		By forgotPwd= By.linkText("Forgotten Password");
		System.out.println(doCheckElementDisplayed(search));
		System.out.println(doCheckElementDisplayed(forgotPwd, 2));
	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public static boolean doCheckElementDisplayed(By locator) {
		if (getElements(locator).size() == 1)
			return true;
		return false;
	}
	
	
	public static boolean doCheckElementDisplayed(By locator, int eleOccurance) {
		if (getElements(locator).size() == eleOccurance)
			return true;
		return false;
	}
	
}
