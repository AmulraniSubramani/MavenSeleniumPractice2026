package seleniumPractice;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTableConcept {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().window().maximize();
		Thread.sleep(5000);

		// By
		// webTXpath=By.xpath("//a[contains(text(),'Garry.White')]/parent::td/preceding-sibling::td/input[@type='checkbox']");

		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).sendKeys(Keys.PAGE_DOWN).build().perform();

		selectConcat("Garry.White");

		System.out.println("clicked");
		System.out.println(getUserRole("Garry.White"));
		System.out.println(getAllDetails("Garry.White"));

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}

	public static void selectConcat(String contactName) {
		String checkBoxXpath = "//a[contains(text(),'"+contactName+"')]/parent::td/preceding-sibling::td/input[@type='checkbox']";
		driver.findElement(By.xpath(checkBoxXpath)).click();
	}

	public static String getUserRole(String contactName) {
		String userRold = "//a[contains(text(),'"+contactName+"')]/parent::td/following-sibling::td[position()=1]";  
		return driver.findElement(By.xpath(userRold)).getText();
	}
	

	public static List<String> getAllDetails(String contactName) {
		List<String> detailsList= new ArrayList<String>();
		String checkBoxXpath = "//a[contains(text(),'"+contactName+"')]/parent::td/following-sibling::td";
		List<WebElement> empDetailsList = driver.findElements(By.xpath(checkBoxXpath));
		System.out.println(empDetailsList.size());
		for(WebElement e: empDetailsList) {
			String text=e.getText();
			detailsList.add(text);
		}
		return detailsList;

	}

}
