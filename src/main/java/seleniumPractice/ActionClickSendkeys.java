package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionClickSendkeys {

	static WebDriver driver;

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://orangehrm.com/30-day-free-trial/");
		driver.manage().window().maximize();
		By name = By.id("Form_getForm_Name");
		By email = By.id("Form_getForm_Email");
		By privacyPolicy = By.xpath("//a[contains(text(),' Privacy Policy. ')]");

		Actions act = new Actions(driver);
		act.sendKeys(driver.findElement(name), "amulrani").perform();
		act.sendKeys(driver.findElement(email), "amulrani@gmail.com").perform();
		try {
			if (driver.findElement(By.xpath("//button[contains(text(),'Deny')]")).isEnabled() == true) {
				driver.findElement(By.xpath("//button[contains(text(),'Deny')]")).click();
				act.click(driver.findElement(privacyPolicy)).perform();
			}
		} catch (Exception e) {
			System.out.println("Unable to find an element");
		}

	}
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}
	
	public static void doActionSendkeys(By locator, String value) {
		Actions act= new Actions(driver);
		act.sendKeys(getElement(locator),value).build().perform();
	}
	
	public static void doActionClick(By locator) {
		Actions act= new Actions(driver);
		act.click(getElement(locator)).build().perform();
	}
}
