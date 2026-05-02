package seleniumPractice;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ContextClickConcepts {

	static WebDriver driver;

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");

		By rightclickXpath = By.xpath("//span[contains(text(),'right click me')]");
		By items = By.xpath("//ul[@class='context-menu-list context-menu-root']/li/span");

//		List<String> actualList = doRightClickList(rightclickXpath, items);
//		if (actualList.contains("Copy")) {
//			System.out.println("copy is present");
//		}
//		
//		if (rightClickItemCount(rightclickXpath, items) == 6) {
//			System.out.println("count is correct");
//		}
		
		clickOnRightItem(rightclickXpath, items, "Edit");
		

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public static int rightClickItemCount(By rightClick, By items) {
		return doRightClickList(rightClick, items).size();
	}
	
	public static void clickOnRightItem(By rightClick, By items, String value) {
		Actions act= new Actions(driver);
		act.contextClick(getElement(rightClick)).build().perform();
		List<WebElement> menuList = getElements(items);
		for(WebElement e: menuList) {
			if(e.getText().equalsIgnoreCase(value)) {
				e.click();
				break;
			}
		}
	}

	public static List<String> doRightClickList(By rightclick, By items) {
		List<String> itemValueList = new ArrayList<String>();

		Actions act = new Actions(driver);
		act.contextClick(getElement(rightclick)).build().perform();
		List<WebElement> menuList = getElements(items);
		System.out.println(menuList);

		for (WebElement e : menuList) {
			String text = e.getText();
			itemValueList.add(text);
		}
		return itemValueList;
	}

}
