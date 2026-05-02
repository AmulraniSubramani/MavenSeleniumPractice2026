package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownHandlewithoutSelect {

	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://orangehrm.com/30-day-free-trial/");
		driver.manage().window().maximize();
		// List<WebElement> countryList =
		// driver.findElements(By.xpath("//select[@id='Form_getForm_Country']/option"));
		// System.out.println(countryList.size());

//		for (WebElement e : countryList) {
//			String text = e.getText();
//			if (text.equals("India")) {
//				e.click();
//				break;
//			}
//		}

		By countryXpath = By.xpath("//select[@id='Form_getForm_Country']/option");
		selectDropDownWithoutSelect(countryXpath, "India");
	}

	public static void selectDropDownWithoutSelect(By locator, String value) {
		List<WebElement> countryList = getElements(locator);
		for (WebElement e : countryList) {
			String text = e.getText();
			if (text.equals(value)) {
				e.click();
				break;
			}
		}
	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

}
