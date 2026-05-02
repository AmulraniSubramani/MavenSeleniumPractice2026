package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebdriverBasics {

	public static void main(String[] args) {

			WebDriverManager.chromedriver().setup();
			WebDriver driver= new ChromeDriver();
			//driver.get("https://www.google.com");
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
			String str=driver.getTitle();
			System.out.println("The page title is " + str);
			if(str.equals("Facebook")) {
				System.out.println("Test pass");
			}
			else {
				System.out.println("Test is fail");
			}
			
			System.out.println(driver.getCurrentUrl());
			
			driver.findElement(By.name("email")).sendKeys("amulsubramani@gmail.com");
			//System.out.println(driver.getPageSource().contains("feedback"));
		//	driver.quit(); // close current browser

	}

}
