package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectHtmlTagDropDown {

	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://orangehrm.com/30-day-free-trial/");

		// we pass webelement in select class

		//WebElement ele = driver.findElement(By.id("Form_getForm_Country"));
		//Select sel = new Select(ele); // already available in selenium
		// sel.selectByIndex(5);
		// sel.selectByVisibleText("India"); // already good practice to select by
		// visible text
//		sel.selectByValue("Anguilla");
		
		By country = By.id("Form_getForm_Country");
		doSelectByIndex(country, 4);
		doSelectByValue(country, "Algeria");
		System.out.println("selected");
		

	}
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}
	
	public static void doSelectByIndex(By locator ,int index) {
		Select sel= new Select(getElement(locator));
		sel.selectByIndex(index);
	}
	public static boolean doSelectByVisibleText(By locator,String visibleText) {
		Select sel= new Select(getElement(locator));
		sel.selectByVisibleText(visibleText);
		return isDropDownValueSelected(sel, visibleText);
		
	}
	public static boolean doSelectByValue(By locator ,String value) {
		Select sel= new Select(getElement(locator));
		sel.selectByValue(value);
		return isDropDownValueSelected(sel, value);
	}
	
	public static boolean isDropDownValueSelected(Select select,String expectedValue) {
	if(select.getFirstSelectedOption().getText().equals(expectedValue)){
		return true;
	}
	return false;
	}
	
	
	 
}
