package seleniumPractice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JavaScriptAlertPopUp {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

		// 1st example

//		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
//		driver.findElement(By.name("proceed")).click();
//
//		Thread.sleep(5000);
//		Alert alt = driver.switchTo().alert();
//		System.out.println(alt.getText());
//		alt.accept();
//		driver.findElement(By.id("login1")).sendKeys("amulrani");

		// 2nd example

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Prompt')]")).click();
		Thread.sleep(2000);
		Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText()); // alt.getText();  - to get the text which is in the alert pop up
		alt.sendKeys("this is my testing alert");
		alt.accept(); // to accept the alert
		//alt.dismiss(); to cancel the alert
		
		driver.switchTo().defaultContent();  // come back to driver

	}

}
