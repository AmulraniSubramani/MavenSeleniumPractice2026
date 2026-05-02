package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StaleElementsWithFindElements {

	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By footerXpath = By.xpath("//footer//a");
		List<WebElement> footerList = driver.findElements(By.xpath("//footer//a"));

		for (WebElement e : footerList) {
			e.click();
			footerList = driver.findElements(footerXpath);
		}

//		By footerXpath= By.xpath("//footer//a");
//		List<WebElement> footerList=getElements(footerXpath);
//		System.out.println(footerList.size());
//		for(WebElement e: footerList) {
//			String text= e.getText();
//			System.out.println(text);
//			//e.click();
//		}
	}

//	public static List<WebElement> getElements(By locator) {
//		 return driver.findElements(locator);
//
//		
//	}

}
