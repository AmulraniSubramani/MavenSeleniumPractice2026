package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElementDisplayed {

	public static void main(String[] args) {
		BrowserUtil br= new BrowserUtil();
		WebDriver driver=  br.initDriver("chrome");
		br.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		boolean flag  =driver.findElement(By.id("input-email")).isDisplayed();
		System.out.println(flag);
		
		boolean flag1= driver.findElement(By.id("input-email")).isEnabled();
		System.out.println(flag1);
				
		//boolean flag2= driver.findElement(By.id("input-email")).isSelected();

	}

}
