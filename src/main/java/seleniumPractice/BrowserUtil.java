package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserUtil {

	public WebDriver driver;
	public WebElement ele;
	/**
	 * This method is used to init the driver on the basic of given browser name
	 * 
	 * @param browserName
	 * @return
	 */

	public WebDriver initDriver(String browserName) {
		System.out.println("browser name is : " + browserName);

		if (browserName.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} else if (browserName.equals("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}

		else if (browserName.equals("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		} else if (browserName.equals("safari")) {
			// WebDriverManager.firefoxdriver().setup();
			driver = new SafariDriver();
		} else {
			System.out.println("please provide right browser :" + browserName);
		}
		return driver;

	}

	public void launchUrl(String url) {
		driver.get(url);
		if (url.isEmpty() || url == null) {
			System.out.println("url is incorrect");
			return; // not returning anything
		}
		driver.get(url);
	}

	public String getTitle() {
		return driver.getTitle();
	}

	public String getPageUrl() {
		return driver.getCurrentUrl();
	}

	public void closeBrowser() {
		driver.quit();
	}

	public WebElement doGetElement(By locator) {
		ele = driver.findElement(locator);
		return ele;
	}

	

}
