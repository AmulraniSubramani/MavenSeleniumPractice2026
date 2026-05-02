package seleniumPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class QuitVsClose {

	public static void main(String[] args) {
	
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		//driver.get("https://www.google.com");
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		String str=driver.getTitle();
		System.out.println("The page title is " + str);
//		driver.quit(); // to quit the current browser and get nul session id , if call after quit
		driver.close(); // close the all browsers and get session invalid id , if call after close 
		
		driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		str=driver.getTitle();
		System.out.println(str);

	} 

}
