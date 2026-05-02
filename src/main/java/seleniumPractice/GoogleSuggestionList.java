package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GoogleSuggestionList {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.google.com");

		By searchXpath = By.xpath("//textarea[@name='q']");
		By xpathSuggestion = By.xpath("//ul[@role='listbox']//div[@class='wM6W7d']//span");

		googleSearchSelect(searchXpath, xpathSuggestion, "selenium webdriver", "selenium webdriver download");

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public static void googleSearchSelect(By search, By suggestion, String searchKey, String value)
			throws InterruptedException {

		getElement(search).sendKeys(searchKey);
		Thread.sleep(2000);
		List<WebElement> suggList = getElements(suggestion);

		for (WebElement e : suggList) {
			String text = e.getText();
			if (text.equals(value)) {
				e.click();
				System.out.println(e);
				break;
			}

		}
	}
}
