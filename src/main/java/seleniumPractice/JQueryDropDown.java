package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JQueryDropDown {
	static WebDriver driver;

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");

		driver.findElement(By.id("justAnInputBox")).click();

		By choiseExpath = By.xpath("//li//span[@class='comboTreeItemTitle']");

		// single selection
		// selectChoice(choiseExpath, "choice 1");

		// Testcase 2: multiple selection
		// selectChoice(choiseExpath, "choice 1", "choice 2", "choice 4", "choice 7");

		// Tescase 3: all selection
		selectChoice(choiseExpath, "ALL");
	}

	// single selection method

//	public static void selectChoise(By locator,String value) {
//		List<WebElement> choiseList=  getElements(locator);
//		
//		for(int a=0;a<choiseList.size();a++) {
//			String text= choiseList.get(a).getText();
//			System.out.println(text);
//			if(text.equals(value)) {
//				choiseList.get(a).click();
//				break;
//			}
//		}
//		
//	}

	// multiple selection method
	/**
	 * This method is used to select the choices from the drop down and handling at
	 * three use cases 1. single 2.multiple 3.all (please pass the value all/ALL)
	 * 
	 * @param locator
	 * @param value
	 */

	public static void selectChoice(By locator, String... value) {
		List<WebElement> choiceList = getElements(locator);

		if (!value[0].equalsIgnoreCase("ALL")) {

			for (int a = 0; a < choiceList.size(); a++) {
				String text = choiceList.get(a).getText();
				System.out.println(text);

				for (int b = 0; b < value.length; b++) {
					if (text.equals(value[b])) {
						choiceList.get(a).click();
						break;
					}
				}
			}
		} else {
			try {
				// select all choie
				for (WebElement e : choiceList) {
					e.click();
				}
			} catch (Exception e) {
				System.out.println("all chices are over .....");
			}
		}
	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
}
