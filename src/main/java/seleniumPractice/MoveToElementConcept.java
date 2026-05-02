package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MoveToElementConcept {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("http://mrbool.com/how-to-create-menu-with-submenu-using-css-html/26146");
		driver.manage().window().maximize();

		By coureseXpath = By.linkText("Cursos");

		By childXpath = By.xpath("//a[@title='Inteligência Artificial']");

		parentChildMenuHandle(coureseXpath, childXpath);

//		WebElement ele = driver.findElement(coureseXpath);
//
//		Thread.sleep(2000);
//
//		driver.findElement(By.xpath("//a[@title='Inteligência Artificial']")).click();

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

	public static void parentChildMenuHandle(By parent, By child) {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(parent)).build().perform();
		getElement(child).click();
	}

}
