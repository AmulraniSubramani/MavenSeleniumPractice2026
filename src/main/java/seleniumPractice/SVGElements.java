package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;


public class SVGElements {

	static WebDriver driver;
	public static void main(String[] args) {

		
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.get("https://emicalculator.net/");
		
	
	
		String verticalXpath = "//*[local-name() ='svg']//*[name()='g' and @class='highcharts-series-group']//*[name()='rect']";

		List<WebElement> grapsLink=  driver.findElements(By.xpath(verticalXpath));

		System.out.println(grapsLink.size());
		
		Actions act= new Actions(driver);
		
		for( WebElement e: grapsLink) {
			act.moveToElement(e).perform();
			System.out.println(e);
		}
	}

}
