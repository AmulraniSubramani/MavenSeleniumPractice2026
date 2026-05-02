package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Locators {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.initDriver("chrome");
		br.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	//	br.launchUrl("https://www.freshworks.com/");

		System.out.println(br.getTitle());
		driver.findElement(By.linkText("Login")).click();
		System.out.println(br.getTitle());

		String str = driver.findElement(By.tagName("input")).getText();

		System.out.println(str);
		
				List<WebElement> lst=   driver.findElements(By.linkText("a"));
				System.out.println(lst.size());
				
				for(WebElement e: lst) {
					String a=  e.getText();
					System.out.println(a);
				}

	}

}
