package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectDropDownAllTheValue {

	static WebDriver driver;

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://orangehrm.com/30-day-free-trial/");
		// to get the all the values from the dropdown

//		WebElement ele = driver.findElement(By.id("Form_getForm_Country"));
//		Select sel= new Select(ele);
//		List<WebElement> optionsList=  sel.getOptions();
//		System.out.println(optionsList.size());

		// typical for loop

//		for(int a=0; a<optionsList.size(); a++) {
//			String value= optionsList.get(a).getText();
//			System.out.println(value);
//		}

		// for each loop
//		for(WebElement e: optionsList) {
//			String optionsValue= e.getText();
//			if(optionsValue.trim().equals("India")) {
//				e.click();
//				break;
//			}
//			System.out.println(optionsValue);
//		}

		
		By country=By.id("Form_getForm_Country");
		doSelectDropDown(country, "India");
		
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}

	public static void doSelectDropDown(By locator, String value) {
		Select sel = new Select(getElement(locator));
		List<WebElement> optionsList = sel.getOptions();
		System.out.println(optionsList.size());
		for (WebElement e : optionsList) {
			String text = e.getText();
			if (text.trim().equals(value)) {
				e.click();
				break;
			}
	 	}
	}

}
