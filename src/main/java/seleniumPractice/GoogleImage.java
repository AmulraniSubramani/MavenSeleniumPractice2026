package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GoogleImage {
	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		//driver.get("https://www.google.com/");
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		driver.manage().window().maximize();

//		// typical for loop
//		for(int a=0;a<linkList.size();a++) {
//			String value= linkList.get(a).getText();
//			System.out.println("Value is : " + value);
//		} 

//		By lanXpath= By.xpath("//div[@id='SIvCob']/a");
//		doClinkLink(lanXpath, "தமிழ்");
		By linkXpath=By.xpath("//footer//a");
		doClinkLink(linkXpath, "Contact Us");

	}

	
	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
	
	
	public static void doClinkLink(By locator, String linkValue) {
		List<WebElement> linkList = getElements(locator);
		System.out.println("Total link in the page: " + linkList.size());
		for (WebElement e : linkList) {
			String linkName = e.getText();
			if (linkName.trim().equals(linkValue)) {
				e.click();
				break;

			}
			
		}
	}

}
