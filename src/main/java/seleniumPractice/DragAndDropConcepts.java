package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDropConcepts {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		Thread.sleep(2000);
		WebElement sourceEle= driver.findElement(By.id("draggable"));
		WebElement targetEle= driver.findElement(By.id("droppable"));
		
		Actions act= new Actions(driver);
		//1st option
//		act.clickAndHold(sourceEle).moveToElement(targetEle).release().build().perform();
		//2nd option
		act.dragAndDrop(sourceEle, targetEle).build().perform();
		
		
		

	}

}
