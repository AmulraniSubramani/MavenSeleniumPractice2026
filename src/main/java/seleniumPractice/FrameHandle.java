package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FrameHandle {

	static WebDriver driver;
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.get("http://www.londonfreelance.org/courses/frames/index.html");
		driver.switchTo().frame("navbar");
		String text= driver.findElement(By.linkText("Home")).getText();
		System.out.println(text);
		
		driver.switchTo().defaultContent(); // to come back to the page
		driver.switchTo().parentFrame(); // use to come back to the parent frame

	}

}
