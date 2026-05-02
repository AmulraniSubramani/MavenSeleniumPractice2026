package seleniumPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HeadlessBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 ChromeOptions co=new ChromeOptions();
		 co.addArguments("--headless"); // by default given by google chrome
		 co.addArguments("--incognito"); // private browser
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver= new ChromeDriver(co);
		 driver.navigate().to("https://www.google.com");
		 System.out.println(driver.getTitle());
		 System.out.println(driver.getCurrentUrl());
		 driver.quit();
		 
	}

}
